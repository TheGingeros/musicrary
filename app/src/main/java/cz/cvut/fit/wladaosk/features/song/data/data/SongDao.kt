package cz.cvut.fit.wladaosk.features.song.data.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// Data Access Object (DAO) for accessing the "song" table in the Room database
@Dao
interface SongDao {

    // Returns a reactive stream of all songs in the database
    @Query("SELECT * FROM song")
    fun getSongsStream(): Flow<List<DbSong>>

    // Returns a reactive stream of a single song by its ID
    @Query("SELECT * FROM song WHERE id = :id")
    fun getSong(id: Long): Flow<DbSong?>

    // Synchronizes the local database with a new list of songs
    // (by replacing or updating existing records)
    @Transaction
    suspend fun synchronize(songs: List<DbSong>) {
        insertOrUpdateAll(songs)
    }

    // Inserts a list of songs; fails on conflict (e.g. duplicate ID)
    @Insert
    suspend fun insert(songs: List<DbSong>)

    // Inserts a single song; ignores if a conflict occurs (e.g. already exists)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(song: DbSong)

    // Inserts or updates (replaces) all songs depending on conflicts
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateAll(songs: List<DbSong>)

    // Updates an existing song in the database
    @Update
    suspend fun update(character: DbSong)

    // Deletes all songs from the database
    @Query("DELETE FROM song")
    suspend fun deleteAll()

    // Deletes a specific song by its ID
    @Query("DELETE FROM song WHERE id = :id")
    suspend fun deleteById(id: Long)
}
