package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.ItemType
import com.example.ui.components.EliteLoadingView
import com.example.ui.screens.AppInfoScreen
import com.example.ui.screens.CharacterDetailScreen
import com.example.ui.screens.CollectionScreen
import com.example.ui.screens.EmoteDetailScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.GuideDetailScreen
import com.example.ui.screens.GuidesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PetDetailScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.VehicleDetailScreen
import com.example.ui.screens.WeaponDetailScreen
import com.example.ui.theme.EliteSkinToolTheme
import com.example.ui.theme.LocalEliteColors
import com.example.ui.viewmodel.CollectionTab
import com.example.ui.viewmodel.EliteUiState
import com.example.ui.viewmodel.EliteViewModel

object Routes {
  const val HOME = "home"
  const val GUIDES = "guides"
  const val COLLECTION = "collection"
  const val FAVORITES = "favorites"
  const val SETTINGS = "settings"
  const val SEARCH = "search"
  const val APP_INFO = "app_info"
  const val PRIVACY_POLICY = "privacy_policy"
  const val GUIDE_DETAIL = "guide_detail/{id}"
  const val CHARACTER_DETAIL = "character_detail/{id}"
  const val VEHICLE_DETAIL = "vehicle_detail/{id}"
  const val WEAPON_DETAIL = "weapon_detail/{id}"
  const val PET_DETAIL = "pet_detail/{id}"
  const val EMOTE_DETAIL = "emote_detail/{id}"

  fun guideDetail(id: String) = "guide_detail/$id"
  fun characterDetail(id: String) = "character_detail/$id"
  fun vehicleDetail(id: String) = "vehicle_detail/$id"
  fun weaponDetail(id: String) = "weapon_detail/$id"
  fun petDetail(id: String) = "pet_detail/$id"
  fun emoteDetail(id: String) = "emote_detail/$id"
}

private data class BottomNavItem(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector
)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
    )
    setContent {
      val viewModel: EliteViewModel = viewModel()
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()

      val darkMode = (uiState as? EliteUiState.Success)?.settings?.darkModeEnabled ?: true

      LaunchedEffect(darkMode) {
        if (darkMode) {
          enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
          )
        } else {
          enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
              android.graphics.Color.TRANSPARENT,
              android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
              android.graphics.Color.TRANSPARENT,
              android.graphics.Color.TRANSPARENT
            )
          )
        }
      }

      EliteSkinToolTheme(darkTheme = darkMode) {
        when (val state = uiState) {
          is EliteUiState.Loading -> EliteLoadingView()
          is EliteUiState.Success -> EliteSkinToolApp(viewModel = viewModel, state = state)
        }
      }
    }
  }
}

@Composable
private fun EliteSkinToolApp(
  viewModel: EliteViewModel,
  state: EliteUiState.Success
) {
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  val currentRoute = currentDestination?.route
  val selectedCollectionTab by viewModel.selectedCollectionTab.collectAsStateWithLifecycle()
  val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

  val navItems = listOf(
    BottomNavItem(Routes.HOME, R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home),
    BottomNavItem(Routes.GUIDES, R.string.nav_guides, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    BottomNavItem(Routes.COLLECTION, R.string.nav_collection, Icons.Rounded.GridView, Icons.Outlined.GridView),
    BottomNavItem(Routes.FAVORITES, R.string.nav_favorites, Icons.Rounded.Favorite, Icons.Outlined.FavoriteBorder),
    BottomNavItem(Routes.SETTINGS, R.string.nav_settings, Icons.Rounded.Settings, Icons.Outlined.Settings)
  )

  val topLevelRoutes = setOf(
    Routes.HOME,
    Routes.GUIDES,
    Routes.COLLECTION,
    Routes.FAVORITES,
    Routes.SETTINGS
  )
  val showTopLevelNav = currentRoute in topLevelRoutes

  fun navigateTopLevel(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) {
        saveState = true
      }
      launchSingleTop = true
      restoreState = true
    }
  }

  fun openItemDetail(type: ItemType, id: String) {
    when (type) {
      ItemType.GUIDE -> navController.navigate(Routes.guideDetail(id))
      ItemType.CHARACTER -> navController.navigate(Routes.characterDetail(id))
      ItemType.VEHICLE -> navController.navigate(Routes.vehicleDetail(id))
      ItemType.WEAPON -> navController.navigate(Routes.weaponDetail(id))
      ItemType.PET -> navController.navigate(Routes.petDetail(id))
      ItemType.EMOTE -> navController.navigate(Routes.emoteDetail(id))
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets.safeDrawing,
      containerColor = MaterialTheme.colorScheme.background,
      bottomBar = {
        if (showTopLevelNav && !useNavigationRail) {
          NavigationBar(
            containerColor = LocalEliteColors.current.navBarBackground,
            tonalElevation = 8.dp
          ) {
            navItems.forEach { item ->
              val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopLevel(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = stringResource(item.labelRes)
                  )
                },
                label = {
                  Text(
                    text = stringResource(item.labelRes),
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                },
                colors = NavigationBarItemDefaults.colors(
                  selectedIconColor = MaterialTheme.colorScheme.primary,
                  selectedTextColor = MaterialTheme.colorScheme.primary,
                  indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                  unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.testTag("bottom_nav_${item.route}")
              )
            }
          }
        }
      }
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding)
      ) {
        if (showTopLevelNav && useNavigationRail) {
          NavigationRail(
            containerColor = LocalEliteColors.current.navBarBackground
          ) {
            navItems.forEach { item ->
              val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopLevel(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = stringResource(item.labelRes)
                  )
                },
                label = {
                  Text(
                    text = stringResource(item.labelRes),
                    style = MaterialTheme.typography.labelSmall
                  )
                },
                colors = NavigationRailItemDefaults.colors(
                  selectedIconColor = MaterialTheme.colorScheme.primary,
                  selectedTextColor = MaterialTheme.colorScheme.primary,
                  indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                  unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.testTag("rail_nav_${item.route}")
              )
            }
          }
        }

        Box(modifier = Modifier.weight(1f)) {
          NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            enterTransition = {
              fadeIn(tween(240)) + slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Start,
                tween(240)
              )
            },
            exitTransition = {
              fadeOut(tween(180))
            },
            popEnterTransition = {
              fadeIn(tween(220))
            },
            popExitTransition = {
              fadeOut(tween(200)) + slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.End,
                tween(200)
              )
            }
          ) {
            composable(Routes.HOME) {
              HomeScreen(
                favoritesCount = state.favorites.size,
                onOpenSearch = { navController.navigate(Routes.SEARCH) },
                onOpenGuides = { navigateTopLevel(Routes.GUIDES) },
                onOpenCollectionTab = { tab ->
                  viewModel.selectCollectionTab(tab)
                  navigateTopLevel(Routes.COLLECTION)
                }
              )
            }

            composable(Routes.GUIDES) {
              GuidesScreen(
                guides = state.guides,
                favoriteKeys = state.favoriteKeys,
                onGuideClick = { navController.navigate(Routes.guideDetail(it.id)) },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.GUIDE, it.id) },
                onOpenCharacterGuides = {
                  viewModel.selectCollectionTab(CollectionTab.CHARACTERS)
                  navigateTopLevel(Routes.COLLECTION)
                },
                onOpenSearch = { navController.navigate(Routes.SEARCH) }
              )
            }

            composable(Routes.COLLECTION) {
              CollectionScreen(
                selectedTab = selectedCollectionTab,
                characters = state.characters,
                vehicles = state.vehicles,
                weapons = state.weapons,
                pets = state.pets,
                emotes = state.emotes,
                favoriteKeys = state.favoriteKeys,
                compactGrid = state.settings.compactGrid,
                animateStats = state.settings.animationsEnabled,
                onSelectTab = viewModel::selectCollectionTab,
                onOpenSearch = { navController.navigate(Routes.SEARCH) },
                onCharacterClick = { navController.navigate(Routes.characterDetail(it.id)) },
                onVehicleClick = { navController.navigate(Routes.vehicleDetail(it.id)) },
                onWeaponClick = { navController.navigate(Routes.weaponDetail(it.id)) },
                onPetClick = { navController.navigate(Routes.petDetail(it.id)) },
                onEmoteClick = { navController.navigate(Routes.emoteDetail(it.id)) },
                onToggleFavorite = viewModel::toggleFavorite
              )
            }

            composable(Routes.FAVORITES) {
              FavoritesScreen(
                favorites = state.favorites,
                guides = state.guides,
                characters = state.characters,
                vehicles = state.vehicles,
                weapons = state.weapons,
                pets = state.pets,
                emotes = state.emotes,
                onOpenItem = ::openItemDetail,
                onToggleFavorite = viewModel::toggleFavorite
              )
            }

            composable(Routes.SETTINGS) {
              SettingsScreen(
                settings = state.settings,
                favoritesCount = state.favorites.size,
                onToggleDarkMode = viewModel::setDarkMode,
                onToggleAnimations = viewModel::setAnimationsEnabled,
                onClearFavorites = viewModel::clearAllFavorites,
                onOpenAppInfo = { navController.navigate(Routes.APP_INFO) },
                onOpenPrivacyPolicy = { navController.navigate(Routes.PRIVACY_POLICY) }
              )
            }

            composable(Routes.SEARCH) {
              SearchScreen(
                query = searchQuery,
                guides = state.guides,
                characters = state.characters,
                vehicles = state.vehicles,
                weapons = state.weapons,
                pets = state.pets,
                emotes = state.emotes,
                favoriteKeys = state.favoriteKeys,
                onQueryChange = viewModel::updateSearchQuery,
                onBack = { navController.popBackStack() },
                onOpenItem = ::openItemDetail,
                onToggleFavorite = viewModel::toggleFavorite
              )
            }

            composable(Routes.APP_INFO) {
              AppInfoScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.PRIVACY_POLICY) {
              PrivacyPolicyScreen(onBack = { navController.popBackStack() })
            }

            composable(
              route = Routes.GUIDE_DETAIL,
              arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
              val id = entry.arguments?.getString("id") ?: return@composable
              val guide = state.guides.find { it.id == id } ?: return@composable
              val isFav = state.favoriteKeys.contains("${ItemType.GUIDE.name}:$id")
              GuideDetailScreen(
                guide = guide,
                isFavorite = isFav,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.GUIDE, id) }
              )
            }

            composable(
              route = Routes.CHARACTER_DETAIL,
              arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
              val id = entry.arguments?.getString("id") ?: return@composable
              val character = state.characters.find { it.id == id } ?: return@composable
              val isFav = state.favoriteKeys.contains("${ItemType.CHARACTER.name}:$id")
              CharacterDetailScreen(
                character = character,
                isFavorite = isFav,
                animateStats = state.settings.animationsEnabled,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.CHARACTER, id) }
              )
            }

            composable(
              route = Routes.VEHICLE_DETAIL,
              arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
              val id = entry.arguments?.getString("id") ?: return@composable
              val vehicle = state.vehicles.find { it.id == id } ?: return@composable
              val isFav = state.favoriteKeys.contains("${ItemType.VEHICLE.name}:$id")
              VehicleDetailScreen(
                vehicle = vehicle,
                isFavorite = isFav,
                animateStats = state.settings.animationsEnabled,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.VEHICLE, id) }
              )
            }

            composable(
              route = Routes.WEAPON_DETAIL,
              arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
              val id = entry.arguments?.getString("id") ?: return@composable
              val weapon = state.weapons.find { it.id == id } ?: return@composable
              val isFav = state.favoriteKeys.contains("${ItemType.WEAPON.name}:$id")
              WeaponDetailScreen(
                weapon = weapon,
                isFavorite = isFav,
                animateStats = state.settings.animationsEnabled,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.WEAPON, id) }
              )
            }

            composable(
              route = Routes.PET_DETAIL,
              arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
              val id = entry.arguments?.getString("id") ?: return@composable
              val pet = state.pets.find { it.id == id } ?: return@composable
              val isFav = state.favoriteKeys.contains("${ItemType.PET.name}:$id")
              PetDetailScreen(
                pet = pet,
                isFavorite = isFav,
                animateStats = state.settings.animationsEnabled,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.PET, id) }
              )
            }

            composable(
              route = Routes.EMOTE_DETAIL,
              arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
              val id = entry.arguments?.getString("id") ?: return@composable
              val emote = state.emotes.find { it.id == id } ?: return@composable
              val isFav = state.favoriteKeys.contains("${ItemType.EMOTE.name}:$id")
              EmoteDetailScreen(
                emote = emote,
                isFavorite = isFav,
                animateStats = state.settings.animationsEnabled,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(ItemType.EMOTE, id) }
              )
            }
          }
        }
      }
    }
  }
}
