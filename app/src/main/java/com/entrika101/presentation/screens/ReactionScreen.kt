package com.entrika101.presentation.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.entrika101.media.MediaManager
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*

@Composable
fun ReactionScreen(ui: Ready, media: MediaManager, next: () -> Unit) {
    val answer = requireNotNull(ui.result)
    when (answer.correct) {
        true -> Eyebrow("Doğru cevap  •  +${ui.config.factPoints}", Sage)
        false -> Eyebrow("Yanlış cevap", Rose)
        null -> Eyebrow("Senin sahnen")
    }
    Gap()
    Body("“${answer.option.text}”", Cream)
    if (answer.correct == false) Body("Doğru cevap: ${answer.solution}", Sage)
    Gap(22)
    Panel {
        ReactionMedia(answer, media)
        Text(answer.option.reaction.message, fontFamily = FontFamily.Serif, fontSize = 23.sp,
            lineHeight = 31.sp, color = Cream, textAlign = TextAlign.Center)
    }
    if (ui.narration.isNotBlank()) {
        Gap(16)
        Body(ui.narration, Gold)
    }
    Gap(26)
    ActionButton("Devam et", next)
}
