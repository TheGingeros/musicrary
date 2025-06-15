package cz.cvut.fit.wladaosk.features.song.domain

// Domain model representing a Song in the app
data class Song(
    val id: Long,         // Unique identifier of the song
    val title: String,    // Title of the song
    val artist: String,   // Name of the artist
    val album: String,    // Album information (e.g. cover image URL)
    val favorite: Boolean // Whether the song is marked as a favorite
)
