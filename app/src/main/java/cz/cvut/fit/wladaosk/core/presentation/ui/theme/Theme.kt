package cz.cvut.fit.wladaosk.core.presentation.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorSchema = if (darkTheme) {
        HomeworkDarkColorSchema
    } else {
        HomeworkLightColorSchema
    }

    MaterialTheme(
        colorScheme = colorSchema,
        typography = HomeworkTypography,
        content = content,
    )
}