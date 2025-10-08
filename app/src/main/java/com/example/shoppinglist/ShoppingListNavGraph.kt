package com.example.shoppinglist

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController
import com.example.shoppinglist.screen.ProfileScreen
import com.example.shoppinglist.screen.SettingsScreen
import kotlinx.coroutines.launch

// --- Data Classes for Navigation ---
data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem(NavRoutes.SHOPPING_LIST, Icons.Filled.Home, "Shopping"),
    BottomNavItem(NavRoutes.PROFILE, Icons.Filled.Person, "Profile")
)

// --- Composable: Main Navigation Setup ---

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun ShoppingListNavGraph() {
    val navController = rememberAnimatedNavController()
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: NavRoutes.SHOPPING_LIST

    // --- Drawer Implementation (Settings) ---
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Shopping List App", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                Divider()
                // Settings Menu Item
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                    label = { Text("Settings") },
                    selected = currentRoute == NavRoutes.SETTINGS,
                    onClick = {
                        scope.launch { drawerState.close() } // 1. Tutup Drawer dulu

                        // 2. Navigasi ke Settings
                        navController.navigate(NavRoutes.SETTINGS) {
                            // popUpTo: Menghapus semua yang ada di atas Home (tetapi Home tetap ada)
                            popUpTo(NavRoutes.SHOPPING_LIST) {
                                saveState = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    ) {
        // --- Scaffold (Top Bar, Bottom Bar, Content) ---
        Scaffold(
            bottomBar = {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        val isSelected = currentRoute == item.route
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = isSelected,
                            onClick = {
                                // PERBAIKAN LOGIC NAVIGASI BOTTOM BAR (The Fix)
                                navController.navigate(item.route) {
                                    // Pop up ke Home (Shopping List).
                                    // INCLUSIVE = FALSE (DEFAULT) agar Home tetap ada di stack
                                    popUpTo(NavRoutes.SHOPPING_LIST) {
                                        saveState = true
                                    }
                                    // Cegah pembuatan instance screen baru
                                    launchSingleTop = true
                                    // Kembalikan status layar yang tersimpan
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            },
            topBar = {
                TopAppBar(
                    title = { Text("Shopping List App") },
                    navigationIcon = {
                        // Icon untuk membuka drawer
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Filled.Settings, contentDescription = "Open Settings Drawer")
                        }
                    }
                )
            }
        ) { innerPadding ->
            // --- NavHost Implementation (Screen Transitions) ---
            AnimatedNavHost(
                navController = navController,
                startDestination = NavRoutes.SHOPPING_LIST,
                modifier = Modifier.padding(innerPadding)
            ) {
                // Shopping List Screen (Home)
                composable(NavRoutes.SHOPPING_LIST,
                    enterTransition = { fadeIn(animationSpec = tween(500)) },
                    exitTransition = { fadeOut(animationSpec = tween(500)) }
                ) {
                    ShoppingListScreen()
                }

                // Profile Screen (Bottom Bar)
                composable(NavRoutes.PROFILE,
                    enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, animationSpec = tween(500)) },
                    exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, animationSpec = tween(500)) }
                ) {
                    ProfileScreen()
                }

                // Settings Screen (Drawer)
                composable(NavRoutes.SETTINGS,
                    enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Up, animationSpec = tween(500)) },
                    exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Down, animationSpec = tween(500)) }
                ) {
                    SettingsScreen()
                }
            }
        }
    }
}