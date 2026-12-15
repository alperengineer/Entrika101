package com.entrika101.presentation.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Modifier
import com.entrika101.presentation.animation.openCurtains
import com.entrika101.presentation.animation.titleReveal
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*

@Composable
fun WelcomeScreen(ui: Ready, start: () -> Unit) {
    Eyebrow("1. Sezon   •   ${ui.count} bölüm")
    Gap(6)
    Box(Modifier.openCurtains()) { Bosphorus() }
    Text(ui.config.title, Modifier.titleReveal(), color = Cream, fontSize = 50.sp, lineHeight = 58.sp,
        letterSpacing = (-1.5).sp, fontFamily = FontFamily.Serif, textAlign = TextAlign.Center)
    Gap(8)
    Text(ui.config.subtitle, color = Gold, fontSize = 21.sp,
        fontFamily = FontFamily.Serif, fontStyle = FontStyle.Italic, textAlign = TextAlign.Center)
    Gap(20)
    Ornament()
    Gap()
    Body("Yaprak Dökümü  •  Kızılcık Şerbeti")
    Gap(36)
    ActionButton("Sezonu başlat", start)
}
