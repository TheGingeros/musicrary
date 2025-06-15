package cz.cvut.fit.wladaosk.features.song.data.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Represents a table in the Room database named "song"
@Entity(tableName = "song")
data class DbSong(
    @PrimaryKey val id: Long,   // Unique ID of the song (used as the primary key)
    val title: String,          // Title of the song
    val artist: String,         // Name of the artist
    val album: String,          // URL or name of the album (usually album cover)
    val favorite: Boolean       // Whether the song is marked as a favorite
)
