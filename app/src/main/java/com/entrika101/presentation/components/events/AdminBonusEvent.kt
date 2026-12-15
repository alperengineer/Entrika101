package com.entrika101.presentation.components.events

import androidx.compose.animation.core.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun AdminBonusEvent(scene: Scene) {
    Eyebrow("Admin torpili", Rose)
    if (scene.context.isNotBlank()) Body(scene.context)
    val counter = remember(scene.bonus) { Animatable(0f) }
    LaunchedEffect(counter) { counter.animateTo(scene.bonus.toFloat(), tween(1350)) }
    Text("+${counter.value.toInt()}", color = Gold, fontFamily = FontFamily.Serif, fontSize = 72.sp)
    Body("Mizah puanı")
    HorizontalDivider(color = Gold.copy(.35f))
    Body(scene.message, Cream)
}
