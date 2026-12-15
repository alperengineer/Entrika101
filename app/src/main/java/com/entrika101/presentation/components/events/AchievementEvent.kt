package com.entrika101.presentation.components.events

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.graphicsLayer
import com.entrika101.presentation.animation.shimmer
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun AchievementEvent(scene: Scene) {
    Eyebrow("Gizli başarım")
    val light by shimmer()
    Column(Modifier.fillMaxWidth().border(1.dp, Gold).padding(5.dp)
        .border(1.dp, Gold.copy(.45f)).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.graphicsLayer { rotationZ = -7f + light * 14f }) { Seal("★") }
        Eyebrow(scene.context, Cream)
        Heading(scene.title)
        Ornament()
    }
    Body(scene.message)
}
