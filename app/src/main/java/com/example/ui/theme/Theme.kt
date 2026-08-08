package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = BssRedPrimary,
    onPrimary = Color.White,
    primaryContainer = BssRedLight,
    onPrimaryContainer = BssRedDark,
    secondary = BssNavyPrimary,
    onSecondary = Color.White,
    secondaryContainer = BssNavySecondary,
    onSecondaryContainer = Color.White,
    tertiary = BssAmberCert,
    onTertiary = Color.White,
    background = BssBgLight,
    onBackground = BssTextDark,
    surface = BssCardLight,
    onSurface = BssTextDark,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = BssTextMuted,
    outline = BssBorderLight
)

private val DarkColorScheme = darkColorScheme(
    primary = BssRedPrimary,
    onPrimary = Color.White,
    primaryContainer = BssRedDark,
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF38BDF8),
    onSecondary = Color.Black,
    secondaryContainer = BssNavySecondary,
    onSecondaryContainer = Color.White,
    tertiary = BssAmberCert,
    background = BssNavyPrimary,
    onBackground = Color.White,
    surface = BssNavySecondary,
    onSurface = Color.White,
    surfaceVariant = BssNavySurface,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF334155)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Keep consistent branded theme regardless of dynamic system colors for strong enterprise brand identity
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

