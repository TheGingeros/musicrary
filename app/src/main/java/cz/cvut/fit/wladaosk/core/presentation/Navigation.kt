package cz.cvut.fit.wladaosk.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cz.cvut.fit.wladaosk.features.song.presentation.detail.DetailScreen
import cz.cvut.fit.wladaosk.features.song.presentation.favorite.FavoritesScreen
import cz.cvut.fit.wladaosk.features.song.presentation.list.ListScreen
import cz.cvut.fit.wladaosk.features.song.presentation.search.SearchScreen

// Composable function that defines the navigation graph for the app
@Composable
fun Navigation(
    navController: NavHostController, // The navigation controller that manages the back stack
    modifier: Modifier = Modifier,    // Optional modifier for the NavHost
) {
    // Sets up the navigation host and defines routes (screens) the user can navigate to
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Screens.TopLevel.Songs // Initial screen shown at app launch
    ) {

        // Composable for the main song list screen
        composable<Screens.TopLevel.Songs> {
            ListScreen(navController)
        }

        // Composable for the detail screen of a specific song
        composable<Screens.SongDetail> { entry ->
            DetailScreen(navController)
        }

        // Composable for the search screen
        composable<Screens.Search> {
            SearchScreen(navController)
        }

        // Composable for the favorites screen
        composable<Screens.TopLevel.Favorites> {
            FavoritesScreen(navController)
        }
    }
}
