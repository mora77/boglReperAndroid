package com.bogl.reperandroid.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BoglDarkColorScheme = darkColorScheme(
    primary = BoglLightGreen,
    secondary = BoglGreen,
    background = BoglDarkBackground,
    surface = BoglSurface,
    onPrimary = BoglDarkBackground,
    onSecondary = BoglTextPrimary,
    onBackground = BoglTextPrimary,
    onSurface = BoglTextPrimary
)

private val BoglLightColorScheme = lightColorScheme(
    primary = BoglGreen,
    secondary = BoglLightGreen,
    background = BoglTextPrimary,
    surface = BoglTextPrimary,
    onPrimary = BoglTextPrimary,
    onSecondary = BoglTextPrimary,
    onBackground = BoglDarkBackground,
    onSurface = BoglDarkBackground
)

@Composable
fun BOGLReperAndroidTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        BoglDarkColorScheme
    } else {
        BoglLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = BoglTypography,
        content = content
    )
}