package com.example.ui

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.firebase.UnivoUserRepository
import com.example.data.firebase.attemptAutoSignIn
import com.example.data.firebase.signOutUser
import com.example.ui.components.CosmicBackground
import com.example.ui.components.MainDestination
import com.example.ui.components.UnivoBottomBar
import com.example.ui.components.UnivoNavRail
import com.example.ui.components.UnivoRoutes
import com.example.ui.components.UnivoTopBar
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CreateScreen
import com.example.ui.screens.DesignSystemScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MessengerScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReelsScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.ServiceDetailScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.UniverseScreen
import com.example.ui.viewmodel.UnivoAccountViewModel
import com.example.ui.viewmodel.UnivoMainViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

@Composable
fun UnivoApp(viewModel: UnivoMainViewModel) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val credentialManager = remember(context) { CredentialManager.create(context) }

  var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
  DisposableEffect(Unit) {
    val listener = FirebaseAuth.AuthStateListener { auth -> currentUser = auth.currentUser }
    Firebase.auth.addAuthStateListener(listener)
    onDispose { Firebase.auth.removeAuthStateListener(listener) }
  }

  LaunchedEffect(Unit) {
    attemptAutoSignIn(
      context = context,
      credentialManager = credentialManager,
      scope = scope,
      onAuthSuccess = { user -> currentUser = user },
      onUnauthenticated = {},
    )
  }

  val navController = rememberNavController()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route

  val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
  val universeFilter by viewModel.universeFilter.collectAsStateWithLifecycle()
  val filteredServices by viewModel.filteredUniverseServices.collectAsStateWithLifecycle()
  val searchQuery by viewModel.globalSearchQuery.collectAsStateWithLifecycle()
  val searchResults by viewModel.globalSearchResults.collectAsStateWithLifecycle()

  val mainRoutes = MainDestination.entries.map { it.route }.toSet()
  val showMainChrome = currentRoute in mainRoutes

  val navigateToMainTab: (MainDestination) -> Unit = { dest ->
    navController.navigate(dest.route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  val openAuth: () -> Unit = {
    navController.navigate(UnivoRoutes.ROUTE_AUTH) { launchSingleTop = true }
  }

  CosmicBackground {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val useNavRail = maxWidth >= 600.dp

      Row(modifier = Modifier.fillMaxSize()) {
        if (showMainChrome && useNavRail) {
          UnivoNavRail(
            currentRoute = currentRoute,
            onNavigate = navigateToMainTab,
            modifier = Modifier.fillMaxHeight(),
          )
        }

        Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
          if (showMainChrome) {
            UnivoTopBar(
              onSearchClick = {
                navController.navigate(UnivoRoutes.ROUTE_SEARCH) { launchSingleTop = true }
              },
              onNotificationsClick = {
                navController.navigate(UnivoRoutes.ROUTE_NOTIFICATIONS) { launchSingleTop = true }
              },
              onMessengerClick = {
                navController.navigate(UnivoRoutes.ROUTE_MESSENGER) { launchSingleTop = true }
              },
              onSettingsClick = {
                navController.navigate(UnivoRoutes.ROUTE_SETTINGS) { launchSingleTop = true }
              },
            )
          }

          NavHost(
            navController = navController,
            startDestination = UnivoRoutes.ROUTE_HOME,
            modifier = Modifier.weight(1f),
            enterTransition = { fadeIn(animationSpec = tween(220)) },
            exitTransition = { fadeOut(animationSpec = tween(180)) },
          ) {
            composable(UnivoRoutes.ROUTE_HOME) {
              HomeScreen(
                themeMode = themeMode,
                onSelectThemeMode = viewModel::setThemeMode,
                onOpenAuth = openAuth,
                onOpenUniverse = { navigateToMainTab(MainDestination.UNIVERSE) },
                onOpenService = { id -> navController.navigate(UnivoRoutes.serviceDetail(id)) },
                onOpenDesignSystem = {
                  navController.navigate(UnivoRoutes.ROUTE_DESIGN_SYSTEM) { launchSingleTop = true }
                },
              )
            }

            composable(UnivoRoutes.ROUTE_REELS) {
              ReelsScreen(
                onViewRequirements = {
                  navController.navigate(UnivoRoutes.serviceDetail("reels"))
                }
              )
            }

            composable(UnivoRoutes.ROUTE_CREATE) {
              CreateScreen(
                onSelectService = { id -> navController.navigate(UnivoRoutes.serviceDetail(id)) },
                onOpenAuth = openAuth,
              )
            }

            composable(UnivoRoutes.ROUTE_UNIVERSE) {
              UniverseScreen(
                filterState = universeFilter,
                services = filteredServices,
                onQueryChange = viewModel::updateUniverseQuery,
                onSelectCategory = viewModel::selectUniverseCategory,
                onServiceClick = { id -> navController.navigate(UnivoRoutes.serviceDetail(id)) },
              )
            }

            composable(UnivoRoutes.ROUTE_PROFILE) {
              val user = currentUser
              if (user == null) {
                ProfileScreen(
                  isSignedIn = false,
                  fallbackDisplayName = null,
                  fallbackEmail = null,
                  accountState = null,
                  isSavingProfile = false,
                  mutationStatus = null,
                  onDismissStatus = {},
                  onSaveProfile = { _, _, _, _, _, _ -> },
                  onSignOut = {},
                  onOpenSignIn = openAuth,
                  onOpenSettings = {
                    navController.navigate(UnivoRoutes.ROUTE_SETTINGS) { launchSingleTop = true }
                  },
                  onOpenSecurity = {
                    navController.navigate(UnivoRoutes.serviceDetail("security"))
                  },
                  onOpenDesignSystem = {
                    navController.navigate(UnivoRoutes.ROUTE_DESIGN_SYSTEM) { launchSingleTop = true }
                  },
                )
              } else {
                val uid = user.uid
                key(uid) {
                  val accountViewModel: UnivoAccountViewModel =
                    viewModel(
                      key = uid,
                      factory =
                        viewModelFactory {
                          initializer {
                            UnivoAccountViewModel(UnivoUserRepository(context.applicationContext))
                          }
                        },
                    )
                  LaunchedEffect(uid) {
                    accountViewModel.ensureUserRecords(user, themeMode.name)
                  }
                  val accountState by accountViewModel.accountState.collectAsStateWithLifecycle()
                  val isSaving by accountViewModel.isSaving.collectAsStateWithLifecycle()
                  val mutationStatus by accountViewModel.mutationStatus.collectAsStateWithLifecycle()

                  ProfileScreen(
                    isSignedIn = true,
                    fallbackDisplayName = user.displayName,
                    fallbackEmail = user.email,
                    accountState = accountState,
                    isSavingProfile = isSaving,
                    mutationStatus = mutationStatus,
                    onDismissStatus = accountViewModel::clearMutationStatus,
                    onSaveProfile = { username, displayName, bio, location, visibility, done ->
                      accountViewModel.updateProfile(
                        username = username,
                        displayName = displayName,
                        bio = bio,
                        location = location,
                        visibility = visibility,
                        onSuccess = done,
                      )
                    },
                    onSignOut = {
                      signOutUser(credentialManager, scope) { currentUser = null }
                    },
                    onOpenSignIn = openAuth,
                    onOpenSettings = {
                      navController.navigate(UnivoRoutes.ROUTE_SETTINGS) { launchSingleTop = true }
                    },
                    onOpenSecurity = {
                      navController.navigate(UnivoRoutes.serviceDetail("security"))
                    },
                    onOpenDesignSystem = {
                      navController.navigate(UnivoRoutes.ROUTE_DESIGN_SYSTEM) { launchSingleTop = true }
                    },
                  )
                }
              }
            }

            composable(UnivoRoutes.ROUTE_AUTH) {
              AuthScreen(
                onBackClick = { navController.popBackStack() },
                onAuthSuccess = { user ->
                  currentUser = user
                  navController.popBackStack()
                  navigateToMainTab(MainDestination.PROFILE)
                },
              )
            }

            composable(UnivoRoutes.ROUTE_SEARCH) {
              SearchScreen(
                query = searchQuery,
                results = searchResults,
                onQueryChange = viewModel::updateGlobalSearchQuery,
                onServiceClick = { id -> navController.navigate(UnivoRoutes.serviceDetail(id)) },
                onBackClick = { navController.popBackStack() },
              )
            }

            composable(UnivoRoutes.ROUTE_NOTIFICATIONS) {
              NotificationsScreen(
                onBackClick = { navController.popBackStack() },
                onOpenSettings = {
                  navController.navigate(UnivoRoutes.ROUTE_SETTINGS) { launchSingleTop = true }
                },
              )
            }

            composable(UnivoRoutes.ROUTE_MESSENGER) {
              MessengerScreen(
                onBackClick = { navController.popBackStack() },
                onViewRequirements = {
                  navController.navigate(UnivoRoutes.serviceDetail("messenger"))
                },
              )
            }

            composable(UnivoRoutes.ROUTE_SETTINGS) {
              SettingsScreen(
                themeMode = themeMode,
                onSelectThemeMode = viewModel::setThemeMode,
                onOpenDesignSystem = {
                  navController.navigate(UnivoRoutes.ROUTE_DESIGN_SYSTEM) { launchSingleTop = true }
                },
                onBackClick = { navController.popBackStack() },
              )
            }

            composable(UnivoRoutes.ROUTE_DESIGN_SYSTEM) {
              DesignSystemScreen(
                themeMode = themeMode,
                onSelectThemeMode = viewModel::setThemeMode,
                onBackClick = { navController.popBackStack() },
              )
            }

            composable(
              route = UnivoRoutes.ROUTE_SERVICE_DETAIL,
              arguments = listOf(navArgument("serviceId") { type = NavType.StringType }),
            ) { entry ->
              val serviceId = entry.arguments?.getString("serviceId").orEmpty()
              ServiceDetailScreen(
                serviceId = serviceId,
                onBackClick = { navController.popBackStack() },
                onOpenAuth = openAuth,
              )
            }
          }

          if (showMainChrome && !useNavRail) {
            UnivoBottomBar(currentRoute = currentRoute, onNavigate = navigateToMainTab)
          }
        }
      }
    }
  }
}
