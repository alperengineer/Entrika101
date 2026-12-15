package com.entrika101.presentation.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun Entrika101Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(primary = Gold, onPrimary = Plum, secondary = Rose,
            surface = Plum, onSurface = Cream, background = Plum, onBackground = Cream),
        typography = GameType, content = content
    )
}
