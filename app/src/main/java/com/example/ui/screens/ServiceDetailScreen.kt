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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.UnivoEcosystemCatalog
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.HonestNoticeBanner
import com.example.ui.components.StatusBadge
import com.example.ui.components.UnivoDetailTopBar
import com.example.ui.components.UnivoEmptyState
import com.example.ui.components.UnivoGradientButton
import com.example.ui.theme.UnivoTheme

@Composable
fun ServiceDetailScreen(
  serviceId: String,
  onBackClick: () -> Unit,
  onOpenAuth: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val service = UnivoEcosystemCatalog.findById(serviceId)

  Column(modifier = modifier.fillMaxSize()) {
    UnivoDetailTopBar(
      title = service?.name ?: "Service",
      onBackClick = onBackClick,
    )

    if (service == null) {
      Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
        UnivoEmptyState(
          icon = Icons.Outlined.CloudOff,
          title = "Service not found",
          body = "Return to the Universe dashboard to explore all 17 UNIVO modules.",
          actionLabel = "Go Back",
          onAction = onBackClick,
        )
      }
      return
    }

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
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        item {
          GlassCard(
            strong = true,
            shapeRadius = 26.dp,
            contentPadding = PaddingValues(22.dp),
            accentBorder = service.accentColor.copy(alpha = 0.45f),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier =
                  Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(service.accentColor.copy(alpha = 0.16f))
                    .border(
                      1.dp,
                      service.accentColor.copy(alpha = 0.4f),
                      RoundedCornerShape(18.dp),
                    ),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = service.icon,
                  contentDescription = service.name,
                  tint = service.accentColor,
                  modifier = Modifier.size(30.dp),
                )
              }
              Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                StatusBadge(text = "PHASE ${service.phase}", tone = BadgeTone.INFO, showDot = true)
                StatusBadge(text = service.category.label.uppercase(), tone = BadgeTone.NEUTRAL)
              }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
              text = service.name,
              style = MaterialTheme.typography.displaySmall,
              color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = service.shortTagline,
              style = MaterialTheme.typography.titleMedium,
              color = service.accentColor,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
              text = service.description,
              style = MaterialTheme.typography.bodyLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        item {
          HonestNoticeBanner(
            title = "Module Architecture Preview",
            body = stringResource(R.string.universe_detail_status_note),
            isWarning = true,
          )
        }

        item {
          GlassCard(contentPadding = PaddingValues(18.dp)) {
            Text(
              text = stringResource(R.string.universe_detail_features),
              style = MaterialTheme.typography.headlineSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(12.dp))
            service.plannedCapabilities.forEachIndexed { index, capability ->
              if (index > 0) Spacer(modifier = Modifier.height(10.dp))
              Row(verticalAlignment = Alignment.Top) {
                Icon(
                  imageVector = Icons.Outlined.CheckCircle,
                  contentDescription = null,
                  tint = service.accentColor,
                  modifier = Modifier.padding(top = 2.dp).size(18.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                  text = capability,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
            }
          }
        }

        item {
          GlassCard(contentPadding = PaddingValues(18.dp)) {
            Text(
              text = stringResource(R.string.universe_detail_requirements),
              style = MaterialTheme.typography.headlineSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(12.dp))
            service.requiredIntegrations.forEachIndexed { index, req ->
              if (index > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .height(1.dp)
                      .background(UnivoTheme.extendedColors.hairlineDivider)
                )
                Spacer(modifier = Modifier.height(8.dp))
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.weight(1f),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.Extension,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.onSurfaceVariant,
                      modifier = Modifier.size(15.dp),
                    )
                  }
                  Spacer(modifier = Modifier.width(10.dp))
                  Text(
                    text = req,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                }
                StatusBadge(text = "PENDING", tone = BadgeTone.WARNING)
              }
            }
          }
        }

        item {
          UnivoGradientButton(
            text = "Open Authentication UI",
            onClick = onOpenAuth,
            modifier = Modifier.fillMaxWidth(),
            testTag = "service_detail_auth_button",
          )
        }
      }
    }
  }
}
