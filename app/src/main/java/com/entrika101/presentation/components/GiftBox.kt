package com.entrika101.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.unit.*
import com.entrika101.presentation.animation.shimmer
import com.entrika101.presentation.theme.*

@Composable
fun GiftBox(open: Boolean) {
    val lift = remember { Animatable(0f) }
    LaunchedEffect(open) { lift.animateTo(if (open) 1f else 0f, spring(dampingRatio = .58f)) }
    val light by shimmer()
    val heartbeat by rememberInfiniteTransition(label = "Hediye").animateFloat(
        1f, 1f, infiniteRepeatable(keyframes {
            durationMillis = 1600
            1.05f at 120
            1f at 240
            1.035f at 380
            1f at 540
        }), label = "Kalp atışı"
    )
    Canvas(Modifier.size(184.dp, 166.dp).graphicsLayer {
        scaleX = if (open) 1f else heartbeat
        scaleY = scaleX
    }) {
        scale(size.width / 184f, pivot = Offset.Zero) {
            val glow = Brush.radialGradient(listOf(Gold.copy(.15f + .16f * light), Color.Transparent),
                Offset(92f, 85f), 90f)
            drawCircle(glow, 90f, Offset(92f, 85f))
            val satin = Brush.horizontalGradient(listOf(Wine, Color(0xffad5972), Wine), 30f, 155f)
            drawRoundRect(satin, Offset(41f, 85f), Size(102f, 70f), CornerRadius(6f))
            drawRect(Gold, Offset(84f, 86f), Size(16f, 69f))
            drawRect(Plum.copy(.35f), Offset(41f, 87f), Size(102f, 8f))
            if (open) {
                val origin = Offset(92f, 85f)
                for (i in -4..4) {
                    drawLine(Gold.copy(.36f * light), origin,
                        origin + Offset(i * 18f, -72f) * lift.value, 1.4f, StrokeCap.Round)
                }
            } else {
                drawCircle(Plum, 13f, Offset(92f, 117f))
                drawCircle(Gold, 13f, Offset(92f, 117f), style = Stroke(1.4f))
                drawCircle(Gold, 3.4f, Offset(92f, 114f))
                drawLine(Gold, Offset(92f, 115f), Offset(92f, 123f), 3.5f)
            }
            translate(-12f * lift.value, -44f * lift.value) {
                rotate(-12f * lift.value, Offset(92f, 80f)) {
                    for (d in listOf(-1,1)) {
                        val bow = Path().apply {
                            moveTo(92f, 69f)
                            cubicTo(92f + d*58f, 65f, 92f + d*26f, 22f, 92f, 69f)
                        }
                        drawPath(bow, Gold, style = Stroke(6f))
                    }
                    drawRoundRect(satin, Offset(35f, 67f), Size(114f, 22f), CornerRadius(4f))
                    drawRect(Gold, Offset(83f, 67f), Size(18f, 22f))
                }
            }
            repeat(12) { i ->
                val pos = Offset((i*47 % 175).toFloat()+4f, 86f - (i*17 % 69)*lift.value)
                rotate(45f, pos) { drawRect(Gold.copy(lift.value), pos, Size(4f,4f)) }
            }
        }
    }
}
