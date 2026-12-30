package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.UnivoEcosystemCatalog
import com.example.data.firebase.ProfileVisibility
import com.example.data.firebase.PublicProfile
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.HonestNoticeBanner
import com.example.ui.components.StatusBadge
import com.example.ui.components.UnivoEmptyState
import com.example.ui.components.UnivoErrorCard
import com.example.ui.components.UnivoFilterChip
import com.example.ui.components.UnivoGradientButton
import com.example.ui.components.UnivoLoadingCard
import com.example.ui.components.UnivoSecondaryButton
import com.example.ui.components.UnivoTextField
import com.example.ui.theme.UnivoDeepPurple
import com.example.ui.theme.UnivoElectricBlue
import com.example.ui.theme.UnivoTheme
import com.example.ui.viewmodel.AccountUiState

@Composable
fun ReelsScreen(
  onViewRequirements: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            listOf(
              Color(0xFF0A0F1F),
              UnivoDeepPurple.copy(alpha = 0.25f),
              MaterialTheme.colorScheme.background,
            )
          )
        )
        .padding(16.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      StatusBadge(
        text = stringResource(R.string.reels_badge),
        tone = BadgeTone.ACCENT,
        showDot = true,
      )
      UnivoEmptyState(
        icon = Icons.Outlined.Movie,
        title = stringResource(R.string.reels_empty_title),
        body = stringResource(R.string.reels_empty_body),
        badgeText = "STREAMING BACKEND PENDING",
        actionLabel = stringResource(R.string.reels_cta_roadmap),
        onAction = onViewRequirements,
        actionTestTag = "reels_requirements_button",
      )
    }
  }
}

@Composable
fun CreateScreen(
  onSelectService: (String) -> Unit,
  onOpenAuth: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = stringResource(R.string.create_title),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = stringResource(R.string.create_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      item {
        HonestNoticeBanner(
          title = "Publishing Unlocks With Storage & Streams",
          body = "Firebase Auth and Firestore are connected for accounts and profiles. Media storage and live streaming unlock publishing in Phases 2–4.",
          isWarning = true,
        )
      }

      items(UnivoEcosystemCatalog.createOptions, key = { it.id }) { option ->
        GlassCard(
          shapeRadius = 20.dp,
          contentPadding = PaddingValues(16.dp),
          onClick = { onSelectService(option.serviceId) },
          testTag = "create_option_${option.id}",
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier =
                Modifier.size(46.dp)
                  .clip(RoundedCornerShape(14.dp))
                  .background(option.accentColor.copy(alpha = 0.16f))
                  .border(1.dp, option.accentColor.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = option.icon,
                contentDescription = option.title,
                tint = option.accentColor,
                modifier = Modifier.size(23.dp),
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Text(
                  text = option.title,
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                StatusBadge(text = option.phaseLabel.uppercase(), tone = BadgeTone.NEUTRAL)
              }
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = option.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      item {
        Spacer(modifier = Modifier.height(4.dp))
        UnivoGradientButton(
          text = stringResource(R.string.home_cta_signin),
          onClick = onOpenAuth,
          modifier = Modifier.fillMaxWidth(),
          testTag = "create_signin_button",
        )
      }
      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
fun ProfileScreen(
  isSignedIn: Boolean,
  fallbackDisplayName: String?,
  fallbackEmail: String?,
  accountState: AccountUiState?,
  isSavingProfile: Boolean,
  mutationStatus: String?,
  onDismissStatus: () -> Unit,
  onSaveProfile: (String, String, String, String, ProfileVisibility, () -> Unit) -> Unit,
  onSignOut: () -> Unit,
  onOpenSignIn: () -> Unit,
  onOpenSettings: () -> Unit,
  onOpenSecurity: () -> Unit,
  onOpenDesignSystem: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var showEditDialog by remember { mutableStateOf(false) }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      if (!isSignedIn) {
        item {
          GlassCard(
            strong = true,
            shapeRadius = 26.dp,
            contentPadding = PaddingValues(22.dp),
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier =
                  Modifier.size(68.dp)
                    .clip(CircleShape)
                    .background(UnivoTheme.extendedColors.brandGradient)
                    .padding(2.dp),
                contentAlignment = Alignment.Center,
              ) {
                Box(
                  modifier =
                    Modifier.fillMaxSize()
                      .clip(CircleShape)
                      .background(MaterialTheme.colorScheme.surface),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Outlined.PersonOutline,
                    contentDescription = null,
                    tint = UnivoElectricBlue,
                    modifier = Modifier.size(32.dp),
                  )
                }
              }
              Spacer(modifier = Modifier.width(16.dp))
              Column(modifier = Modifier.weight(1f)) {
                StatusBadge(text = "GUEST MODE", tone = BadgeTone.WARNING, showDot = true)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = stringResource(R.string.profile_guest_title),
                  style = MaterialTheme.typography.headlineSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "Firebase Auth & Firestore ready",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
              text = stringResource(R.string.profile_guest_subtitle),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(18.dp))
            UnivoGradientButton(
              text = "Sign in with Google",
              onClick = onOpenSignIn,
              modifier = Modifier.fillMaxWidth(),
              testTag = "profile_signin_button",
            )
          }
        }
      } else {
        item {
          when (accountState) {
            AccountUiState.Loading, null ->
              UnivoLoadingCard(label = "Syncing UNIVO account from Cloud Firestore…")
            is AccountUiState.Error ->
              UnivoErrorCard(
                title = "Could not load Firestore profile",
                message = accountState.message,
              )
            is AccountUiState.Ready -> {
              val profile = accountState.publicProfile
              val userAcc = accountState.userAccount
              val displayName =
                profile?.displayName
                  ?: userAcc?.displayName
                  ?: fallbackDisplayName
                  ?: "UNIVO Member"
              val email = userAcc?.email ?: fallbackEmail.orEmpty()
              val username = profile?.username ?: "member"
              val bio = profile?.bio ?: "Exploring the UNIVO 3.0 digital universe."
              val location = profile?.location.orEmpty()
              val visibility = ProfileVisibility.fromRaw(profile?.visibility)

              GlassCard(
                strong = true,
                shapeRadius = 26.dp,
                contentPadding = PaddingValues(22.dp),
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Box(
                    modifier =
                      Modifier.size(68.dp)
                        .clip(CircleShape)
                        .background(UnivoTheme.extendedColors.brandGradient)
                        .padding(2.dp),
                    contentAlignment = Alignment.Center,
                  ) {
                    Box(
                      modifier =
                        Modifier.fillMaxSize()
                          .clip(CircleShape)
                          .background(MaterialTheme.colorScheme.surface),
                      contentAlignment = Alignment.Center,
                    ) {
                      Text(
                        text = displayName.firstOrNull()?.uppercase() ?: "U",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                      )
                    }
                  }
                  Spacer(modifier = Modifier.width(16.dp))
                  Column(modifier = Modifier.weight(1f)) {
                    StatusBadge(
                      text = "CONNECTED · ${visibility.value.uppercase()}",
                      tone = BadgeTone.SUCCESS,
                      showDot = true,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                      text = displayName,
                      style = MaterialTheme.typography.headlineSmall,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = "@$username",
                      style = MaterialTheme.typography.labelMedium,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                  text = bio,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                if (location.isNotBlank()) {
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = location,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                if (email.isNotBlank()) {
                  Spacer(modifier = Modifier.height(6.dp))
                  Text(
                    text = "Private email (/users): $email",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  ProfileStatPill("Followers", "${profile?.followersCount ?: 0}", Modifier.weight(1f))
                  ProfileStatPill("Following", "${profile?.followingCount ?: 0}", Modifier.weight(1f))
                  ProfileStatPill("Posts", "${profile?.postsCount ?: 0}", Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  UnivoGradientButton(
                    text = "Edit Profile",
                    leadingIcon = Icons.Outlined.Edit,
                    onClick = { showEditDialog = true },
                    modifier = Modifier.weight(1f),
                    testTag = "profile_edit_button",
                  )
                  UnivoSecondaryButton(
                    text = "Sign Out",
                    leadingIcon = Icons.AutoMirrored.Outlined.Logout,
                    onClick = onSignOut,
                    modifier = Modifier.weight(1f),
                    testTag = "profile_signout_button",
                  )
                }
              }

              if (showEditDialog && profile != null) {
                EditProfileDialog(
                  initialProfile = profile,
                  isSaving = isSavingProfile,
                  onDismiss = { showEditDialog = false },
                  onSave = { newUsername, newName, newBio, newLocation, newVisibility ->
                    onSaveProfile(newUsername, newName, newBio, newLocation, newVisibility) {
                      showEditDialog = false
                    }
                  },
                )
              }
            }
          }
        }

        if (mutationStatus != null) {
          item {
            HonestNoticeBanner(
              title = "Firestore Sync Status",
              body = mutationStatus,
              isWarning = false,
            )
            TextButton(onClick = onDismissStatus) { Text("Dismiss") }
          }
        }
      }

      item {
        Text(
          text = stringResource(R.string.profile_quick_actions),
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }

      item {
        GlassCard(contentPadding = PaddingValues(6.dp)) {
          ProfileActionRow(
            icon = Icons.Outlined.Palette,
            title = "Appearance & Theme",
            subtitle = "Switch Light, Dark or System mode",
            onClick = onOpenSettings,
            testTag = "profile_action_appearance",
          )
          RowDivider()
          ProfileActionRow(
            icon = Icons.Outlined.Security,
            title = "Security Center",
            subtitle = "Zero-trust /users & /profiles split rules active",
            onClick = onOpenSecurity,
            testTag = "profile_action_security",
          )
          RowDivider()
          ProfileActionRow(
            icon = Icons.Outlined.Layers,
            title = "Component Library",
            subtitle = "Live design tokens & reusable UI showcase",
            onClick = onOpenDesignSystem,
            testTag = "profile_action_components",
          )
          RowDivider()
          ProfileActionRow(
            icon = Icons.Outlined.Settings,
            title = "Integrations & Settings",
            subtitle = "Check Firebase, AI, streaming & payment status",
            onClick = onOpenSettings,
            testTag = "profile_action_settings",
          )
        }
      }

      item {
        HonestNoticeBanner(
          title = "Split PII Isolation Active",
          body = "Private email data lives strictly in owner-only /users/{uid}. Public social info lives in /profiles/{uid} with server-enforced counters and immutable creation timestamps.",
          icon = Icons.Outlined.VerifiedUser,
          isWarning = false,
        )
      }
      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun EditProfileDialog(
  initialProfile: PublicProfile,
  isSaving: Boolean,
  onDismiss: () -> Unit,
  onSave: (String, String, String, String, ProfileVisibility) -> Unit,
) {
  var username by remember { mutableStateOf(initialProfile.username) }
  var displayName by remember { mutableStateOf(initialProfile.displayName) }
  var bio by remember { mutableStateOf(initialProfile.bio.orEmpty()) }
  var location by remember { mutableStateOf(initialProfile.location.orEmpty()) }
  var visibility by remember { mutableStateOf(ProfileVisibility.fromRaw(initialProfile.visibility)) }
  var validationError by remember { mutableStateOf<String?>(null) }

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = UnivoTheme.extendedColors.glassSurfaceStrong,
    shape = RoundedCornerShape(24.dp),
    title = { Text("Edit Public Profile", style = MaterialTheme.typography.headlineSmall) },
    text = {
      Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        UnivoTextField(
          value = username,
          onValueChange = { username = it; validationError = null },
          label = "Username (3–30 chars)",
          testTag = "edit_profile_username",
        )
        UnivoTextField(
          value = displayName,
          onValueChange = { displayName = it; validationError = null },
          label = "Display name",
          testTag = "edit_profile_display_name",
        )
        UnivoTextField(
          value = bio,
          onValueChange = { bio = it; validationError = null },
          label = "Bio (max 300 chars)",
          singleLine = false,
          testTag = "edit_profile_bio",
        )
        UnivoTextField(
          value = location,
          onValueChange = { location = it; validationError = null },
          label = "Location (max 80 chars)",
          testTag = "edit_profile_location",
        )
        Text("Profile visibility", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          ProfileVisibility.entries.forEach { option ->
            UnivoFilterChip(
              label = option.value.replaceFirstChar { it.uppercase() },
              selected = visibility == option,
              onClick = { visibility = option },
              testTag = "edit_visibility_${option.value}",
            )
          }
        }
        if (validationError != null) {
          Text(
            text = validationError.orEmpty(),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error,
          )
        }
      }
    },
    confirmButton = {
      TextButton(
        enabled = !isSaving,
        onClick = {
          val u = username.trim()
          val d = displayName.trim()
          when {
            u.length !in 3..30 || !u.matches(Regex("^[a-zA-Z0-9._-]+$")) ->
              validationError = "Username must be 3–30 characters (letters, digits, '.', '_', '-')."
            d.isEmpty() || d.length > 80 -> validationError = "Display name must be 1–80 chars."
            bio.trim().length > 300 -> validationError = "Bio must be 300 chars or fewer."
            location.trim().length > 80 -> validationError = "Location must be 80 chars or fewer."
            else -> onSave(u, d, bio.trim(), location.trim(), visibility)
          }
        },
        modifier = Modifier.testTag("edit_profile_save_button"),
      ) {
        Text(if (isSaving) "Saving…" else "Save")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) { Text("Cancel") }
    },
  )
}

@Composable
private fun ProfileStatPill(label: String, value: String, modifier: Modifier = Modifier) {
  Column(
    modifier =
      modifier
        .clip(RoundedCornerShape(14.dp))
        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
        .padding(vertical = 10.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Text(
      text = value,
      style = MaterialTheme.typography.titleLarge,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@Composable
private fun ProfileActionRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit,
  testTag: String,
) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick)
        .testTag(testTag)
        .padding(horizontal = 12.dp, vertical = 14.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Box(
      modifier =
        Modifier.size(40.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(MaterialTheme.colorScheme.primaryContainer),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(20.dp),
      )
    }
    Spacer(modifier = Modifier.width(12.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
    Icon(
      imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.size(18.dp),
    )
  }
}

@Composable
private fun RowDivider() {
  Box(
    modifier =
      Modifier.fillMaxWidth()
        .padding(horizontal = 12.dp)
        .height(1.dp)
        .background(UnivoTheme.extendedColors.hairlineDivider)
  )
}
