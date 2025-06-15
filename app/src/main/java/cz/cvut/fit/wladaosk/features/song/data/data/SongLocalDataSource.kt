package cz.cvut.fit.wladaosk.features.song.data.data

import cz.cvut.fit.wladaosk.features.song.domain.Song
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// A local data source that provides access to songs stored in the local Room database
class SongLocalDataSource(private val songDao: SongDao) {

    // Returns a reactive stream (Flow) of all songs from the database, mapped to the domain model
    fun getSongsStream(): Flow<List<Song>> = songDao.getSongsStream().map { dbSongs ->
        dbSongs.map { it.toDomain() } // Convert each DbSong to domain-level Song
    }

    // Converts database model (DbSong) to domain model (Song)
    private fun DbSong.toDomain(): Song {
        return Song(
            id = id,
            title = title,
            artist = artist,
            album = album,
            favorite = favorite
        )
    }

    // Returns a reactive stream of a single song by ID, mapped to domain model
    fun getSong(id: Long): Flow<Song?> {
        return songDao.getSong(id).map { it?.toDomain() }
    }

    // Converts domain model (Song) to database model (DbSong)
    private fun Song.toDb(): DbSong {
        return DbSong(
            id = id,
            title = title,
            artist = artist,
            album = album,
            favorite = favorite
        )
    }

    // Updates an existing song in the database
    suspend fun update(song: Song) {
        songDao.update(song.toDb())
    }

    // Inserts a new song into the database
    suspend fun insertSong(song: Song) {
        songDao.insert(song.toDb())
    }

    // Deletes a song from the database by its ID
    suspend fun delete(song: Song) {
        songDao.deleteById(song.id)
    }
}
