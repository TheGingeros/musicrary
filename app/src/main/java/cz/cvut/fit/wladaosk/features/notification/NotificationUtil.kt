package cz.cvut.fit.wladaosk.features.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import cz.cvut.fit.wladaosk.R

// Utility object that handles notification creation and display
object NotificationUtil {
    private const val CHANNEL_ID = "song_added_channel"    // Unique ID for the notification channel
    private const val CHANNEL_NAME = "Song Notifications"  // User-visible name of the channel

    // Create a notification channel (required for Android 8.0+)
    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,                     // Channel ID
                CHANNEL_NAME,                   // Channel name
                NotificationManager.IMPORTANCE_DEFAULT // Importance level
            )

            // Register the channel with the system
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    // Show a notification indicating that a song has been added
    fun showSongAddedNotification(context: Context, songTitle: String) {
        // Check for POST_NOTIFICATIONS permission (required from Android 13+)
        if (ActivityCompat.checkSelfPermission(
                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return // Exit early if permission not granted
        }

        // Build the notification content
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)              // Icon shown in status bar
            .setContentTitle("Song added")                         // Title of the notification
            .setContentText("\"$songTitle\" has been added to your list") // Message body
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)      // Priority level
            .build()

        // Display the notification using a unique ID based on the song title
        NotificationManagerCompat.from(context).notify(songTitle.hashCode(), notification)
    }
}
