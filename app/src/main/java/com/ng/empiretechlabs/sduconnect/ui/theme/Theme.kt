package com.ng.empiretechlabs.sduconnect.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = SduPrimary,
    onPrimary = Color.White,
    secondary = SduSurface2,
    onSecondary = SduForeground,
    tertiary = SduBrand,
    background = SduBackground,
    onBackground = SduForeground,
    surface = SduBackground,
    onSurface = SduForeground,
    surfaceVariant = SduSurface2,
    onSurfaceVariant = SduMuted,
    outline = SduBorder,
    error = SduDanger,
)

private val DarkColors = darkColorScheme(
    primary = SduDarkPrimary,
    onPrimary = Color.White,
    secondary = SduDarkSurface2,
    onSecondary = SduDarkForeground,
    tertiary = SduDarkBrand,
    background = SduDarkBackground,
    onBackground = SduDarkForeground,
    surface = SduDarkSurface,
    onSurface = SduDarkForeground,
    surfaceVariant = SduDarkSurface2,
    onSurfaceVariant = SduDarkMuted,
    outline = SduDarkBorder,
    error = Color(0xFFF87171),
)

@Composable
fun SduConnectTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = SduTypography,
        content = content,
    )
}
