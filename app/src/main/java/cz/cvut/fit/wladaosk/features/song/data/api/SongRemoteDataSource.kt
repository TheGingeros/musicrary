package cz.cvut.fit.wladaosk.features.song.data.api

import cz.cvut.fit.wladaosk.core.data.api.ApiClient
import cz.cvut.fit.wladaosk.features.song.domain.Song
import io.ktor.client.request.parameter
import io.ktor.http.HttpMethod

// Data source responsible for fetching songs from the remote API (Deezer)
class SongRemoteDataSource(
    private val apiClient: ApiClient, // Injected Ktor-based HTTP client
) {

    // Fetches songs from the API using a search query
    suspend fun filterSongs(value: String): List<Song> {
        // Makes an HTTP GET request to "search?q=value"
        val response = apiClient.request<SearchResponse>(
            endpoint = "search",               // API endpoint
            method = HttpMethod.Get,           // Use HTTP GET
            requestBuilder = {
                parameter("q", value)          // Add search query parameter
            }
        )

        // Maps the API model to the domain model `Song`
        return response.data.map { song ->
            Song(
                id = song.id,                      // Song ID
                title = song.title,                // Song title
                artist = song.artist.name,         // Extract artist name from nested object
                album = song.album.cover,          // Extract album cover URL
                favorite = false                   // Default: not marked as favorite
            )
        }
    }
}
