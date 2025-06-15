package cz.cvut.fit.wladaosk.core.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import cz.cvut.fit.wladaosk.features.song.data.data.DbSong
import cz.cvut.fit.wladaosk.features.song.data.data.SongDao

// This annotation defines the database configuration.
// It declares the entities (tables) used and the database version.
@Database(entities = [DbSong::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    // Abstract method that provides access to the DAO (Data Access Object) for songs.
    abstract fun songDao(): SongDao

    companion object {

        // Creates a new instance of the Room database.
        // This is usually called once and shared (e.g., via dependency injection).
        fun newInstance(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context,              // Application context
                AppDatabase::class.java, // Database class
                "app.db"              // Name of the database file
            ).build()
        }
    }
}