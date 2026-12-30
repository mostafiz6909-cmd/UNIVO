package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.firebase.ProfileVisibility
import com.example.data.firebase.PublicProfile
import com.example.data.firebase.UnivoUserRepository
import com.example.data.firebase.UserAccount
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface AccountUiState {
  data object Loading : AccountUiState

  data class Ready(
    val userAccount: UserAccount?,
    val publicProfile: PublicProfile?,
  ) : AccountUiState

  data class Error(val message: String) : AccountUiState
}

/**
 * UID-scoped ViewModel instantiated via viewModel(key = uid, factory = ...).
 * Manages real-time /users/{uid} and /profiles/{uid} observation and profile edits.
 */
class UnivoAccountViewModel(
  private val repository: UnivoUserRepository,
) : ViewModel() {

  private val _mutationStatus = MutableStateFlow<String?>(null)
  val mutationStatus: StateFlow<String?> = _mutationStatus.asStateFlow()

  private val _isSaving = MutableStateFlow(false)
  val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

  private val _isInitializing = MutableStateFlow(false)
  val isInitializing: StateFlow<Boolean> = _isInitializing.asStateFlow()

  val accountState: StateFlow<AccountUiState> =
    combine(
        repository.observeUserAccount(),
        repository.observePublicProfile(),
      ) { user, profile ->
        AccountUiState.Ready(userAccount = user, publicProfile = profile) as AccountUiState
      }
      .catch { error ->
        val firestoreError =
          generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val rootError = firestoreError ?: error
        emit(AccountUiState.Error(rootError.message ?: "Failed to load account profile"))
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = AccountUiState.Loading,
      )

  fun ensureUserRecords(user: FirebaseUser, themeMode: String) {
    if (_isInitializing.value) return
    _isInitializing.value = true
    viewModelScope.launch {
      val result = repository.ensureUserRecords(user, themeMode)
      result.onFailure { err ->
        _mutationStatus.value = err.message ?: "Could not initialize Firestore profile"
      }
      _isInitializing.value = false
    }
  }

  fun updateProfile(
    username: String,
    displayName: String,
    bio: String,
    location: String,
    visibility: ProfileVisibility,
    onSuccess: () -> Unit = {},
  ) {
    _isSaving.value = true
    _mutationStatus.value = null
    viewModelScope.launch {
      val result = repository.updateProfile(username, displayName, bio, location, visibility)
      _isSaving.value = false
      result
        .onSuccess {
          _mutationStatus.value = "Profile saved to Cloud Firestore."
          onSuccess()
        }
        .onFailure { err ->
          _mutationStatus.value = err.message ?: "Failed to save profile"
        }
    }
  }

  fun syncThemePreference(themeMode: String) {
    viewModelScope.launch {
      repository.updateThemePreference(themeMode)
    }
  }

  fun clearMutationStatus() {
    _mutationStatus.value = null
  }
}
