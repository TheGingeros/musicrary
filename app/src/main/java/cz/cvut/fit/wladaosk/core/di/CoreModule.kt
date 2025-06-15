package cz.cvut.fit.wladaosk.core.di

import com.google.firebase.analytics.FirebaseAnalytics
import cz.cvut.fit.wladaosk.core.data.api.ApiClient
import cz.cvut.fit.wladaosk.core.data.db.AppDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

// This Koin module provides core-level dependencies (used across the app)
val coreModule = module {

    // Registers AppDatabase as a singleton.
    // It will be initialized using the application context and reused wherever injected.
    single {
        AppDatabase.newInstance(androidContext())
    }

    // Registers FireBaseAnalytics as a singleton.
    // It will be initialized using the application context and reused wherever injected.
    single {
        FirebaseAnalytics.getInstance(androidContext())
    }

    // Registers ApiClient as a singleton using Koin's singleOf DSL function.
    // This means one shared instance will be used throughout the app.
    singleOf(::ApiClient)
}