package cz.cvut.fit.wladaosk.features.song.data.api

import kotlinx.serialization.Serializable

// Represents the structure of a song as returned by the Deezer API
@Serializable
data class SongApi(
    val id: Long,        // Unique ID of the song
    val title: String,   // Title of the song
    val artist: Artist,  // Nested object containing artist info
    val album: Album     // Nested object containing album info
) {

    // Nested data class representing the artist of the song
    @Serializable
    data class Artist(
        val name: String // Name of the artist
    )

    // Nested data class representing the album of the song
    @Serializable
    data class Album(
        val cover: String // URL to the album cover image
    )
}
