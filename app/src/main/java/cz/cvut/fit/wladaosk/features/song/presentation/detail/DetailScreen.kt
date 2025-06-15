package cz.cvut.fit.wladaosk.features.song.presentation.detail

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import cz.cvut.fit.wladaosk.R
import cz.cvut.fit.wladaosk.features.song.domain.Song
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailScreen(
    navController: NavController,
    viewModel: DetailViewModel = koinViewModel(),
) {
    // Observes state from the ViewModel using lifecycle-aware Compose API
    val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

    // Calls the internal composable with actual UI layout
    DetailScreen(
        screenState = screenState,
        onFavoriteClick = viewModel::onFavoriteClick,
        onNavigateBackClick = { navController.popBackStack() },
    )
}

@Composable
private fun DetailScreen(
    screenState: DetailScreenState,
    onFavoriteClick: () -> Unit,
    onNavigateBackClick: () -> Unit,
) {
    // Only show content if a song is loaded
    screenState.song?.let { song ->
        Scaffold(
            topBar = {
                DetailTopBar(
                    song = song,
                    favorite = screenState.favorite,
                    onNavigateBackClick = onNavigateBackClick,
                    onFavoriteClick = onFavoriteClick,
                )
            },
            containerColor = MaterialTheme.colorScheme.primaryContainer,
        ) {
            Box(modifier = Modifier.padding(it)) {
                SongDetail(song)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailTopBar(
    song: Song?,
    favorite: Boolean,
    onNavigateBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
) {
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
                text = song?.title.orEmpty(),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        },
        actions = {
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    painter = if (favorite) {
                        painterResource(id = R.drawable.ic_favorites_filled)
                    } else {
                        painterResource(id = R.drawable.ic_favorites)
                    },
                    tint = if (song?.favorite == true) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onPrimary
                    },
                    contentDescription = stringResource(id = R.string.favorite),
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    )
}

@Composable
private fun SongDetail(song: Song) {
    // Scrollable area displaying song details
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            elevation = CardDefaults.cardElevation(2.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            SongCardHeader(song)
            Spacer(modifier = Modifier.height(16.dp))
            SongCardDetails(song)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SongCardHeader(song: Song) {
    // Header with image and title
    Row(
        modifier = Modifier.border(
            width = 1.dp,
            color = MaterialTheme.colorScheme.tertiaryContainer,
            shape = RoundedCornerShape(16.dp)
        )
    ) {
        AsyncImage(
            model = song.album,
            modifier = Modifier
                .size(140.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentDescription = "Image",
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
        ) {
            Text(
                text = stringResource(R.string.title),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondary
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = song.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimary,
            )
        }
    }
}

@Composable
private fun SongCardDetails(song: Song) {
    // Section displaying song details like artist name
    Column(
        modifier = Modifier
            .fillMaxWidth(fraction = 2 / 3f)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Information(title = stringResource(R.string.artist), value = song.artist)
    }
}

@Composable
private fun Information(title: String, value: String) {
    // Reusable composable to display a label + value pair
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSecondary,
        )
        Text(
            text = value.takeUnless { it.isBlank() } ?: "-", // If value is empty, show "-"
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimary,
        )
    }
}
