# 🎵 Musicrary

Musicrary is an Android application for collecting, managing, and enjoying your favorite songs. It allows users to search for music, save tracks locally, view song details, and mark their favorites — all within a beautiful and smooth Jetpack Compose UI.

## 📱 Features

- 🔍 **Search Songs**: Search for songs online using a remote API.
- 📥 **Save Locally**: Add songs from the search results to your local collection.
- ❤️ **Mark Favorites**: Toggle favorite status on songs you love.
- 📄 **Song Detail View**: View detailed information about each song including album cover and artist.
- 🗑️ **Delete Songs**: Easily remove songs from your collection.

## 🏗️ Architecture

Musicrary follows a clean MVVM architecture with a repository pattern:

- **Presentation Layer**: Built with Jetpack Compose and ViewModels (e.g., `ListViewModel`, `SearchViewModel`, `DetailViewModel`)
- **Domain Layer**: Defines `Song` data models and business logic
- **Data Layer**: Handles local (`Room`) and remote (`Ktor`) data sources, with `SongRepository` managing the data flow

## 🧩 Tech Stack

- Kotlin + Coroutines
- Jetpack Compose
- Room (local database)
- Ktor Client (remote API communication)
- StateFlow + Live UI Binding
- Coil (for loading album covers)
- Koin for DI

## 📁 Project Structure

- `features/`
  - `song/`
    - `data/`
      - `api/` – Remote data source (Ktor)
      - `data/` – Local data source (Room)
      - `SongRepository.kt` – Merges local and remote data logic
    - `domain/` – Song model
    - `presentation/`
      - `list/` – Main song list screen
      - `search/` – Song search screen
      - `detail/` – Detail view screen


## 🚀 Getting Started

1. Clone the repository
2. Open in Android Studio
3. Build and run the app on your emulator or device

Make sure you have internet access for search functionality and the API is reachable.