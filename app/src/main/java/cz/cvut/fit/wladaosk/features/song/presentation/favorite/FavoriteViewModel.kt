package cz.cvut.fit.wladaosk.features.song.presentation.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fit.wladaosk.features.song.data.SongRepository
import cz.cvut.fit.wladaosk.features.song.domain.Song
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

// ViewModel for the Favorites screen. Manages and provides a list of favorite songs.
class FavoritesViewModel(songRepository: SongRepository) : ViewModel() {

    // Backing state for UI: holds the current screen state
    private val _screenStateStream = MutableStateFlow(FavoritesScreenState())

    // Public read-only access to the UI state
    val screenStateStream = _screenStateStream.asStateFlow()

    init {
        // Collect the flow of favorite songs from the repository
        songRepository.getFavoritesStream()
            .onEach { songs ->
                // Update the UI state when the list of favorites changes
                _screenStateStream.update {
                    it.copy(songs = songs)
                }
            }
            .launchIn(viewModelScope) // Automatically cancels collection when ViewModel is cleared
    }
}

// Data class that holds the UI state for the Favorites screen
data class FavoritesScreenState(
    val songs: List<Song> = emptyList() // The list of favorite songs to display
)
