package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.SettingsBrightness
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.UnivoTheme

/** Primary futuristic gradient button with ripple, loading state, and 50dp accessible height. */
@Composable
fun UnivoGradientButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  leadingIcon: ImageVector? = null,
  enabled: Boolean = true,
  isLoading: Boolean = false,
  testTag: String? = null,
) {
  val extended = UnivoTheme.extendedColors
  val shape = RoundedCornerShape(16.dp)
  val bgBrush =
    if (enabled) extended.brandGradient
    else
      Brush.linearGradient(
        listOf(
          MaterialTheme.colorScheme.surfaceContainerHigh,
          MaterialTheme.colorScheme.surfaceContainerHigh,
        )
      )
  val contentColor = if (enabled) Color.White else MaterialTheme.colorScheme.onSurfaceVariant

  Box(
    modifier =
      modifier
        .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
        .defaultMinSize(minHeight = 50.dp)
        .clip(shape)
        .background(bgBrush)
        .clickable(enabled = enabled && !isLoading, onClick = onClick)
        .padding(horizontal = 20.dp, vertical = 12.dp),
    contentAlignment = Alignment.Center,
  ) {
    if (isLoading) {
      CircularProgressIndicator(
        modifier = Modifier.size(20.dp),
        strokeWidth = 2.2.dp,
        color = contentColor,
      )
    } else {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
      ) {
        if (leadingIcon != null) {
          Icon(
            imageVector = leadingIcon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
          text = text,
          style = MaterialTheme.typography.labelLarge,
          color = contentColor,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}

/** Outlined glass secondary action button with minimum 50dp touch height. */
@Composable
fun UnivoSecondaryButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  leadingIcon: ImageVector? = null,
  enabled: Boolean = true,
  testTag: String? = null,
) {
  val extended = UnivoTheme.extendedColors
  OutlinedButton(
    onClick = onClick,
    enabled = enabled,
    shape = RoundedCornerShape(16.dp),
    border = BorderStroke(1.dp, extended.glassBorder),
    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
    modifier =
      modifier
        .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
        .defaultMinSize(minHeight = 50.dp),
  ) {
    if (leadingIcon != null) {
      Icon(
        imageVector = leadingIcon,
        contentDescription = null,
        modifier = Modifier.size(18.dp),
        tint = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.width(8.dp))
    }
    Text(
      text = text,
      style = MaterialTheme.typography.labelLarge,
      color = MaterialTheme.colorScheme.onSurface,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

/** Reusable rounded text field with optional password toggle and inline error feedback. */
@Composable
fun UnivoTextField(
  value: String,
  onValueChange: (String) -> Unit,
  label: String,
  modifier: Modifier = Modifier,
  placeholder: String? = null,
  leadingIcon: ImageVector? = null,
  isPassword: Boolean = false,
  passwordVisible: Boolean = false,
  onTogglePasswordVisibility: (() -> Unit)? = null,
  errorText: String? = null,
  singleLine: Boolean = true,
  keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
  keyboardActions: KeyboardActions = KeyboardActions.Default,
  testTag: String? = null,
) {
  val extended = UnivoTheme.extendedColors
  Column(modifier = modifier.fillMaxWidth()) {
    OutlinedTextField(
      value = value,
      onValueChange = onValueChange,
      modifier =
        Modifier
          .fillMaxWidth()
          .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
      label = { Text(text = label, style = MaterialTheme.typography.bodyMedium) },
      placeholder =
        if (placeholder != null) {
          { Text(text = placeholder, style = MaterialTheme.typography.bodyMedium) }
        } else null,
      leadingIcon =
        if (leadingIcon != null) {
          {
            Icon(
              imageVector = leadingIcon,
              contentDescription = null,
              modifier = Modifier.size(20.dp),
            )
          }
        } else null,
      trailingIcon =
        if (isPassword && onTogglePasswordVisibility != null) {
          {
            IconButton(onClick = onTogglePasswordVisibility) {
              Icon(
                imageVector =
                  if (passwordVisible) Icons.Outlined.VisibilityOff
                  else Icons.Outlined.Visibility,
                contentDescription = stringResource(R.string.auth_toggle_password),
                modifier = Modifier.size(20.dp),
              )
            }
          }
        } else null,
      isError = errorText != null,
      singleLine = singleLine,
      visualTransformation =
        if (isPassword && !passwordVisible) PasswordVisualTransformation()
        else VisualTransformation.None,
      keyboardOptions = keyboardOptions,
      keyboardActions = keyboardActions,
      shape = RoundedCornerShape(16.dp),
      colors =
        OutlinedTextFieldDefaults.colors(
          focusedBorderColor = MaterialTheme.colorScheme.primary,
          unfocusedBorderColor = extended.glassBorder,
          focusedContainerColor = extended.glassSurfaceStrong,
          unfocusedContainerColor = extended.glassSurface,
          errorBorderColor = MaterialTheme.colorScheme.error,
          errorContainerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f),
        ),
    )
    if (errorText != null) {
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = errorText,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.padding(start = 12.dp),
      )
    }
  }
}

/** Three-option segmented theme switcher persisted via DataStore. */
@Composable
fun ThemeModeSelector(
  selectedMode: ThemeMode,
  onSelectMode: (ThemeMode) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  val options =
    listOf(
      Triple(ThemeMode.SYSTEM, R.string.theme_system, Icons.Outlined.SettingsBrightness),
      Triple(ThemeMode.LIGHT, R.string.theme_light, Icons.Outlined.LightMode),
      Triple(ThemeMode.DARK, R.string.theme_dark, Icons.Outlined.DarkMode),
    )

  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .background(MaterialTheme.colorScheme.surfaceContainer)
        .border(1.dp, extended.glassBorder, RoundedCornerShape(16.dp))
        .padding(4.dp),
    horizontalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    options.forEach { (mode, labelRes, icon) ->
      val selected = mode == selectedMode
      Surface(
        modifier =
          Modifier
            .weight(1f)
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onSelectMode(mode) }
            .testTag("theme_option_${mode.name.lowercase()}"),
        shape = RoundedCornerShape(12.dp),
        color =
          if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        border =
          if (selected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
          else null,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint =
              if (selected) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.labelLarge,
            color =
              if (selected) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

/** Transparent notice banner explaining real backend readiness without fake success claims. */
@Composable
fun HonestNoticeBanner(
  title: String,
  body: String,
  modifier: Modifier = Modifier,
  icon: ImageVector = Icons.Outlined.Info,
  isWarning: Boolean = true,
) {
  val extended = UnivoTheme.extendedColors
  val containerColor = if (isWarning) extended.warningContainer else extended.infoContainer
  val accentColor = if (isWarning) extended.warning else MaterialTheme.colorScheme.primary

  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .background(containerColor)
        .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
        .padding(14.dp),
    verticalAlignment = Alignment.Top,
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = accentColor,
      modifier = Modifier.padding(top = 1.dp).size(20.dp),
    )
    Spacer(modifier = Modifier.width(12.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(3.dp))
      Text(
        text = body,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

/** Accessible 48dp touch-target filter pill chip. */
@Composable
fun UnivoFilterChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String? = null,
) {
  val extended = UnivoTheme.extendedColors
  Surface(
    modifier =
      modifier
        .defaultMinSize(minHeight = 48.dp)
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick)
        .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
    shape = RoundedCornerShape(14.dp),
    color =
      if (selected) MaterialTheme.colorScheme.primaryContainer else extended.glassSurface,
    border =
      BorderStroke(
        1.dp,
        if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
        else extended.glassBorder,
      ),
  ) {
    Box(
      modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
      contentAlignment = Alignment.Center,
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color =
          if (selected) MaterialTheme.colorScheme.primary
          else MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
      )
    }
  }
}
