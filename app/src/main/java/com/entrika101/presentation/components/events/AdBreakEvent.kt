package com.entrika101.presentation.components.events

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import kotlinx.coroutines.delay
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun AdBreakEvent(scene: Scene) {
    var seconds by rememberSaveable { mutableIntStateOf(5) }
    LaunchedEffect(Unit) {
        while (seconds > 0) {
            delay(1000)
            seconds--
        }
    }
    Eyebrow("Reklam arası")
    Seal("F")
    Text(scene.title, color = Sage, fontWeight = FontWeight.Black, fontSize = 30.sp,
        textAlign = TextAlign.Center)
    Body(scene.message)
    LinearProgressIndicator(progress = { seconds / 5f }, modifier = Modifier.fillMaxWidth(),
        color = Gold, trackColor = Wine)
    Eyebrow(if (seconds == 0) "Reklam bitti" else "Kalan süre  •  $seconds sn")
}
