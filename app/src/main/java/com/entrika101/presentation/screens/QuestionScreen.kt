package com.entrika101.presentation.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.runtime.*
import androidx.compose.ui.unit.*
import com.entrika101.data.model.Series
import com.entrika101.presentation.components.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*

@Composable
fun QuestionScreen(ui: Ready, listen: () -> Unit, choose: (String) -> Unit) {
    val q = ui.question
    val accent = if (q.series == Series.YAPRAK_DOKUMU) Sage else Rose
    Eyebrow(q.series.label, accent)
    Gap(18)
    Heading(q.question)
    Gap(18)
    if (ui.hasQuote) {
        OutlinedButton(onClick = listen, modifier = Modifier.heightIn(min = 48.dp),
            border = BorderStroke(1.dp, accent.copy(alpha = .55f))) {
            Canvas(Modifier.size(24.dp, 20.dp)) {
                listOf(.3f, .65f, .95f, .45f, .7f, .28f).forEachIndexed { i, amplitude ->
                    val x = (i + .5f) * size.width / 6
                    val half = center.y * amplitude
                    drawLine(accent, Offset(x, center.y - half), Offset(x, center.y + half),
                        2.dp.toPx(), StrokeCap.Round)
                }
            }
            Spacer(Modifier.width(10.dp))
            Text(if (ui.session.sound) "Repliği tekrar dinle" else "Sesi aç ve dinle", color = accent)
        }
    } else {
        Ornament()
    }
    Gap(20)
    Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
        q.options.forEach { option -> AnswerButton(option, accent) { choose(option.id) } }
    }
}
