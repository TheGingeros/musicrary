package cz.cvut.fit.wladaosk.features.song.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent
import cz.cvut.fit.wladaosk.core.presentation.Screens
import cz.cvut.fit.wladaosk.features.song.data.SongRepository
import cz.cvut.fit.wladaosk.features.song.domain.Song
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// ViewModel responsible for managing the state and logic of the Song Detail screen
class DetailViewModel(
    private val firebaseAnalytics: FirebaseAnalytics,
    private val savedStateHandle: SavedStateHandle,     // Holds the screen arguments (e.g. song ID)
    private val songRepository: SongRepository          // Provides access to song data
) : ViewModel() {

    // Extracts the song ID from the navigation route
    private val id: Long
        get() = savedStateHandle.toRoute<Screens.SongDetail>().id

    // Internal mutable state for the screen
    private val _screenStateStream = MutableStateFlow(DetailScreenState())

    // Exposed immutable state to the UI
    val screenStateStream = _screenStateStream.asStateFlow()

    // When the ViewModel is created, start observing the song by ID
    init {
        songRepository.getSong(id = id)
            .onEach { song ->
                _screenStateStream.update { it.copy(song = song) }
            }
            .launchIn(viewModelScope)
    }

    // Called when the user clicks the favorite icon
    fun onFavoriteClick() {
        screenStateStream.value.song?.let { song ->
            val updatedSong = song.copy(favorite = !song.favorite) // Toggle the favorite state
            firebaseAnalytics.logEvent("add_favourite") {
                param("song_id", updatedSong.id)
            }
            viewModelScope.launch {
                songRepository.update(song = updatedSong)          // Persist the change
            }
        }
    }
}

// Represents the state shown on the Song Detail screen
data class DetailScreenState(
    val song: Song? = null,            // The currently displayed song
    val favorite: Boolean = false      // (Unused here, can be removed or linked to UI logic)
)
