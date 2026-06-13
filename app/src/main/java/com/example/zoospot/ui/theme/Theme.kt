package com.example.zoospot.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


private val ZooSpotColorScheme =
    lightColorScheme(

        primary = DarkGreen,

        secondary = PrimaryGreen,

        tertiary = AccentGreen,

        background = LightGreen,

        surface = White,

        onPrimary = White,

        onSecondary = White,

        onBackground = Color.Black,

        onSurface = Color.Black
    )

@Composable
fun ZooSpotTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ZooSpotColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}