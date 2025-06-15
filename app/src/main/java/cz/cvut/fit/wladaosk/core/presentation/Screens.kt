package cz.cvut.fit.wladaosk.core.presentation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import cz.cvut.fit.wladaosk.R
import kotlinx.serialization.Serializable

// Sealed interface representing all possible navigation destinations (screens) in the app
sealed interface Screens {

    // Nested sealed interface for top-level tabs (e.g., shown in bottom navigation)
    sealed interface TopLevel : Screens {

        // Annotation for resource ID of an icon
        @get:DrawableRes
        val icon: Int

        // Annotation for resource ID of a title string
        @get:StringRes
        val title: Int

        // Represents the "Songs" screen (song list)
        @Serializable
        data object Songs : TopLevel {
            override val title: Int
                get() = R.string.songs

            override val icon: Int
                get() = R.drawable.ic_songs
        }

        // Represents the "Favorites" screen (favorite songs)
        @Serializable
        data object Favorites : TopLevel {
            override val title: Int
                get() = R.string.favorites

            override val icon: Int
                get() = R.drawable.ic_favorites_filled
        }

        // Utility to list all top-level screens (useful for bottom nav)
        companion object {
            val all get() = listOf(Songs, Favorites)
        }
    }

    // Represents the search screen (doesn’t belong to top-level navigation)
    @Serializable
    data object Search : Screens

    // Represents the detail screen for a specific song, carrying its ID
    @Serializable
    data class SongDetail(val id: Long) : Screens
}
