package com.entrika101.presentation.components.events

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun ScriptOverrideEvent(scene: Scene) {
    Eyebrow("Kurgusal hata  •  Parodi", Rose)
    val control = remember { Animatable(1f) }
    LaunchedEffect(Unit) {
        control.animateTo(0f, keyframes {
            durationMillis = 1700
            .52f at 380
            .73f at 630
            .15f at 1100
            .26f at 1240
        })
    }
    Text(scene.title, Modifier.graphicsLayer {
        translationX = kotlin.math.sin(control.value * 40f) * 4.dp.toPx()
    }, fontFamily = FontFamily.Monospace, color = Gold, fontSize = 20.sp)
    Text("Senaristin kontrolü   %${(100 * control.value).toInt()}", color = Cream)
    LinearProgressIndicator(progress = { control.value }, modifier = Modifier.fillMaxWidth(),
        color = Rose, trackColor = Wine)
    HorizontalDivider(color = Wine)
    Heading(scene.message)
    Body(scene.context, Gold)
    Ornament()
}
