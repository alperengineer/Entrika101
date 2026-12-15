package com.entrika101.presentation.components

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
import kotlin.random.Random

@Composable
fun Bosphorus() {
    val glow by shimmer()
    Canvas(Modifier.widthIn(max = 430.dp).fillMaxWidth().aspectRatio(1.97f)) {
        scale(size.width / 360f, pivot = Offset.Zero) {
            val stars = Random(101)
            val moon = Offset(227f, 65f)
            drawCircle(Brush.radialGradient(listOf(Gold.copy(.32f), Color.Transparent), moon, 100f), 100f, moon)
            repeat(65) {
                val x = stars.nextFloat() * 360
                val y = stars.nextFloat() * 104
                drawCircle(Gold.copy(.18f + .55f * if (it % 2 == 0) glow else 1f-glow),
                    stars.nextFloat() * 1.15f, Offset(x,y))
            }
            drawCircle(Brush.verticalGradient(listOf(Color(0xffffedbb), Gold), 30f, 99f), 32f, moon)
            drawCircle(Gold.copy(.45f), 37f, moon, style = Stroke(.65f))
            val horizon = Color(0xff362332)
            fun rectangle(x: Float, y: Float, w: Float, h: Float, c: Color = Plum) =
                drawRect(c, Offset(x,y), Size(w,h))
            repeat(60) {
                val h = stars.nextInt(7,28).toFloat()
                rectangle(it*6f, 133f-h, 6f, h, horizon)
                rectangle(it*6f+2, 136f-h, 1.5f, 2f, Gold.copy(.45f))
            }
            // Suspension cables and light strings
            for (x in listOf(135f, 285f)) {
                rectangle(x-2,72f,4f,64f, Wine)
                rectangle(x-3,71f,6f,2f,Gold)
            }
            for (i in 0..360 step 3) {
                val t = (i-135f)/150f
                val y = when {
                    i < 135 -> 73f+(135-i)*.33f
                    i > 285 -> 73f+(i-285)*.47f
                    else -> 73f + 108*t*(1-t)
                }
                drawCircle(Gold, .8f, Offset(i.toFloat(),y))
                if (i%6==0) rectangle(i.toFloat(),y,.6f,111f-y,Gold.copy(.6f))
            }
            rectangle(0f,110f,360f,4f)
            rectangle(0f,110f,360f,.8f,Gold)
            // A waterfront tower with a conical roof
            rectangle(60f,73f,27f,63f, horizon)
            rectangle(55f,79f,37f,6f, Wine)
            rectangle(57f,75f,33f,2f,Gold)
            rectangle(73f,26f,1f,23f, Gold)
            drawPath(Path().apply {
                moveTo(53f,71f)
                lineTo(73.5f,35f)
                lineTo(94f,71f)
                close()
            }, Brush.horizontalGradient(listOf(Wine, horizon), 53f, 94f))
            rectangle(58f,70f,31f,5f)
            repeat(5) { rectangle(62f+it*5f,89f,2f,6f,Gold) }
            repeat(36) {
                val h = stars.nextInt(3,18).toFloat()
                rectangle(it*10f,137f-h,11f,h)
                rectangle(it*10f+3,139f-h,2f,2f,Gold.copy(.7f))
            }
            rectangle(0f,135f,360f,47f)
            repeat(105) {
                val width = stars.nextFloat()*18f
                val x = stars.nextFloat()*350
                val y = stars.nextFloat()*36f
                val alpha = if (x in 194f..246f) .85f else .22f
                rectangle(x.coerceAtMost(360f-width),136f+y,width*(.75f+.25f*glow),.85f,
                    Gold.copy(alpha*(1f-y/36f)))
            }
            drawRect(Brush.horizontalGradient(0f to Plum, .18f to Color.Transparent,
                .82f to Color.Transparent, 1f to Plum, endX = 360f), size = Size(360f,183f))
        }
    }
}
