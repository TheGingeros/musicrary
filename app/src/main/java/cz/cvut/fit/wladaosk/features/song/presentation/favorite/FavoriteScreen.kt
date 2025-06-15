package cz.cvut.fit.wladaosk.features.song.presentation.favorite

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import cz.cvut.fit.wladaosk.R
import cz.cvut.fit.wladaosk.core.presentation.Screens
import cz.cvut.fit.wladaosk.features.song.domain.Song
import cz.cvut.fit.wladaosk.features.song.presentation.SongsList
import org.koin.androidx.compose.koinViewModel

@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModel: FavoritesViewModel = koinViewModel(),
) {
    // Collect UI state from ViewModel using lifecycle-aware collection
    val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

    // Delegate to the internal UI function
    FavoritesScreen(
        screenState = screenState,
        onSongClick = { song ->
            // Navigate to the detail screen of the clicked song
            navController.navigate(Screens.SongDetail(song.id))
        },
        onNavigateBackClick = { navController.popBackStack() } // Go back in navigation
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FavoritesScreen(
    screenState: FavoritesScreenState,
    onSongClick: (Song) -> Unit,
    onNavigateBackClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onNavigateBackClick) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = stringResource(id = R.string.back),
                            tint = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                },
                title = {
                    Text(
                        text = stringResource(id = R.string.favorites),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.primaryContainer,
    ) { paddingValues ->
        // Content area below the TopAppBar
        Box(
            Modifier
                .padding(paddingValues)
                .fillMaxSize(),
        ) {
            val songs = screenState.songs

            if (songs.isEmpty()) {
                // Show message when there are no favorite songs
                Text(
                    text = stringResource(R.string.no_favorites),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(16.dp),
                )
            } else {
                // Display the list of favorite songs
                SongsList(
                    songs = screenState.songs,
                    modifier = Modifier.fillMaxSize(),
                    onSongClick = onSongClick,
                )
            }
        }
    }
}

