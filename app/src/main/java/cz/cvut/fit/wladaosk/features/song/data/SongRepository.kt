package cz.cvut.fit.wladaosk.features.song.data

import cz.cvut.fit.wladaosk.features.song.data.api.SongRemoteDataSource
import cz.cvut.fit.wladaosk.features.song.data.data.SongLocalDataSource
import cz.cvut.fit.wladaosk.features.song.domain.Song
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Repository that connects local and remote data sources and exposes a clean API to the rest of the app
class SongRepository(
    private val localDataSource: SongLocalDataSource,   // Handles Room database operations
    private val remoteDataSource: SongRemoteDataSource  // Handles API calls to Deezer
) {

    // Stream of all songs stored locally
    fun getAllStream(): Flow<List<Song>> = localDataSource.getSongsStream()

    // Stream of a single song by its ID
    fun getSong(id: Long): Flow<Song?> = localDataSource.getSong(id)

    // Stream of songs filtered by "favorite" flag
    fun getFavoritesStream(): Flow<List<Song>> {
        return getAllStream().map { songs ->
            songs.filter { it.favorite }
        }
    }

    // Update an existing song in the local database (e.g., toggling favorite)
    suspend fun update(song: Song) {
        localDataSource.update(song)
    }

    // Search for songs remotely using a name filter
    suspend fun search(nameFilter: String): List<Song> {
        return remoteDataSource.filterSongs(value = nameFilter)
    }

    // Add a song to the local database (e.g., from search results)
    suspend fun addSongToLocal(song: Song) {
        localDataSource.insertSong(song)
    }

    // Delete a song from the local database
    suspend fun delete(song: Song) {
        localDataSource.delete(song)
    }
}
