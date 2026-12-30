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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.NotificationsOff
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PhaseStatus
import com.example.data.UnivoEcosystemCatalog
import com.example.data.UnivoService
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.HonestNoticeBanner
import com.example.ui.components.StatusBadge
import com.example.ui.components.ThemeModeSelector
import com.example.ui.components.UnivoDetailTopBar
import com.example.ui.components.UnivoEmptyState
import com.example.ui.components.UnivoFullLogo
import com.example.ui.components.UnivoSectionHeader
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.UnivoTheme

@Composable
fun SearchScreen(
  query: String,
  results: List<UnivoService>,
  onQueryChange: (String) -> Unit,
  onServiceClick: (String) -> Unit,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(title = stringResource(R.string.search_title), onBackClick = onBackClick)
    Box(
      modifier = Modifier.weight(1f).fillMaxWidth(),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier =
          Modifier.fillMaxSize()
            .widthIn(max = 720.dp)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        item {
          OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth().testTag("global_search_input"),
            placeholder = { Text(text = stringResource(R.string.search_hint)) },
            leadingIcon = {
              Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
              )
            },
            trailingIcon =
              if (query.isNotEmpty()) {
                {
                  IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                      imageVector = Icons.Outlined.Close,
                      contentDescription = stringResource(R.string.nav_close),
                      modifier = Modifier.size(18.dp),
                    )
                  }
                }
              } else null,
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = extended.glassBorder,
                focusedContainerColor = extended.glassSurfaceStrong,
                unfocusedContainerColor = extended.glassSurface,
              ),
          )
        }

        item {
          HonestNoticeBanner(
            title = "Local Phase 1 Service Index",
            body = stringResource(R.string.search_notice),
            isWarning = false,
          )
        }

        if (results.isEmpty()) {
          item {
            UnivoEmptyState(
              icon = Icons.Outlined.SearchOff,
              title = stringResource(R.string.universe_empty_title),
              body = "Try searching for AI, Reels, Messenger, Market, Cloud, or Security.",
              actionLabel = "Reset Search",
              onAction = { onQueryChange("") },
            )
          }
        } else {
          items(results, key = { it.id }) { service ->
            GlassCard(
              shapeRadius = 18.dp,
              contentPadding = PaddingValues(14.dp),
              onClick = { onServiceClick(service.id) },
              testTag = "search_result_${service.id}",
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(42.dp)
                      .clip(RoundedCornerShape(12.dp))
                      .background(service.accentColor.copy(alpha = 0.16f))
                      .border(
                        1.dp,
                        service.accentColor.copy(alpha = 0.35f),
                        RoundedCornerShape(12.dp),
                      ),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = service.icon,
                    contentDescription = service.name,
                    tint = service.accentColor,
                    modifier = Modifier.size(21.dp),
                  )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = service.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "${service.category.label} · ${service.shortTagline}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                StatusBadge(text = service.readinessLabel, tone = BadgeTone.NEUTRAL)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun NotificationsScreen(
  onBackClick: () -> Unit,
  onOpenSettings: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(
      title = stringResource(R.string.notifications_title),
      onBackClick = onBackClick,
    )
    Box(
      modifier = Modifier.weight(1f).fillMaxWidth(),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier =
          Modifier.fillMaxSize()
            .widthIn(max = 720.dp)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        item {
          UnivoEmptyState(
            icon = Icons.Outlined.NotificationsOff,
            title = stringResource(R.string.notifications_empty_title),
            body = stringResource(R.string.notifications_empty_body),
            badgeText = "FCM PENDING",
            actionLabel = "View Integration Status",
            onAction = onOpenSettings,
            actionTestTag = "notifications_open_settings",
          )
        }

        item {
          UnivoSectionHeader(title = "Local System Status")
        }

        item {
          GlassCard(contentPadding = PaddingValues(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
              Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = UnivoTheme.extendedColors.success,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = "UNIVO 3.0 Foundation Ready",
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "Design system, adaptive navigation, 17-service Universe hub, local theme persistence, and Auth UI validation are active.",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun MessengerScreen(
  onBackClick: () -> Unit,
  onViewRequirements: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(
      title = stringResource(R.string.messenger_title),
      onBackClick = onBackClick,
    )
    Box(
      modifier =
        Modifier
          .weight(1f)
          .fillMaxWidth()
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(16.dp),
      contentAlignment = Alignment.Center,
    ) {
      Column(modifier = Modifier.widthIn(max = 520.dp)) {
        UnivoEmptyState(
          icon = Icons.AutoMirrored.Outlined.Chat,
          title = stringResource(R.string.messenger_empty_title),
          body = stringResource(R.string.messenger_empty_body),
          badgeText = "PHASE 3 · MESSAGING",
          actionLabel = "Inspect Messenger Blueprint",
          onAction = onViewRequirements,
          actionTestTag = "messenger_blueprint_button",
        )
      }
    }
  }
}

@Composable
fun SettingsScreen(
  themeMode: ThemeMode,
  onSelectThemeMode: (ThemeMode) -> Unit,
  onOpenDesignSystem: () -> Unit,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(title = stringResource(R.string.settings_title), onBackClick = onBackClick)
    Box(
      modifier = Modifier.weight(1f).fillMaxWidth(),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier =
          Modifier.fillMaxSize()
            .widthIn(max = 720.dp)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
      ) {
        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = stringResource(R.string.settings_section_appearance))
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              ThemeModeSelector(selectedMode = themeMode, onSelectMode = onSelectThemeMode)
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = stringResource(R.string.settings_section_design))
            GlassCard(
              contentPadding = PaddingValues(16.dp),
              onClick = onOpenDesignSystem,
              testTag = "settings_open_design_system",
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Outlined.Layers,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = stringResource(R.string.design_system_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "Colors, typography, buttons, cards, inputs & states",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                Icon(
                  imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = stringResource(R.string.settings_section_integrations))
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              UnivoEcosystemCatalog.integrations.forEachIndexed { index, item ->
                if (index > 0) {
                  Spacer(modifier = Modifier.height(10.dp))
                  Box(
                    modifier =
                      Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(extended.hairlineDivider)
                  )
                  Spacer(modifier = Modifier.height(10.dp))
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.Top,
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = item.name,
                      style = MaterialTheme.typography.titleSmall,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = "${item.purpose} · ${item.requiredPhase}",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                  Spacer(modifier = Modifier.width(8.dp))
                  StatusBadge(
                    text = if (item.isConfigured) "ACTIVE" else "PENDING",
                    tone = if (item.isConfigured) BadgeTone.SUCCESS else BadgeTone.WARNING,
                    showDot = item.isConfigured,
                  )
                }
              }
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = stringResource(R.string.settings_section_roadmap))
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              UnivoEcosystemCatalog.phases.forEachIndexed { index, phase ->
                if (index > 0) {
                  Spacer(modifier = Modifier.height(10.dp))
                  Box(
                    modifier =
                      Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(extended.hairlineDivider)
                  )
                  Spacer(modifier = Modifier.height(10.dp))
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.Top,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Text(
                    text = "P${phase.number}",
                    style = MaterialTheme.typography.labelMedium,
                    color =
                      if (phase.status == PhaseStatus.IN_PROGRESS)
                        MaterialTheme.colorScheme.primary
                      else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.width(28.dp),
                  )
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = phase.title,
                      style = MaterialTheme.typography.titleSmall,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = phase.summary,
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                  StatusBadge(
                    text = phase.status.label.uppercase(),
                    tone =
                      if (phase.status == PhaseStatus.IN_PROGRESS) BadgeTone.SUCCESS
                      else BadgeTone.NEUTRAL,
                  )
                }
              }
            }
          }
        }

        item {
          GlassCard(contentPadding = PaddingValues(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              UnivoFullLogo(size = 56.dp)
              Spacer(modifier = Modifier.width(14.dp))
              Column {
                Text(
                  text = "UNIVO 3.0",
                  style = MaterialTheme.typography.headlineSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = stringResource(R.string.app_tagline),
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.primary,
                )
                Text(
                  text = "Native Android · Jetpack Compose · Phase 1",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }
    }
  }
}
