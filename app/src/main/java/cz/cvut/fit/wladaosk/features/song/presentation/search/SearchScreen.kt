package cz.cvut.fit.wladaosk.features.song.presentation.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import cz.cvut.fit.wladaosk.R
import cz.cvut.fit.wladaosk.features.song.domain.Song
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = koinViewModel(),
) {
    // Observe current UI state from ViewModel
    val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

    // Render search screen content
    SearchScreenContent(
        screenState = screenState,
        onNavigateBackClick = { navController.popBackStack() },  // Go back
        onQueryChange = viewModel::searchSongs,                  // Update query
        onClearClick = viewModel::clearText,                     // Clear input
        onAddClick = viewModel::addSongToLocal,                 // Save song locally
        onSongClick = { }                                        // Optionally navigate to details
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreenContent(
    screenState: SearchScreenState,
    onNavigateBackClick: () -> Unit,
    onQueryChange: (String) -> Unit,
    onClearClick: () -> Unit,
    onAddClick: (Song) -> Unit,
    onSongClick: (Song) -> Unit,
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
                    SearchTopBarContent(
                        query = screenState.query,
                        onQueryChange = onQueryChange,
                        onClearClick = onClearClick,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.primaryContainer,
    ) {
        // Song search results list
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
        ) {
            items(screenState.songs) { song ->
                SongSearchListItemWithAddButton(
                    song = song,
                    onAddClick = { onAddClick(song) },
                    onSongClick = { onSongClick(song) }
                )
            }
        }
    }
}

@Composable
private fun SearchTopBarContent(
    query: String,
    onQueryChange: (String) -> Unit,
    onClearClick: () -> Unit,
) {
    TextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 2.dp),
        value = query,
        onValueChange = onQueryChange, // Triggered as user types
        placeholder = {
            Text(
                text = stringResource(R.string.search_songs),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondary,
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = MaterialTheme.colorScheme.onPrimary,
        ),
        textStyle = MaterialTheme.typography.bodyMedium,
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClearClick) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(id = R.string.clear),
                        tint = MaterialTheme.colorScheme.onSecondary,
                    )
                }
            }
        },
    )
}

@Composable
fun SongSearchListItemWithAddButton(
    song: Song,
    onAddClick: () -> Unit,
    onSongClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSongClick() } // Whole row is clickable
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = song.title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = song.artist,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondary
            )
        }
        Button(
            onClick = onAddClick,
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text(text = stringResource(R.string.add))
        }
    }
}
