package com.entrika101.presentation.components.events

import androidx.compose.runtime.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*

@Composable
fun CallbackEvent(scene: Scene) {
    Eyebrow("Önceki bölümlerde")
    Seal("05")
    Body(scene.context)
    Heading(scene.message)
}
