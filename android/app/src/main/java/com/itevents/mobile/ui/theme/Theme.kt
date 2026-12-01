
package com.itevents.mobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary = Ink,
    onPrimary = White,

    secondary = PastelBlue,
    onSecondary = Ink,

    tertiary = PastelPink,
    onTertiary = Ink,

    background = Paper,
    onBackground = Ink,

    surface = SurfaceLight,
    onSurface = Ink,

    surfaceVariant = PastelYellow,
    onSurfaceVariant = Muted,

    outline = Line,
    error = ErrorRed,
    onError = White
)

@Composable
fun TunisiaEventsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
