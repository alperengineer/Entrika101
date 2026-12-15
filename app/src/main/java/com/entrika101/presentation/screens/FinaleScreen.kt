package com.entrika101.presentation.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*

@Composable
fun FinaleScreen(ui: Ready, reveal: () -> Unit) {
    Eyebrow("Sezon finali")
    Gap(12)
    Heading(ui.rank)
    Gap(20)
    val score = ui.session.score
    Panel {
        Text("${score.total} puan", color = Gold, fontSize = 36.sp, fontFamily = FontFamily.Serif)
        Body("${score.correct} / ${ui.graded} doğru  •  ${score.points} bilgi puanı")
        Body("+${score.bonus} mizah bonusu", Rose)
    }
    GiftBox(false)
    Body(ui.config.finalNote, Cream)
    Gap(24)
    ActionButton("Hediye kutusunu aç", reveal)
}
