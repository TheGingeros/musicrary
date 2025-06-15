package cz.cvut.fit.wladaosk.features.main

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.content.ContextCompat
import cz.cvut.fit.wladaosk.core.presentation.ui.theme.MyApplicationTheme
import android.Manifest
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat

// Main entry point of the app — the root activity launched at startup
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Android 13+ requires explicit permission to show notifications
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Check if notification permission is already granted
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // If not granted, request it from the user
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    1001 // Request code to identify this specific permission request
                )
            }
        }

        // Set the UI content using Jetpack Compose
        setContent {
            // Apply your app's custom Material theme
            MyApplicationTheme {
                // Load the root composable (main screen of the app)
                MainScreen()
            }
        }
    }
}
