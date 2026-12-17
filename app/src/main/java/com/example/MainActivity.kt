package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MarkEmailUnread
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.CustomizeWebsiteSheet
import com.example.ui.screens.GalleryRegistryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.RsvpScreen
import com.example.ui.screens.ScheduleScreen
import com.example.ui.screens.VenueTravelScreen
import com.example.ui.theme.EverAfterTheme
import com.example.ui.viewmodel.WeddingViewModel
import kotlinx.coroutines.launch

const val ROUTE_HOME = "home"
const val ROUTE_SCHEDULE = "schedule"
const val ROUTE_VENUE = "venue"
const val ROUTE_GALLERY = "gallery"
const val ROUTE_RSVP = "rsvp"

private data class WeddingNavItem(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val weddingNavItems = listOf(
    WeddingNavItem(
        route = ROUTE_HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder
    ),
    WeddingNavItem(
        route = ROUTE_SCHEDULE,
        labelRes = R.string.nav_schedule,
        selectedIcon = Icons.Filled.Event,
        unselectedIcon = Icons.Outlined.Event
    ),
    WeddingNavItem(
        route = ROUTE_VENUE,
        labelRes = R.string.nav_venue,
        selectedIcon = Icons.Filled.Place,
        unselectedIcon = Icons.Outlined.Place
    ),
    WeddingNavItem(
        route = ROUTE_GALLERY,
        labelRes = R.string.nav_gallery,
        selectedIcon = Icons.Filled.PhotoLibrary,
        unselectedIcon = Icons.Outlined.PhotoLibrary
    ),
    WeddingNavItem(
        route = ROUTE_RSVP,
        labelRes = R.string.nav_rsvp,
        selectedIcon = Icons.Filled.MarkEmailRead,
        unselectedIcon = Icons.Outlined.MarkEmailUnread
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EverAfterTheme {
                WeddingApp()
            }
        }
    }
}

@Composable
fun WeddingApp(viewModel: WeddingViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ROUTE_HOME

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showCustomizeSheet by rememberSaveable { mutableStateOf(false) }

    val showMessage: (String) -> Unit = { message ->
        coroutineScope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.safeDrawingPadding()
                )
            },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        tonalElevation = 3.dp
                    ) {
                        weddingNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            val label = stringResource(item.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_${item.route}")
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
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .fillMaxHeight()
                            .safeDrawingPadding()
                    ) {
                        Spacer(modifier = Modifier.weight(0.5f))
                        weddingNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            val label = stringResource(item.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag("rail_${item.route}")
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.width(1.dp))
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_HOME
                    ) {
                        composable(ROUTE_HOME) {
                            HomeScreen(
                                uiState = uiState,
                                onNavigateToRsvp = { navigateToTab(ROUTE_RSVP) },
                                onOpenCustomize = { showCustomizeSheet = true },
                                onAddWish = viewModel::addGuestWish,
                                onShowMessage = showMessage
                            )
                        }
                        composable(ROUTE_SCHEDULE) {
                            ScheduleScreen(
                                uiState = uiState,
                                onSelectFilter = viewModel::setScheduleFilter,
                                onToggleSaveEvent = viewModel::toggleSavedEvent,
                                onShowMessage = showMessage
                            )
                        }
                        composable(ROUTE_VENUE) {
                            VenueTravelScreen(
                                uiState = uiState,
                                onShowMessage = showMessage
                            )
                        }
                        composable(ROUTE_GALLERY) {
                            GalleryRegistryScreen(
                                uiState = uiState,
                                onSelectGalleryFilter = viewModel::setGalleryFilter,
                                onToggleGifted = viewModel::toggleGiftedItem,
                                onShowMessage = showMessage
                            )
                        }
                        composable(ROUTE_RSVP) {
                            RsvpScreen(
                                uiState = uiState,
                                onSubmitRsvp = viewModel::submitRsvp,
                                onEditRsvp = viewModel::editRsvp,
                                onShowMessage = showMessage
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCustomizeSheet) {
        CustomizeWebsiteSheet(
            config = uiState.config,
            onDismiss = { showCustomizeSheet = false },
            onSave = { coupleNames, dateDisplay, timeDisplay, venueName, venueCity, venueAddress, dressCode, welcomeNote, websiteUrl ->
                viewModel.updateWeddingDetails(
                    coupleNames = coupleNames,
                    weddingDateDisplay = dateDisplay,
                    ceremonyTimeDisplay = timeDisplay,
                    venueName = venueName,
                    venueCity = venueCity,
                    venueAddress = venueAddress,
                    dressCode = dressCode,
                    welcomeNote = welcomeNote,
                    websiteUrl = websiteUrl
                )
                showMessage("Wedding details updated")
            },
            onReset = {
                viewModel.resetWeddingDetails()
                showMessage("Restored default wedding details")
            }
        )
    }
}
