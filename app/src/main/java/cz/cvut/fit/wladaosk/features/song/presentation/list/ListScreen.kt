package cz.cvut.fit.wladaosk.features.song.presentation.list

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import cz.cvut.fit.wladaosk.R
import cz.cvut.fit.wladaosk.core.presentation.Screens
import cz.cvut.fit.wladaosk.features.song.domain.Song
import org.koin.androidx.compose.koinViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import cz.cvut.fit.wladaosk.features.song.presentation.SongListItem

@Composable
fun ListScreen(
    navController: NavController,
    viewModel: ListViewModel = koinViewModel(),
) {
    // Collect the current UI state from the ViewModel
    val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

    // Delegate to the inner UI Composable
    ListScreen(
        screenState = screenState,
        onSearchClick = {
            navController.navigate(Screens.Search) // Navigate to search screen
        },
        onSongClick = { song ->
            navController.navigate(Screens.SongDetail(song.id)) // Navigate to detail screen
        },
        onDeleteClick = { song ->
            viewModel.deleteSong(song) // Delete selected song
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    screenState: ListScreenState,
    onSearchClick: () -> Unit,
    onSongClick: (Song) -> Unit,
    onDeleteClick: (Song) -> Unit,
) {
    Scaffold(
        topBar = {
            // Top bar with title and search button
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.songs),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                actions = {
                    IconButton(onClick = onSearchClick) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_search),
                            contentDescription = stringResource(id = R.string.search),
                            tint = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.primaryContainer,
    ) { paddingValues ->
        // If no songs are saved locally
        if (screenState.songs.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(id = R.string.no_songs),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            }
        } else {
            // Display a scrollable list of songs
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(screenState.songs, key = { it.id }) { song ->
                    SongCard(
                        song = song,
                        onClick = { onSongClick(song) },
                        onDeleteClick = { onDeleteClick(song) }
                    )
                }
            }
        }
    }
}

@Composable
private fun SongCard(
    song: Song,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    // Visual card for displaying a single song entry
    Card(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left side: song info (clickable)
            SongListItem(
                song = song,
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onClick)
            )
            // Right side: delete button
            IconButton(onClick = onDeleteClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_delete),
                    contentDescription = "Delete song"
                )
            }
        }
    }
}
