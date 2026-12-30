package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.RocketLaunch
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PhaseStatus
import com.example.data.UnivoEcosystemCatalog
import com.example.data.UnivoService
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.StatusBadge
import com.example.ui.components.ThemeModeSelector
import com.example.ui.components.UnivoEmptyState
import com.example.ui.components.UnivoFullLogo
import com.example.ui.components.UnivoGradientButton
import com.example.ui.components.UnivoSecondaryButton
import com.example.ui.components.UnivoSectionHeader
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.UnivoCyan
import com.example.ui.theme.UnivoDeepPurple
import com.example.ui.theme.UnivoElectricBlue
import com.example.ui.theme.UnivoTheme
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun HomeScreen(
  themeMode: ThemeMode,
  onSelectThemeMode: (ThemeMode) -> Unit,
  onOpenAuth: () -> Unit,
  onOpenUniverse: () -> Unit,
  onOpenService: (String) -> Unit,
  onOpenDesignSystem: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 760.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
      item {
        HeroShowcaseCard(
          onOpenAuth = onOpenAuth,
          onOpenUniverse = onOpenUniverse,
        )
      }

      item {
        EcosystemMetricsRow()
      }

      item {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          UnivoSectionHeader(
            title = stringResource(R.string.home_section_pillars),
            actionLabel = stringResource(R.string.home_section_see_all),
            onAction = onOpenUniverse,
            actionTestTag = "home_see_all_services",
          )
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(end = 4.dp),
          ) {
            items(UnivoEcosystemCatalog.featuredServices, key = { it.id }) { service ->
              FeaturedPillarCard(service = service, onClick = { onOpenService(service.id) })
            }
          }
        }
      }

      item {
        GlassCard(contentPadding = PaddingValues(18.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier =
                  Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Outlined.Palette,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(20.dp),
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = stringResource(R.string.home_section_appearance),
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "Saved locally on device",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
            StatusBadge(text = "LIVE", tone = BadgeTone.SUCCESS, showDot = true)
          }
          Spacer(modifier = Modifier.height(14.dp))
          ThemeModeSelector(selectedMode = themeMode, onSelectMode = onSelectThemeMode)
        }
      }

      item {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          UnivoSectionHeader(title = stringResource(R.string.home_section_feed))
          UnivoEmptyState(
            icon = Icons.Outlined.Public,
            title = stringResource(R.string.home_feed_empty_title),
            body = stringResource(R.string.home_feed_empty_body),
            badgeText = "NO SIMULATED DATA",
            actionLabel = stringResource(R.string.home_cta_signin),
            onAction = onOpenAuth,
            actionTestTag = "home_feed_signin_cta",
          )
        }
      }

      item {
        DesignSystemCalloutCard(onOpenDesignSystem = onOpenDesignSystem)
      }

      item {
        RoadmapPreviewCard()
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun HeroShowcaseCard(
  onOpenAuth: () -> Unit,
  onOpenUniverse: () -> Unit,
) {
  val extended = UnivoTheme.extendedColors
  val transition = rememberInfiniteTransition(label = "univo_orbit")
  val angle by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 360f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 16_000, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "orbit_angle",
    )

  GlassCard(
    strong = true,
    shapeRadius = 28.dp,
    contentPadding = PaddingValues(0.dp),
    accentBorder = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
  ) {
    Box(modifier = Modifier.fillMaxWidth()) {
      Canvas(modifier = Modifier.matchParentSize()) {
        val center = Offset(size.width * 0.84f, size.height * 0.24f)
        val outerR = size.minDimension * 0.44f
        val innerR = size.minDimension * 0.29f
        drawCircle(
          brush =
            Brush.radialGradient(
              colors = listOf(UnivoElectricBlue.copy(alpha = 0.24f), Color.Transparent),
              center = center,
              radius = outerR * 1.4f,
            ),
          center = center,
          radius = outerR * 1.4f,
        )
        drawCircle(
          color = UnivoCyan.copy(alpha = 0.25f),
          radius = outerR,
          center = center,
          style = Stroke(width = 1.5f),
        )
        drawCircle(
          color = UnivoDeepPurple.copy(alpha = 0.3f),
          radius = innerR,
          center = center,
          style = Stroke(width = 1.2f),
        )
        val rad = Math.toRadians(angle.toDouble())
        val satellite =
          Offset(
            x = center.x + (outerR * cos(rad)).toFloat(),
            y = center.y + (outerR * sin(rad)).toFloat(),
          )
        drawCircle(color = UnivoCyan, radius = 6f, center = satellite)
      }

      Column(modifier = Modifier.fillMaxWidth().padding(22.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          StatusBadge(
            text = stringResource(R.string.home_badge),
            tone = BadgeTone.INFO,
            showDot = true,
          )
          Box(
            modifier =
              Modifier
                .size(68.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                  if (extended.isDark) Color(0xCC0A1326) else Color(0xF2FFFFFF)
                )
                .border(1.dp, extended.glassBorder, RoundedCornerShape(20.dp))
                .padding(8.dp),
            contentAlignment = Alignment.Center,
          ) {
            UnivoFullLogo(size = 54.dp)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = stringResource(R.string.home_hero_title),
          style = MaterialTheme.typography.displayMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = stringResource(R.string.app_tagline).uppercase(),
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.primary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = stringResource(R.string.home_hero_subtitle),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          UnivoGradientButton(
            text = stringResource(R.string.home_cta_signin),
            leadingIcon = Icons.Outlined.PersonOutline,
            onClick = onOpenAuth,
            modifier = Modifier.weight(1f),
            testTag = "home_hero_signin_button",
          )
          UnivoSecondaryButton(
            text = stringResource(R.string.home_cta_explore),
            leadingIcon = Icons.Outlined.GridView,
            onClick = onOpenUniverse,
            modifier = Modifier.weight(1f),
            testTag = "home_hero_explore_button",
          )
        }
      }
    }
  }
}

@Composable
private fun EcosystemMetricsRow() {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    MetricTile(
      value = "${UnivoEcosystemCatalog.services.size}",
      label = "Services",
      accent = UnivoElectricBlue,
      modifier = Modifier.weight(1f),
    )
    MetricTile(
      value = "P1",
      label = "Active Phase",
      accent = UnivoCyan,
      modifier = Modifier.weight(1f),
    )
    val cloudItems = UnivoEcosystemCatalog.integrations.drop(1)
    MetricTile(
      value = "${cloudItems.count { it.isConfigured }}/${cloudItems.size}",
      label = "Cloud Live",
      accent = UnivoDeepPurple,
      modifier = Modifier.weight(1f),
    )
  }
}

@Composable
private fun MetricTile(
  value: String,
  label: String,
  accent: Color,
  modifier: Modifier = Modifier,
) {
  GlassCard(modifier = modifier, shapeRadius = 18.dp, contentPadding = PaddingValues(14.dp)) {
    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(accent))
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
      color = MaterialTheme.colorScheme.onSurface,
      maxLines = 1,
    )
    Text(
      text = label,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Composable
private fun FeaturedPillarCard(
  service: UnivoService,
  onClick: () -> Unit,
) {
  GlassCard(
    modifier = Modifier.width(168.dp),
    shapeRadius = 20.dp,
    contentPadding = PaddingValues(16.dp),
    onClick = onClick,
    testTag = "featured_pillar_${service.id}",
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier =
          Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(service.accentColor.copy(alpha = 0.16f))
            .border(1.dp, service.accentColor.copy(alpha = 0.35f), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = service.icon,
          contentDescription = service.name,
          tint = service.accentColor,
          modifier = Modifier.size(21.dp),
        )
      }
      StatusBadge(text = service.readinessLabel, tone = BadgeTone.NEUTRAL)
    }
    Spacer(modifier = Modifier.height(14.dp))
    Text(
      text = service.name,
      style = MaterialTheme.typography.titleMedium,
      color = MaterialTheme.colorScheme.onSurface,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
    Spacer(modifier = Modifier.height(3.dp))
    Text(
      text = service.shortTagline,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      maxLines = 2,
      minLines = 2,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Composable
private fun DesignSystemCalloutCard(onOpenDesignSystem: () -> Unit) {
  GlassCard(
    contentPadding = PaddingValues(18.dp),
    onClick = onOpenDesignSystem,
    testTag = "home_design_system_card",
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier =
          Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(UnivoTheme.extendedColors.brandGradient),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Outlined.Layers,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(22.dp),
        )
      }
      Spacer(modifier = Modifier.width(14.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = stringResource(R.string.home_design_system_cta),
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = "Inspect tokens, buttons, inputs, glass cards & states",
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

@Composable
private fun RoadmapPreviewCard() {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    UnivoSectionHeader(title = stringResource(R.string.home_section_roadmap))
    GlassCard(contentPadding = PaddingValues(16.dp)) {
      UnivoEcosystemCatalog.phases.take(5).forEachIndexed { index, phase ->
        if (index > 0) {
          Spacer(modifier = Modifier.height(10.dp))
          Box(
            modifier =
              Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(UnivoTheme.extendedColors.hairlineDivider)
          )
          Spacer(modifier = Modifier.height(10.dp))
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.Top,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Box(
            modifier =
              Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                  if (phase.status == PhaseStatus.IN_PROGRESS)
                    MaterialTheme.colorScheme.primaryContainer
                  else MaterialTheme.colorScheme.surfaceContainerHigh
                ),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = "${phase.number}",
              style = MaterialTheme.typography.labelMedium,
              color =
                if (phase.status == PhaseStatus.IN_PROGRESS) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = phase.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
              )
              Spacer(modifier = Modifier.width(6.dp))
              StatusBadge(
                text = phase.status.label.uppercase(),
                tone =
                  if (phase.status == PhaseStatus.IN_PROGRESS) BadgeTone.SUCCESS
                  else BadgeTone.NEUTRAL,
                showDot = phase.status == PhaseStatus.IN_PROGRESS,
              )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = phase.summary,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
      Spacer(modifier = Modifier.height(12.dp))
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Outlined.RocketLaunch,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(16.dp),
        )
        Text(
          text = "Phases 6–10 continue through Settings → Development Phases",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}
