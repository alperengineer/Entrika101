package com.entrika101.presentation.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.entrika101.data.model.Series
import com.entrika101.presentation.animation.shimmer
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*
import java.util.Locale

@Composable
fun EpisodeHeader(ui: Ready) {
    val accent = if (ui.question.series == Series.YAPRAK_DOKUMU) Sage else Rose
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text("1. Sezon / Bölüm " + ui.question.id.toString().padStart(2, '0'),
            Modifier.weight(1f), color = Cream, fontWeight = FontWeight.Medium)
        Text("${ui.session.score.total} puan", color = Gold)
    }
    Row(Modifier.padding(top = 12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        repeat(ui.count) {
            Spacer(Modifier.weight(1f).height(4.dp).background(
                if (it <= ui.session.index) accent else Cream.copy(.14f), RoundedCornerShape(3.dp)))
        }
    }
}

@Composable
fun Eyebrow(text: String, color: Color = Gold) {
    Text(text.uppercase(Locale.forLanguageTag("tr")), color = color, style = GameType.labelMedium,
        textAlign = TextAlign.Center)
}

@Composable
fun Heading(text: String) {
    Text(text, style = Title, textAlign = TextAlign.Center, color = Cream)
}

@Composable
fun Body(text: String, color: Color = Muted) {
    Text(text, color = color, style = GameType.bodyLarge, textAlign = TextAlign.Center)
}

@Composable
fun Gap(dp: Int = 16) = Spacer(Modifier.height(dp.dp))

@Composable
fun Ornament() {
    val glow by shimmer()
    Canvas(Modifier.width(152.dp).height(20.dp)) {
        val x = center.x
        val y = center.y
        for (side in listOf(-1, 1)) {
            drawLine(Gold.copy(.65f), Offset(x + side * 18.dp.toPx(), y), Offset(x + side * x, y))
            drawCircle(Gold, 1.6.dp.toPx(), Offset(x + side * 13.dp.toPx(), y))
        }
        rotate(45f) {
            val r = 5.dp.toPx()
            drawRect(Gold, center - Offset(r,r), androidx.compose.ui.geometry.Size(2*r,2*r), style = Stroke(1.dp.toPx()))
            drawCircle(Gold.copy(.35f + glow * .65f), 2.4.dp.toPx())
        }
    }
}

@Composable
fun Panel(content: @Composable ColumnScope.() -> Unit) {
    Surface(shape = RoundedCornerShape(22.dp), color = Color.White.copy(.055f),
        border = BorderStroke(1.dp, Gold.copy(.27f))) {
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp), content = content)
    }
}
