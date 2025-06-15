package cz.cvut.fit.wladaosk.features.song.data.api

import kotlinx.serialization.Serializable

// Represents the structure of the JSON response returned by the "search" endpoint of the API
@Serializable
data class SearchResponse(
    val data: List<SongApi> // List of songs returned by the API (in SongApi format)
)
