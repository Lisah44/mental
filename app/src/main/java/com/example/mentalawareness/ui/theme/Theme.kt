
package com.example.mentalawareness.ui.theme
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Lavender,
    secondary = Teal,
    tertiary = SoftPink,
    background = DarkBackground,
    surface = Color(0xFF1C2638),
    onPrimary = Navy,
    onSecondary = Navy,
    onTertiary = Navy,
    onBackground = LightText,
    onSurface = LightText
)

private val LightColorScheme = lightColorScheme(
    primary = Navy,
    secondary = Lavender,
    tertiary = Teal,
    background = LightBackground,
    surface = WhiteCard,
    onPrimary = LightText,
    onSecondary = Navy,
    onTertiary = Navy,
    onBackground = DarkText,
    onSurface = DarkText
)

@Composable
fun MentalAwarenessTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
