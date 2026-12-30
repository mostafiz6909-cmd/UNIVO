package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ServiceCategory
import com.example.data.UnivoService
import com.example.ui.components.BadgeTone
import com.example.ui.components.GlassCard
import com.example.ui.components.StatusBadge
import com.example.ui.components.UnivoEmptyState
import com.example.ui.components.UnivoFilterChip
import com.example.ui.theme.UnivoTheme
import com.example.ui.viewmodel.UniverseFilterState

@Composable
fun UniverseScreen(
  filterState: UniverseFilterState,
  services: List<UnivoService>,
  onQueryChange: (String) -> Unit,
  onSelectCategory: (ServiceCategory) -> Unit,
  onServiceClick: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors

  BoxWithConstraints(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    val columns =
      when {
        maxWidth >= 900.dp -> 4
        maxWidth >= 600.dp -> 3
        else -> 2
      }
    val chunkedServices = services.chunked(columns)

    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 1040.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = stringResource(R.string.universe_title),
              style = MaterialTheme.typography.displaySmall,
              color = MaterialTheme.colorScheme.onBackground,
            )
            StatusBadge(text = "${services.size} / 17", tone = BadgeTone.INFO)
          }
          Text(
            text = stringResource(R.string.universe_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      item {
        OutlinedTextField(
          value = filterState.query,
          onValueChange = onQueryChange,
          modifier = Modifier.fillMaxWidth().testTag("universe_search_input"),
          placeholder = {
            Text(
              text = stringResource(R.string.universe_search_hint),
              style = MaterialTheme.typography.bodyMedium,
            )
          },
          leadingIcon = {
            Icon(
              imageVector = Icons.Outlined.Search,
              contentDescription = null,
              modifier = Modifier.size(20.dp),
            )
          },
          trailingIcon =
            if (filterState.query.isNotEmpty()) {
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
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(ServiceCategory.entries, key = { it.name }) { category ->
            UnivoFilterChip(
              label = category.label,
              selected = category == filterState.selectedCategory,
              onClick = { onSelectCategory(category) },
              testTag = "universe_filter_${category.name.lowercase()}",
            )
          }
        }
      }

      if (services.isEmpty()) {
        item {
          UnivoEmptyState(
            icon = Icons.Outlined.SearchOff,
            title = stringResource(R.string.universe_empty_title),
            body = stringResource(R.string.universe_empty_body),
            actionLabel = "Clear Filters",
            onAction = {
              onQueryChange("")
              onSelectCategory(ServiceCategory.ALL)
            },
            actionTestTag = "universe_clear_filters",
          )
        }
      } else {
        items(chunkedServices.size) { rowIndex ->
          val rowItems = chunkedServices[rowIndex]
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            rowItems.forEach { service ->
              UniverseServiceTile(
                service = service,
                onClick = { onServiceClick(service.id) },
                modifier = Modifier.weight(1f),
              )
            }
            repeat(columns - rowItems.size) {
              Spacer(modifier = Modifier.weight(1f))
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun UniverseServiceTile(
  service: UnivoService,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  GlassCard(
    modifier = modifier,
    shapeRadius = 20.dp,
    contentPadding = PaddingValues(15.dp),
    onClick = onClick,
    testTag = "service_tile_${service.id}",
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.Top,
    ) {
      Box(
        modifier =
          Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(service.accentColor.copy(alpha = 0.16f))
            .border(1.dp, service.accentColor.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = service.icon,
          contentDescription = service.name,
          tint = service.accentColor,
          modifier = Modifier.size(22.dp),
        )
      }
      StatusBadge(
        text = service.readinessLabel,
        tone = if (service.id == "search") BadgeTone.SUCCESS else BadgeTone.NEUTRAL,
      )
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
