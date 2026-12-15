package com.entrika101.presentation.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*
import kotlinx.coroutines.delay

@Composable
fun CreditsScreen(ui: Ready, restart: () -> Unit) {
    Eyebrow("Jenerik")
    Gap()
    Heading(ui.config.title)
    Ornament()
    val scroll = rememberScrollState()
    LaunchedEffect(scroll) {
        delay(750)
        if (scroll.value == 0) {
            scroll.animateScrollTo(scroll.maxValue, tween(14500, easing = LinearEasing))
        }
    }
    Box(Modifier.fillMaxWidth().height(318.dp).background(Plum)) {
        Column(Modifier.fillMaxWidth().verticalScroll(scroll).padding(vertical = 34.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Bosphorus()
            ui.creditLines.chunked(2).forEach { pair ->
                Gap(35)
                Eyebrow(pair.first())
                Gap(7)
                pair.getOrNull(1)?.let { Heading(it) }
            }
            Gap(34)
            Ornament()
            Gap()
            Body(ui.config.credits, Cream)
            Gap(34)
            Eyebrow("Sezon sonu")
            Gap(22)
        }
        Box(Modifier.matchParentSize().background(Brush.verticalGradient(
            0f to Plum, .1f to Color.Transparent, .9f to Color.Transparent, 1f to Plum
        )))
    }
    Gap(26)
    ActionButton("Yeniden oyna", restart)
}
