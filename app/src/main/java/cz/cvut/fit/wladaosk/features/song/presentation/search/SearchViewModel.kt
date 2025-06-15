package cz.cvut.fit.wladaosk.features.song.presentation.search

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent
import cz.cvut.fit.wladaosk.features.notification.NotificationUtil
import cz.cvut.fit.wladaosk.features.song.data.SongRepository
import cz.cvut.fit.wladaosk.features.song.domain.Song
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

// ViewModel responsible for handling search logic and UI state for the Search screen
class SearchViewModel(
    private val firebaseAnalytics: FirebaseAnalytics,
    private val appContext: Context,           // Needed to show notifications
    private val songRepository: SongRepository // Handles song data (remote & local)
) : ViewModel() {

    // Mutable state that holds the current UI state (search query + result list)
    private val _screenStateStream = MutableStateFlow(SearchScreenState())

    // Public read-only version of the state
    val screenStateStream = _screenStateStream.asStateFlow()

    // Reference to the current search coroutine (to cancel if user types again quickly)
    private var searchJob: Job? = null

    // Called whenever the search input changes
    fun searchSongs(query: String) {
        searchJob?.cancel() // Cancel ongoing search if any
        if (query.isBlank()) {
            clearText() // If the input is empty, clear results
        } else {
            _screenStateStream.update { it.copy(query = query) } // Update query in state
            search(nameFilter = query) // Perform search
        }
    }

    // Clears the search input and results
    fun clearText() {
        _screenStateStream.update {
            it.copy(
                query = "",
                songs = emptyList()
            )
        }
    }

    // Launches a coroutine to perform the search after a short delay (debounce behavior)
    private fun search(nameFilter: String) {
        searchJob = viewModelScope.launch {
            try {
                delay(200.milliseconds) // Wait a bit to avoid rapid repeated searches
                val songs = songRepository.search(nameFilter = nameFilter) // Search songs from remote
                _screenStateStream.update { it.copy(songs = songs) } // Update state with results
            } catch (t: Throwable) {
                Log.d("SearchViewModel", t.message, t) // Log error if something goes wrong
            }
        }
    }

    // Saves a selected song to the local database and shows a notification
    fun addSongToLocal(song: Song) {
        firebaseAnalytics.logEvent("add_song_local") {
            param("song_id", song.id)
        }
        viewModelScope.launch {
            songRepository.addSongToLocal(song)
            NotificationUtil.showSongAddedNotification(appContext, song.title)
        }
    }
}

// Data class holding the current state of the Search screen
data class SearchScreenState(
    val query: String = "",               // Current search input text
    val songs: List<Song> = emptyList()   // Songs returned from search
)
