package com.example.data.firebase

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class ProfileVisibility(val value: String) {
  PUBLIC("public"),
  FRIENDS("friends");

  companion object {
    fun fromRaw(raw: String?): ProfileVisibility =
      entries.firstOrNull { it.value == raw } ?: PUBLIC
  }
}

@Keep
@IgnoreExtraProperties
data class UserAccount(
  @DocumentId val id: String = "",
  val userId: String = "",
  val email: String = "",
  val displayName: String = "",
  val photoUrl: String? = null,
  val provider: String = "google",
  val accountStatus: String = "active",
  val themeMode: String = "DARK",
  @ServerTimestamp val createdAt: Timestamp? = null,
  @ServerTimestamp val updatedAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class PublicProfile(
  @DocumentId val id: String = "",
  val userId: String = "",
  val username: String = "",
  val displayName: String = "",
  val bio: String? = null,
  val avatarUrl: String? = null,
  val coverUrl: String? = null,
  val websiteUrl: String? = null,
  val location: String? = null,
  val visibility: String = ProfileVisibility.PUBLIC.value,
  val followersCount: Long = 0L,
  val followingCount: Long = 0L,
  val postsCount: Long = 0L,
  @ServerTimestamp val createdAt: Timestamp? = null,
  @ServerTimestamp val updatedAt: Timestamp? = null,
)
