package com.jihadjpbd.mykmp.shared.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KajKothayLightColorScheme = lightColorScheme(
    primary = KajKothayTeal,
    onPrimary = Color.White,
    primaryContainer = KajKothayTealAccent,
    onPrimaryContainer = Color.White,
    secondary = KajKothayTealAccent,
    onSecondary = Color.White,
    background = KajKothayLightBackground,
    onBackground = KajKothayTextPrimaryLight,
    surface = KajKothaySurfaceLight,
    onSurface = KajKothayTextPrimaryLight,
    surfaceVariant = KajKothayLightBackground,
    onSurfaceVariant = KajKothayTextSecondaryLight,
    error = KajKothayErrorLight,
    onError = Color.White,
    outline = KajKothayOutline
)

private val KajKothayDarkColorScheme = darkColorScheme(
    primary = KajKothayTealAccent,
    onPrimary = KajKothayTealDark,
    primaryContainer = KajKothayTealDark,
    onPrimaryContainer = KajKothayTealAccent,
    secondary = KajKothayTeal,
    onSecondary = Color.White,
    background = KajKothayDarkBackground,
    onBackground = KajKothayTextPrimaryDark,
    surface = KajKothaySurfaceDark,
    onSurface = KajKothayTextPrimaryDark,
    surfaceVariant = KajKothayDarkBackground,
    onSurfaceVariant = KajKothayTextSecondaryDark,
    error = KajKothayErrorDark,
    onError = Color.Black,
    outline = KajKothayOutline
)

@Composable
fun KajKothayTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) KajKothayDarkColorScheme else KajKothayLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KajKothayTypography,
        content = content
    )
}
