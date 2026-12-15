package com.entrika101.presentation.components.events

import androidx.compose.runtime.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*

@Composable
fun PersonalCallbackEvent(scene: Scene) {
    Eyebrow("Kulis mesajı")
    Seal("✉")
    Body(scene.context)
    Heading(scene.message)
}
