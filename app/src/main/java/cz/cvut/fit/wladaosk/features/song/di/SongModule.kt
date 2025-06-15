package cz.cvut.fit.wladaosk.features.song.di

import cz.cvut.fit.wladaosk.core.data.db.AppDatabase
import cz.cvut.fit.wladaosk.features.song.data.SongRepository
import cz.cvut.fit.wladaosk.features.song.data.api.SongRemoteDataSource
import cz.cvut.fit.wladaosk.features.song.data.data.SongLocalDataSource
import cz.cvut.fit.wladaosk.features.song.presentation.detail.DetailViewModel
import cz.cvut.fit.wladaosk.features.song.presentation.favorite.FavoritesViewModel
import cz.cvut.fit.wladaosk.features.song.presentation.list.ListViewModel
import cz.cvut.fit.wladaosk.features.song.presentation.search.SearchViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

// Koin DI module for providing dependencies related to the "song" feature
val songModule = module {

    // Provide a new instance of SongRemoteDataSource whenever needed
    factoryOf(::SongRemoteDataSource)

    // Provide the SongDao from the AppDatabase singleton
    single { get<AppDatabase>().songDao() }

    // Provide a new instance of SongLocalDataSource whenever needed
    factoryOf(::SongLocalDataSource)

    // Provide a singleton instance of SongRepository
    singleOf(::SongRepository)

    // Provide ViewModels using Koin's `viewModelOf` DSL
    viewModelOf(::ListViewModel)
    viewModelOf(::FavoritesViewModel)
    viewModelOf(::DetailViewModel)
    viewModelOf(::SearchViewModel)
}
