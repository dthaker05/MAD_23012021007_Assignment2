package com.example.mad_23012021007_assignment2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = md_theme_primary,
    onPrimary = md_theme_onPrimary,
    background = md_theme_background,
    surface = md_theme_surface,
    onBackground = md_theme_onBackground,
    onSurface = md_theme_onSurface,
    secondary = md_theme_secondary
)

private val DarkColors = darkColorScheme(
    primary = md_theme_primary,
    onPrimary = md_theme_onPrimary
)

@Composable
fun QueryQuillTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}
