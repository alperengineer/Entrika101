package com.entrika101.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.*
import com.entrika101.data.model.Series
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*

@Composable
fun QuestionScreen(ui: Ready, choose: (String) -> Unit) {
    val q = ui.question
    val accent = if (q.series == Series.YAPRAK_DOKUMU) Sage else Rose
    Eyebrow(q.series.label, accent)
    Gap(18)
    Heading(q.question)
    Gap(18)
    Ornament()
    Gap(20)
    Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
        q.options.forEach { option -> AnswerButton(option, accent) { choose(option.id) } }
    }
}
