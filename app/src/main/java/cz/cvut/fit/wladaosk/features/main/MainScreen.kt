package cz.cvut.fit.wladaosk.features.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cz.cvut.fit.wladaosk.core.presentation.Navigation
import cz.cvut.fit.wladaosk.core.presentation.Screens

// Main Composable screen that sets up the navigation and bottom bar
@Composable
fun MainScreen() {
    Column {
        val navController = rememberNavController() // Create a navigation controller

        // Set up the app's main navigation UI
        Navigation(navController = navController, modifier = Modifier.weight(1f))

        // Get current navigation destination to determine bottom bar visibility
        val currentEntry by navController.currentBackStackEntryAsState()
        val currentDestination = currentEntry?.destination
        val shouldShowBottomNavigation = currentDestination?.let(::hasBottomNavigation) ?: false

        // Show the bottom bar only if on a top-level route (like Songs/Favorites)
        if (shouldShowBottomNavigation) {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Screens.TopLevel.all.forEach { screen ->
                    // Draw each navigation item in the bottom bar
                    NavigationBarItem(
                        painter = painterResource(id = screen.icon),
                        name = stringResource(screen.title),
                        selected = currentDestination?.hierarchy?.any { it.hasRoute(screen::class) } == true,
                        onClick = {
                            navController.navigate(screen) {
                                popUpTo(navController.graph.findStartDestination().id) // Clear backstack
                                launchSingleTop = true // Avoid creating duplicate destinations
                            }
                        }
                    )
                }
            }
        }
    }
}

// Determines whether the bottom navigation should be shown for a given route
private fun hasBottomNavigation(route: NavDestination): Boolean {
    return route.hasRoute(Screens.TopLevel.Songs::class) // You can extend this logic to other top-level routes
}

// Custom composable for a navigation bar item
@Composable
private fun RowScope.NavigationBarItem(
    painter: Painter,     // Icon
    name: String,         // Label
    selected: Boolean,    // Whether it's currently selected
    onClick: () -> Unit   // Click handler
) {
    val contentColor = if (selected) {
        MaterialTheme.colorScheme.outlineVariant
    } else {
        MaterialTheme.colorScheme.onTertiary
    }

    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        colors = NavigationBarItemDefaults.colors(
            indicatorColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        icon = {
            Icon(painter = painter, contentDescription = null, tint = contentColor)
        },
        label = {
            Text(
                text = name,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor
            )
        }
    )
}
