package com.example.data.firebase

import android.content.Context
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

/**
 * Repository managing private /users/{uid} and public /profiles/{uid} collections
 * on the provisioned named Firestore database.
 */
class UnivoUserRepository(private val db: FirebaseFirestore) {

  constructor(
    context: Context
  ) : this(
    FirebaseFirestore.getInstance(
      context.applicationContext.getString(R.string.firestore_database_id)
    )
  )

  private val auth = Firebase.auth

  private fun requireUserId(): String =
    auth.currentUser?.uid
      ?: throw IllegalStateException("User must be signed in before accessing Firestore.")

  fun observeUserAccount(): Flow<UserAccount?> = flow {
    val uid = requireUserId()
    val path = "users/$uid"
    emitAll(
      db.collection("users")
        .document(uid)
        .snapshots()
        .map { snapshot ->
          snapshot.toObject(UserAccount::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
        }
        .catch { error ->
          val firestoreError =
            generateSequence(error) { it.cause }
              .filterIsInstance<FirebaseFirestoreException>()
              .firstOrNull()
          if (firestoreError == null && error is CancellationException) throw error
          val toLog = firestoreError ?: (error as? Exception)
          if (toLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(toLog, OperationType.GET, path)
          }
          throw error
        }
    )
  }

  fun observePublicProfile(): Flow<PublicProfile?> = flow {
    val uid = requireUserId()
    val path = "profiles/$uid"
    emitAll(
      db.collection("profiles")
        .document(uid)
        .snapshots()
        .map { snapshot ->
          snapshot.toObject(
            PublicProfile::class.java,
            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE,
          )
        }
        .catch { error ->
          val firestoreError =
            generateSequence(error) { it.cause }
              .filterIsInstance<FirebaseFirestoreException>()
              .firstOrNull()
          if (firestoreError == null && error is CancellationException) throw error
          val toLog = firestoreError ?: (error as? Exception)
          if (toLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(toLog, OperationType.GET, path)
          }
          throw error
        }
    )
  }

  fun observePublicProfiles(): Flow<List<PublicProfile>> = flow {
    val uid = requireUserId()
    val path = "profiles"
    emitAll(
      db.collection("profiles")
        .whereEqualTo("visibility", ProfileVisibility.PUBLIC.value)
        .limit(25)
        .snapshots()
        .map { snapshot ->
          snapshot.toObjects(
            PublicProfile::class.java,
            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE,
          )
        }
        .catch { error ->
          val firestoreError =
            generateSequence(error) { it.cause }
              .filterIsInstance<FirebaseFirestoreException>()
              .firstOrNull()
          if (firestoreError == null && error is CancellationException) throw error
          val toLog = firestoreError ?: (error as? Exception)
          if (toLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(toLog, OperationType.LIST, path)
          }
          throw error
        }
    )
  }

  /**
   * Provisions initial /users/{uid} and /profiles/{uid} records on first sign-in.
   * Never overwrites existing records or immutable createdAt timestamps.
   */
  suspend fun ensureUserRecords(user: FirebaseUser, themeMode: String): Result<Unit> {
    val uid = user.uid
    var currentPath = "users/$uid"
    return try {
      val email = user.email?.trim().orEmpty()
      require(email.isNotEmpty() && email.contains("@")) {
        "Verified email address is required to initialize UNIVO account."
      }
      val displayName =
        user.displayName?.trim()?.take(80)?.ifEmpty { "UNIVO Member" } ?: "UNIVO Member"
      val photoUrl = user.photoUrl?.toString()?.take(500)

      val userRef = db.collection("users").document(uid)
      val userSnap = userRef.get().await()
      if (!userSnap.exists()) {
        val userPayload =
          mapOf(
              "userId" to uid,
              "email" to email.take(254),
              "displayName" to displayName,
              "photoUrl" to photoUrl,
              "provider" to "google",
              "accountStatus" to "active",
              "themeMode" to themeMode,
              "createdAt" to FieldValue.serverTimestamp(),
              "updatedAt" to FieldValue.serverTimestamp(),
            )
            .filterValues { it != null }
        userRef.set(userPayload).await()
      }

      currentPath = "profiles/$uid"
      val profileRef = db.collection("profiles").document(uid)
      val profileSnap = profileRef.get().await()
      if (!profileSnap.exists()) {
        val rawUsername =
          email
            .substringBefore("@")
            .lowercase()
            .replace(Regex("[^a-z0-9._-]"), "_")
            .take(22)
            .ifEmpty { "univo" }
        val suffix = uid.take(6).lowercase().replace(Regex("[^a-z0-9]"), "")
        val safeUsername = "${rawUsername}_$suffix".take(30).padEnd(3, '0')
        val profilePayload =
          mapOf(
              "userId" to uid,
              "username" to safeUsername,
              "displayName" to displayName,
              "bio" to "Exploring the UNIVO 3.0 digital universe.",
              "avatarUrl" to photoUrl,
              "visibility" to ProfileVisibility.PUBLIC.value,
              "followersCount" to 0L,
              "followingCount" to 0L,
              "postsCount" to 0L,
              "createdAt" to FieldValue.serverTimestamp(),
              "updatedAt" to FieldValue.serverTimestamp(),
            )
            .filterValues { it != null }
        profileRef.set(profilePayload).await()
      }

      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      handleFirestoreError(e, OperationType.WRITE, currentPath)
      Result.failure(e)
    }
  }

  /** Partial update on /profiles/{uid} honoring immutable fields and rule bounds. */
  suspend fun updateProfile(
    username: String,
    displayName: String,
    bio: String,
    location: String,
    visibility: ProfileVisibility,
  ): Result<Unit> {
    var docPath = "profiles/${auth.currentUser?.uid ?: "unauthenticated"}"
    return try {
      val uid = requireUserId()
      val cleanUsername = username.trim()
      val cleanDisplayName = displayName.trim()
      val cleanBio = bio.trim()
      val cleanLocation = location.trim()

      require(cleanUsername.length in 3..30 && cleanUsername.matches(Regex("^[a-zA-Z0-9._-]+$"))) {
        "Username must be 3-30 characters using letters, numbers, '.', '_', or '-'."
      }
      require(cleanDisplayName.length in 1..80) { "Display name must be 1-80 characters." }
      require(cleanBio.length <= 300) { "Bio must be 300 characters or fewer." }
      require(cleanLocation.length <= 80) { "Location must be 80 characters or fewer." }

      val profileRef = db.collection("profiles").document(uid)
      docPath = profileRef.path
      profileRef
        .update(
          mapOf(
            "username" to cleanUsername,
            "displayName" to cleanDisplayName,
            "bio" to cleanBio,
            "location" to cleanLocation,
            "visibility" to visibility.value,
            "updatedAt" to FieldValue.serverTimestamp(),
          )
        )
        .await()

      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      handleFirestoreError(e, OperationType.UPDATE, docPath)
      Result.failure(e)
    }
  }

  /** Syncs theme preference on /users/{uid} via partial update. */
  suspend fun updateThemePreference(themeMode: String): Result<Unit> {
    var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
    return try {
      val uid = requireUserId()
      val userRef = db.collection("users").document(uid)
      docPath = userRef.path
      userRef
        .update(mapOf("themeMode" to themeMode, "updatedAt" to FieldValue.serverTimestamp()))
        .await()
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      handleFirestoreError(e, OperationType.UPDATE, docPath)
      Result.failure(e)
    }
  }
}
