package com.example.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.UnivoTheme

object UnivoRoutes {
  const val ROUTE_HOME = "home"
  const val ROUTE_REELS = "reels"
  const val ROUTE_CREATE = "create"
  const val ROUTE_UNIVERSE = "universe"
  const val ROUTE_PROFILE = "profile"
  const val ROUTE_AUTH = "auth"
  const val ROUTE_SEARCH = "search"
  const val ROUTE_NOTIFICATIONS = "notifications"
  const val ROUTE_MESSENGER = "messenger"
  const val ROUTE_SETTINGS = "settings"
  const val ROUTE_DESIGN_SYSTEM = "design_system"
  const val ROUTE_SERVICE_DETAIL = "service_detail/{serviceId}"

  fun serviceDetail(serviceId: String): String = "service_detail/$serviceId"
}

enum class MainDestination(
  val route: String,
  @StringRes val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
) {
  HOME(
    route = UnivoRoutes.ROUTE_HOME,
    labelRes = R.string.nav_home,
    selectedIcon = Icons.Filled.Home,
    unselectedIcon = Icons.Outlined.Home,
    testTag = "nav_home",
  ),
  REELS(
    route = UnivoRoutes.ROUTE_REELS,
    labelRes = R.string.nav_reels,
    selectedIcon = Icons.Filled.PlayCircle,
    unselectedIcon = Icons.Outlined.PlayCircle,
    testTag = "nav_reels",
  ),
  CREATE(
    route = UnivoRoutes.ROUTE_CREATE,
    labelRes = R.string.nav_create,
    selectedIcon = Icons.Filled.Add,
    unselectedIcon = Icons.Filled.Add,
    testTag = "nav_create",
  ),
  UNIVERSE(
    route = UnivoRoutes.ROUTE_UNIVERSE,
    labelRes = R.string.nav_universe,
    selectedIcon = Icons.Filled.GridView,
    unselectedIcon = Icons.Outlined.GridView,
    testTag = "nav_universe",
  ),
  PROFILE(
    route = UnivoRoutes.ROUTE_PROFILE,
    labelRes = R.string.nav_profile,
    selectedIcon = Icons.Filled.Person,
    unselectedIcon = Icons.Outlined.Person,
    testTag = "nav_profile",
  ),
}

/** Primary futuristic top bar with brand mark + Search, Notifications, Messenger, and Settings. */
@Composable
fun UnivoTopBar(
  onSearchClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  onMessengerClick: () -> Unit,
  onSettingsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  Surface(
    modifier = modifier.fillMaxWidth(),
    color = extended.navBarBackground,
  ) {
    Column(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
      Row(
        modifier =
          Modifier.fillMaxWidth().height(64.dp).padding(start = 16.dp, end = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        UnivoBrandLockup()
        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onSearchClick,
            modifier = Modifier.testTag("top_search_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Search,
              contentDescription = stringResource(R.string.nav_search),
              modifier = Modifier.size(22.dp),
              tint = MaterialTheme.colorScheme.onBackground,
            )
          }
          IconButton(
            onClick = onNotificationsClick,
            modifier = Modifier.testTag("top_notifications_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Notifications,
              contentDescription = stringResource(R.string.nav_notifications),
              modifier = Modifier.size(22.dp),
              tint = MaterialTheme.colorScheme.onBackground,
            )
          }
          IconButton(
            onClick = onMessengerClick,
            modifier = Modifier.testTag("top_messenger_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.Chat,
              contentDescription = stringResource(R.string.nav_messenger),
              modifier = Modifier.size(21.dp),
              tint = MaterialTheme.colorScheme.onBackground,
            )
          }
          IconButton(
            onClick = onSettingsClick,
            modifier = Modifier.testTag("top_settings_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Settings,
              contentDescription = stringResource(R.string.nav_settings),
              modifier = Modifier.size(22.dp),
              tint = MaterialTheme.colorScheme.onBackground,
            )
          }
        }
      }
      Box(
        modifier = Modifier.fillMaxWidth().height(1.dp).background(extended.hairlineDivider)
      )
    }
  }
}

/** Secondary screen top bar with AutoMirrored back button and clean title. */
@Composable
fun UnivoDetailTopBar(
  title: String,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier,
  trailingContent: @Composable (() -> Unit)? = null,
) {
  val extended = UnivoTheme.extendedColors
  Surface(modifier = modifier.fillMaxWidth(), color = extended.navBarBackground) {
    Column(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
      Row(
        modifier = Modifier.fillMaxWidth().height(60.dp).padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onBackClick,
          modifier = Modifier.testTag("detail_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
            contentDescription = stringResource(R.string.nav_back),
            tint = MaterialTheme.colorScheme.onBackground,
          )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = title,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f),
        )
        if (trailingContent != null) {
          trailingContent()
        }
      }
      Box(
        modifier = Modifier.fillMaxWidth().height(1.dp).background(extended.hairlineDivider)
      )
    }
  }
}

/**
 * Custom glassmorphic bottom navigation bar for Compact phones:
 * 1. Home  2. Reels  3. Create (elevated gradient pill)  4. Universe  5. Profile
 * Respects WindowInsets.navigationBars explicitly.
 */
@Composable
fun UnivoBottomBar(
  currentRoute: String?,
  onNavigate: (MainDestination) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  Surface(
    modifier = modifier.fillMaxWidth(),
    color = extended.navBarBackground,
    tonalElevation = 4.dp,
  ) {
    Column(modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)) {
      Box(
        modifier = Modifier.fillMaxWidth().height(1.dp).background(extended.hairlineDivider)
      )
      Row(
        modifier =
          Modifier.fillMaxWidth().height(68.dp).padding(horizontal = 6.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        MainDestination.entries.forEach { destination ->
          val selected = currentRoute == destination.route
          if (destination == MainDestination.CREATE) {
            Box(
              modifier =
                Modifier
                  .weight(1f)
                  .height(52.dp)
                  .testTag(destination.testTag)
                  .clip(RoundedCornerShape(16.dp))
                  .clickable { onNavigate(destination) },
              contentAlignment = Alignment.Center,
            ) {
              Box(
                modifier =
                  Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(extended.brandGradient)
                    .border(
                      1.dp,
                      Color.White.copy(alpha = 0.25f),
                      RoundedCornerShape(14.dp),
                    ),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = destination.selectedIcon,
                  contentDescription = stringResource(destination.labelRes),
                  tint = Color.White,
                  modifier = Modifier.size(24.dp),
                )
              }
            }
          } else {
            Column(
              modifier =
                Modifier
                  .weight(1f)
                  .height(56.dp)
                  .testTag(destination.testTag)
                  .clip(RoundedCornerShape(14.dp))
                  .clickable { onNavigate(destination) },
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.Center,
            ) {
              Box(
                modifier =
                  Modifier
                    .clip(CircleShape)
                    .background(
                      if (selected) MaterialTheme.colorScheme.primaryContainer
                      else Color.Transparent
                    )
                    .padding(horizontal = 14.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector =
                    if (selected) destination.selectedIcon else destination.unselectedIcon,
                  contentDescription = stringResource(destination.labelRes),
                  tint =
                    if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(22.dp),
                )
              }
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = stringResource(destination.labelRes),
                style = MaterialTheme.typography.labelSmall,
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
  }
}

/** Adaptive Navigation Rail for Medium/Expanded tablets and unfolded foldables. */
@Composable
fun UnivoNavRail(
  currentRoute: String?,
  onNavigate: (MainDestination) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = UnivoTheme.extendedColors
  NavigationRail(
    modifier = modifier.windowInsetsPadding(WindowInsets.statusBars),
    containerColor = extended.navBarBackground,
  ) {
    Spacer(modifier = Modifier.height(12.dp))
    UnivoMarkIcon(size = 32.dp)
    Spacer(modifier = Modifier.height(16.dp))
    MainDestination.entries.forEach { destination ->
      val selected = currentRoute == destination.route
      NavigationRailItem(
        selected = selected,
        onClick = { onNavigate(destination) },
        modifier = Modifier.testTag("rail_${destination.testTag}"),
        icon = {
          if (destination == MainDestination.CREATE) {
            Box(
              modifier =
                Modifier
                  .size(40.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(extended.brandGradient),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = destination.selectedIcon,
                contentDescription = stringResource(destination.labelRes),
                tint = Color.White,
                modifier = Modifier.size(22.dp),
              )
            }
          } else {
            Icon(
              imageVector =
                if (selected) destination.selectedIcon else destination.unselectedIcon,
              contentDescription = stringResource(destination.labelRes),
            )
          }
        },
        label = {
          Text(
            text = stringResource(destination.labelRes),
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
          )
        },
        colors =
          NavigationRailItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.primary,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
          ),
      )
    }
  }
}
