package cz.cvut.fit.wladaosk

import android.app.Application
import cz.cvut.fit.wladaosk.core.di.coreModule
import cz.cvut.fit.wladaosk.features.notification.NotificationUtil
import cz.cvut.fit.wladaosk.features.song.di.songModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

// Custom Application class – the entry point of the app's lifecycle
class App : Application() {

    override fun onCreate() {
        super.onCreate()

        // Create the notification channel for showing notifications (Android 8+)
        NotificationUtil.createNotificationChannel(this)

        // Start the Koin dependency injection framework
        startKoin {
            androidContext(this@App)           // Provide the application context to Koin
            modules(coreModule, songModule)    // Load the app's Koin modules
        }
    }
}
