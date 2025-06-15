package cz.cvut.fit.wladaosk.core.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorSchema = if (darkTheme) {
        DarkColorSchema
    } else {
        LightColorSchema
    }

    MaterialTheme(
        colorScheme = colorSchema,
        typography = Typography,
        content = content,
    )
}