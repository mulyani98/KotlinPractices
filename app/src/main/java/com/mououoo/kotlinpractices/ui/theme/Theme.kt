package com.mououoo.kotlinpractices.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorPalette = lightColorScheme(
    primary = CherryBlossom,
    onPrimary = CherryBlack,
    secondary = CherryMint,
    onSecondary = CherryBlack,
    background = CherryWhite,
    onBackground = CherryBlack,
    surface = CherryWhite,
    onSurface = CherryBlack
)

@Composable
fun MyAppTheme(
    content: @Composable () -> Unit
) {
    val colors = LightColorPalette

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}