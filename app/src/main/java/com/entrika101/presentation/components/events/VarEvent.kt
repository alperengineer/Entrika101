package com.entrika101.presentation.components.events

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun VarEvent(scene: Scene) {
    Eyebrow("VAR  •  Ağır çekim", Sage)
    val scan = remember { Animatable(0f) }
    LaunchedEffect(Unit) { scan.animateTo(1f, tween(1750, easing = LinearEasing)) }
    Canvas(Modifier.fillMaxWidth().height(110.dp)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(1.dp.toPx())
        drawRect(Olive.copy(.48f))
        repeat(8) { i ->
            if (i % 2 == 0) drawRect(Sage.copy(.06f), Offset(i*w/8, 0f), Size(w/8, h))
        }
        drawRect(Sage, style = stroke)
        drawLine(Sage, Offset(w/2, 0f), Offset(w/2, h), stroke.width)
        drawCircle(Sage, h*.27f, style = stroke)
        for (x in listOf(0f, .86f*w)) {
            drawRect(Sage, Offset(x, h*.2f), Size(w*.14f, h*.6f), style = stroke)
        }
        val x = w * (.08f + scan.value * .84f)
        drawLine(Gold, Offset(x, 0f), Offset(x, h), 3.dp.toPx())
        drawCircle(Cream, 7.dp.toPx(), Offset(x, h*(.7f - .4f*scan.value)))
    }
    Eyebrow(if (scan.value < 1f) "Kayıt inceleniyor" else "Karar kesinleşti")
    Heading(scene.message)
    if (scene.bonus > 0) Eyebrow("Admin müdahalesi", Rose)
}
