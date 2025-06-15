package cz.cvut.fit.wladaosk.features.song.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fit.wladaosk.features.song.data.SongRepository
import cz.cvut.fit.wladaosk.features.song.domain.Song
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent

// ViewModel for managing the state of the List screen (local song list)
class ListViewModel(
    private val firebaseAnalytics: FirebaseAnalytics,
    private val songRepository: SongRepository // Injected repository for song data
) : ViewModel() {

    // Internal mutable state stream for the UI
    private val _screenStateStream = MutableStateFlow(ListScreenState())

    // Public read-only state stream exposed to the UI
    val screenStateStream = _screenStateStream.asStateFlow()

    init {
        // Start observing the local song stream from the repository
        songRepository.getAllStream()
            .onEach { songs ->
                // Update UI state whenever the local song list changes
                _screenStateStream.update {
                    it.copy(songs = songs)
                }
            }
            .launchIn(viewModelScope) // Automatically cancels when ViewModel is cleared
    }

    // Called when a song should be deleted from local storage
    fun deleteSong(song: Song) {
        firebaseAnalytics.logEvent("delete_song") {
            param("song_id", song.id)
        }
        viewModelScope.launch {
            songRepository.delete(song)
        }
    }
}

// UI state class representing the list of songs to show on screen
data class ListScreenState(
    val songs: List<Song> = emptyList() // Default to empty until data is loaded
)
