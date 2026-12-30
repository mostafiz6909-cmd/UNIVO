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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.HonestNoticeBanner
import com.example.ui.components.StatusBadge
import com.example.ui.components.ThemeModeSelector
import com.example.ui.components.UnivoConfirmDialog
import com.example.ui.components.UnivoDetailTopBar
import com.example.ui.components.UnivoEmptyState
import com.example.ui.components.UnivoErrorCard
import com.example.ui.components.UnivoFilterChip
import com.example.ui.components.UnivoGradientButton
import com.example.ui.components.UnivoLoadingCard
import com.example.ui.components.UnivoSecondaryButton
import com.example.ui.components.UnivoSectionHeader
import com.example.ui.components.UnivoTextField
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.UnivoCyan
import com.example.ui.theme.UnivoDeepPurple
import com.example.ui.theme.UnivoElectricBlue
import com.example.ui.theme.UnivoSuccess
import com.example.ui.theme.UnivoWarning

@Composable
fun DesignSystemScreen(
  themeMode: ThemeMode,
  onSelectThemeMode: (ThemeMode) -> Unit,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var sampleText by remember { mutableStateOf("") }
  var selectedChip by remember { mutableStateOf("Glass") }
  var showSampleDialog by remember { mutableStateOf(false) }

  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(
      title = stringResource(R.string.design_system_title),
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
        verticalArrangement = Arrangement.spacedBy(18.dp),
      ) {
        item {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            UnivoSectionHeader(title = "Theme Engine")
            ThemeModeSelector(selectedMode = themeMode, onSelectMode = onSelectThemeMode)
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = "Brand Tokens")
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                SwatchTile("Electric", UnivoElectricBlue, Modifier.weight(1f))
                SwatchTile("Purple", UnivoDeepPurple, Modifier.weight(1f))
                SwatchTile("Cyan", UnivoCyan, Modifier.weight(1f))
                SwatchTile("Success", UnivoSuccess, Modifier.weight(1f))
                SwatchTile("Warn", UnivoWarning, Modifier.weight(1f))
              }
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = "Typography")
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Display / Space Grotesk", style = MaterialTheme.typography.displaySmall)
                Text("Headline / Space Grotesk", style = MaterialTheme.typography.headlineSmall)
                Text("Title / Plus Jakarta Sans", style = MaterialTheme.typography.titleMedium)
                Text(
                  "Body text uses Plus Jakarta Sans for balanced legibility across mobile and tablet screens.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text("TOKEN_MONO · 3.0.0", style = MaterialTheme.typography.labelMedium)
              }
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = "Buttons & Badges")
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                UnivoGradientButton(
                  text = "Primary Gradient Action",
                  leadingIcon = Icons.Outlined.AutoAwesome,
                  onClick = { showSampleDialog = true },
                  modifier = Modifier.fillMaxWidth(),
                  testTag = "ds_open_dialog_button",
                )
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  UnivoSecondaryButton(
                    text = "Secondary",
                    onClick = {},
                    modifier = Modifier.weight(1f),
                  )
                  UnivoGradientButton(
                    text = "Disabled",
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.weight(1f),
                  )
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  item { StatusBadge("INFO", BadgeTone.INFO, showDot = true) }
                  item { StatusBadge("ACTIVE", BadgeTone.SUCCESS, showDot = true) }
                  item { StatusBadge("PENDING", BadgeTone.WARNING, showDot = true) }
                  item { StatusBadge("ACCENT", BadgeTone.ACCENT) }
                  item { StatusBadge("NEUTRAL", BadgeTone.NEUTRAL) }
                }
              }
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = "Inputs & Filter Chips")
            GlassCard(contentPadding = PaddingValues(16.dp)) {
              Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                UnivoTextField(
                  value = sampleText,
                  onValueChange = { sampleText = it },
                  label = "Sample Input",
                  placeholder = "Type to test focus state…",
                  leadingIcon = Icons.Outlined.Email,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  listOf("Glass", "Tokens", "Motion").forEach { label ->
                    UnivoFilterChip(
                      label = label,
                      selected = selectedChip == label,
                      onClick = { selectedChip = label },
                    )
                  }
                }
              }
            }
          }
        }

        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            UnivoSectionHeader(title = "Feedback States")
            UnivoLoadingCard(label = "Loading state component preview")
            HonestNoticeBanner(
              title = "Informational Banner",
              body = "Used to communicate backend readiness and honest setup requirements.",
              isWarning = false,
            )
            UnivoErrorCard(
              title = "Error State Preview",
              message = "Displays actionable failure feedback without faking success.",
              retryLabel = "Open Dialog",
              onRetry = { showSampleDialog = true },
            )
            UnivoEmptyState(
              icon = Icons.Outlined.CloudOff,
              title = "Empty State Preview",
              body = "Guides users clearly before live data is connected.",
            )
          }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
      }
    }
  }

  if (showSampleDialog) {
    UnivoConfirmDialog(
      title = "Reusable Dialog",
      message = "UNIVO dialogs use glass surfaces, rounded 24dp corners, and clear accessible actions.",
      confirmLabel = "Done",
      dismissLabel = "Cancel",
      onConfirm = { showSampleDialog = false },
      onDismiss = { showSampleDialog = false },
      icon = Icons.Outlined.Info,
    )
  }
}

@Composable
private fun SwatchTile(name: String, color: Color, modifier: Modifier = Modifier) {
  Column(
    modifier = modifier,
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    Box(
      modifier =
        Modifier
          .fillMaxWidth()
          .height(44.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(color)
          .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
    )
    Text(
      text = name,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      maxLines = 1,
    )
  }
}
