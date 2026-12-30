package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.UnivoTheme

/**
 * Full-bleed atmospheric backdrop featuring subtle electric blue, deep purple, and cyan
 * radial glows that adapt gracefully between Cosmic Dark and Porcelain Light themes.
 */
@Composable
fun CosmicBackground(
  modifier: Modifier = Modifier,
  content: @Composable BoxScope.() -> Unit,
) {
  val extended = UnivoTheme.extendedColors
  val baseColor = MaterialTheme.colorScheme.background

  Box(modifier = modifier.fillMaxSize().background(baseColor)) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawCircle(
        brush =
          Brush.radialGradient(
            colors = listOf(extended.glowBlue, Color.Transparent),
            center = Offset(size.width * 0.14f, size.height * 0.08f),
            radius = size.maxDimension * 0.52f,
          ),
        center = Offset(size.width * 0.14f, size.height * 0.08f),
        radius = size.maxDimension * 0.52f,
      )
      drawCircle(
        brush =
          Brush.radialGradient(
            colors = listOf(extended.glowPurple, Color.Transparent),
            center = Offset(size.width * 0.92f, size.height * 0.24f),
            radius = size.maxDimension * 0.46f,
          ),
        center = Offset(size.width * 0.92f, size.height * 0.24f),
        radius = size.maxDimension * 0.46f,
      )
      drawCircle(
        brush =
          Brush.radialGradient(
            colors = listOf(extended.glowCyan, Color.Transparent),
            center = Offset(size.width * 0.52f, size.height * 0.88f),
            radius = size.maxDimension * 0.48f,
          ),
        center = Offset(size.width * 0.52f, size.height * 0.88f),
        radius = size.maxDimension * 0.48f,
      )
    }
    content()
  }
}

/**
 * Glassmorphic container card with translucent surface, hairline luminous border,
 * and optional ripple click action.
 */
@Composable
fun GlassCard(
  modifier: Modifier = Modifier,
  shapeRadius: Dp = 22.dp,
  contentPadding: PaddingValues = PaddingValues(16.dp),
  strong: Boolean = false,
  accentBorder: Color? = null,
  onClick: (() -> Unit)? = null,
  testTag: String? = null,
  content: @Composable ColumnScope.() -> Unit,
) {
  val extended = UnivoTheme.extendedColors
  val shape = RoundedCornerShape(shapeRadius)
  val bg = if (strong) extended.glassSurfaceStrong else extended.glassSurface
  val borderColor = accentBorder ?: extended.glassBorder

  val taggedModifier = if (testTag != null) modifier.testTag(testTag) else modifier

  Surface(
    modifier =
      taggedModifier
        .clip(shape)
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
    shape = shape,
    color = bg,
    border = BorderStroke(1.dp, borderColor),
    tonalElevation = if (extended.isDark) 2.dp else 1.dp,
    shadowElevation = if (extended.isDark) 0.dp else 4.dp,
  ) {
    Column(modifier = Modifier.padding(contentPadding), content = content)
  }
}

/** Renders the attached transparent UNIVO emblem mark without boxy backgrounds. */
@Composable
fun UnivoMarkIcon(size: Dp = 32.dp, modifier: Modifier = Modifier) {
  val cd = stringResource(R.string.brand_mark_cd)
  Image(
    painter = painterResource(id = R.drawable.univo_mark_transparent),
    contentDescription = cd,
    modifier = modifier.size(size),
    contentScale = ContentScale.Fit,
  )
}

/** Renders the full transparent UNIVO logo wordmark. */
@Composable
fun UnivoFullLogo(size: Dp = 96.dp, modifier: Modifier = Modifier) {
  val cd = stringResource(R.string.brand_logo_cd)
  Image(
    painter = painterResource(id = R.drawable.univo_logo_transparent),
    contentDescription = cd,
    modifier = modifier.size(size),
    contentScale = ContentScale.Fit,
  )
}

/** Top-bar lockup pairing the UNIVO mark with clean geometric typography and 3.0 pill. */
@Composable
fun UnivoBrandLockup(modifier: Modifier = Modifier) {
  val cd = stringResource(R.string.brand_logo_cd)
  Row(
    modifier = modifier.semantics { contentDescription = cd },
    verticalAlignment = Alignment.CenterVertically,
  ) {
    UnivoMarkIcon(size = 28.dp)
    Spacer(modifier = Modifier.width(8.dp))
    Text(
      text = stringResource(R.string.app_name),
      style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
      color = MaterialTheme.colorScheme.onBackground,
    )
    Spacer(modifier = Modifier.width(6.dp))
    Box(
      modifier =
        Modifier
          .clip(RoundedCornerShape(6.dp))
          .background(MaterialTheme.colorScheme.primaryContainer)
          .border(
            1.dp,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
            RoundedCornerShape(6.dp),
          )
          .padding(horizontal = 5.dp, vertical = 2.dp),
    ) {
      Text(
        text = stringResource(R.string.app_version),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
      )
    }
  }
}

enum class BadgeTone {
  INFO,
  SUCCESS,
  WARNING,
  NEUTRAL,
  ACCENT,
}

@Composable
fun StatusBadge(
  text: String,
  tone: BadgeTone = BadgeTone.INFO,
  showDot: Boolean = false,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  val (containerColor, contentColor) =
    when (tone) {
      BadgeTone.INFO ->
        MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.primary
      BadgeTone.SUCCESS -> extended.successContainer to extended.success
      BadgeTone.WARNING -> extended.warningContainer to extended.warning
      BadgeTone.ACCENT ->
        MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.secondary
      BadgeTone.NEUTRAL ->
        MaterialTheme.colorScheme.surfaceContainerHigh to
          MaterialTheme.colorScheme.onSurfaceVariant
    }

  Row(
    modifier =
      modifier
        .clip(CircleShape)
        .background(containerColor)
        .border(0.75.dp, contentColor.copy(alpha = 0.28f), CircleShape)
        .padding(horizontal = 10.dp, vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(5.dp),
  ) {
    if (showDot) {
      Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(contentColor))
    }
    Text(
      text = text,
      style = MaterialTheme.typography.labelSmall,
      color = contentColor,
      maxLines = 1,
    )
  }
}

@Composable
fun UnivoSectionHeader(
  title: String,
  modifier: Modifier = Modifier,
  actionLabel: String? = null,
  onAction: (() -> Unit)? = null,
  actionTestTag: String? = null,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.headlineSmall,
      color = MaterialTheme.colorScheme.onBackground,
    )
    if (actionLabel != null && onAction != null) {
      TextButton(
        onClick = onAction,
        modifier = if (actionTestTag != null) Modifier.testTag(actionTestTag) else Modifier,
      ) {
        Text(
          text = actionLabel,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }
    }
  }
}
