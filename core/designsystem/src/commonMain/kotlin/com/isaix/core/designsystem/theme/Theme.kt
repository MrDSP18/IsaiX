package com.isaix.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = NothingWhite,
    secondary = NothingRed,
    tertiary = GlassWhite,
    background = NothingBlack,
    surface = DarkGray,
    onPrimary = NothingBlack,
    onSecondary = NothingWhite,
    onBackground = NothingWhite,
    onSurface = NothingWhite
)

private val LightColorScheme = lightColorScheme(
    primary = NothingBlack,
    secondary = NothingRed,
    tertiary = GlassBlack,
    background = NothingWhite,
    surface = LightGray,
    onPrimary = NothingWhite,
    onSecondary = NothingWhite,
    onBackground = NothingBlack,
    onSurface = NothingBlack
)

@Composable
fun IsaiXTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = IsaiXTypography,
        content = content
    )
}
