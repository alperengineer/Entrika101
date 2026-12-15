package com.entrika101.presentation.components.events

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun BonusEvent(scene: Scene) {
    Eyebrow("Başarım bonusu")
    Text("+${scene.bonus}", color = Gold, fontFamily = FontFamily.Serif, fontSize = 72.sp)
    Body("Mizah puanı", Cream)
    Ornament()
}
