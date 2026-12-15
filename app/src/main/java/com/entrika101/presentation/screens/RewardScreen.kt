package com.entrika101.presentation.screens

import androidx.compose.runtime.*
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*

@Composable
fun RewardScreen(ui: Ready, finish: () -> Unit) {
    Eyebrow("Final sürprizi")
    GiftBox(true)
    Gap()
    Heading("Hediyen hazır")
    Gap(22)
    Body(ui.config.rewardMessage, Cream)
    Gap(20)
    Panel {
        Eyebrow("Yapımcı notu")
        Body(ui.producerNote, Cream)
        Body("— " + ui.config.adminName.ifBlank { "Admin" }, Gold)
    }
    Gap(24)
    ActionButton("Jeneriği izle", finish)
}
