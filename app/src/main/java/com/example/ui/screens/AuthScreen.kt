package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.R
import com.example.data.firebase.onGoogleSignInClicked
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.HonestNoticeBanner
import com.example.ui.components.StatusBadge
import com.example.ui.components.UnivoDetailTopBar
import com.example.ui.components.UnivoErrorCard
import com.example.ui.components.UnivoFullLogo
import com.example.ui.components.UnivoGradientButton
import com.example.ui.theme.UnivoTheme
import com.google.firebase.auth.FirebaseUser

/**
 * UNIVO Authentication Screen wired to real Google Sign-In via Jetpack Credential Manager.
 * Note: Email/Password auth is not auto-provisioned in this environment; users are directed
 * to enable it in the Firebase Console if desired.
 */
@Composable
fun AuthScreen(
  onBackClick: () -> Unit,
  onAuthSuccess: (FirebaseUser) -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val credentialManager = remember(context) { CredentialManager.create(context) }
  var isLoading by remember { mutableStateOf(false) }
  var errorMessage by remember { mutableStateOf<String?>(null) }

  val extended = UnivoTheme.extendedColors
  val scrollState = rememberScrollState()

  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(title = "UNIVO Account", onBackClick = onBackClick)

    Box(
      modifier =
        Modifier.weight(1f)
          .fillMaxWidth()
          .windowInsetsPadding(WindowInsets.navigationBars),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .widthIn(max = 520.dp)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Box(
          modifier =
            Modifier.size(84.dp)
              .clip(RoundedCornerShape(24.dp))
              .background(if (extended.isDark) Color(0xCC0A1326) else Color(0xF5FFFFFF))
              .border(1.dp, extended.glassBorder, RoundedCornerShape(24.dp))
              .padding(10.dp),
          contentAlignment = Alignment.Center,
        ) {
          UnivoFullLogo(size = 66.dp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          StatusBadge(
            text = "FIREBASE AUTH CONNECTED",
            tone = BadgeTone.SUCCESS,
            showDot = true,
          )
          Spacer(modifier = Modifier.height(10.dp))
          Text(
            text = stringResource(R.string.auth_title_signin),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Sign in securely with your Google account to initialize your private /users and public /profiles documents in Cloud Firestore.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
        }

        if (errorMessage != null) {
          UnivoErrorCard(
            title = "Sign-In Error",
            message = errorMessage.orEmpty(),
            retryLabel = "Dismiss",
            onRetry = { errorMessage = null },
          )
        }

        GlassCard(
          strong = true,
          shapeRadius = 24.dp,
          contentPadding = PaddingValues(22.dp),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              androidx.compose.material3.Icon(
                imageVector = Icons.Outlined.VerifiedUser,
                contentDescription = null,
                tint = extended.success,
                modifier = Modifier.size(20.dp),
              )
              Text(
                text = "Google Sign-In (Credential Manager)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            Text(
              text = "Single unified identity with zero-trust Firestore isolation between private email data and your public profile.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            UnivoGradientButton(
              text = if (isLoading) "Signing in…" else "Sign in with Google",
              leadingIcon = Icons.Outlined.AccountCircle,
              isLoading = isLoading,
              enabled = !isLoading,
              onClick = {
                errorMessage = null
                isLoading = true
                onGoogleSignInClicked(
                  context = context,
                  credentialManager = credentialManager,
                  scope = scope,
                  onAuthSuccess = { user ->
                    isLoading = false
                    onAuthSuccess(user)
                  },
                  onAuthError = { msg ->
                    isLoading = false
                    errorMessage = msg
                  },
                  onAuthCancelled = { isLoading = false },
                )
              },
              modifier = Modifier.fillMaxWidth(),
              testTag = "auth_google_button",
            )

            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              androidx.compose.material3.Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = "Auto-provisions /users/{uid} and /profiles/{uid} on first login",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        HonestNoticeBanner(
          title = "Email/Password Sign-In Setup Note",
          body =
            "Automated provisioning configures Google Sign-In and Cloud Firestore. To add Email/Password auth later, enable Email/Password inside the Firebase Console under Authentication → Sign-in method.",
          icon = Icons.Outlined.Info,
          isWarning = false,
        )
      }
    }
  }
}
