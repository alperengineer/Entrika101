package com.entrika101.presentation.animation

import androidx.compose.animation.core.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.entrika101.presentation.theme.*
import kotlin.math.*
import kotlin.random.Random
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun Modifier.enterScene(): Modifier {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(progress) { progress.animateTo(1f, tween(440, easing = FastOutSlowInEasing)) }
    return graphicsLayer {
        alpha = .18f + .82f * progress.value
        scaleX = .977f + .023f * progress.value
        scaleY = scaleX
        translationY = (1f - progress.value) * 14f * density
    }
}

@Composable
fun shimmer() = rememberInfiniteTransition(label = "Işık").animateFloat(
    initialValue = 0f, targetValue = 1f,
    animationSpec = infiniteRepeatable(tween(2400), RepeatMode.Reverse),
    label = "Parıltı"
)

@Composable
fun Modifier.titleReveal(): Modifier {
    val time = remember { Animatable(0f) }
    LaunchedEffect(Unit) { time.animateTo(1f, tween(1200, easing = FastOutSlowInEasing)) }
    return graphicsLayer {
        scaleX = 1.15f - time.value * .15f
        scaleY = scaleX
        alpha = .2f + .8f * time.value
    }
}

@Composable
fun Modifier.openCurtains(): Modifier {
    val opening = remember { Animatable(0f) }
    LaunchedEffect(Unit) { opening.animateTo(1f, tween(1350)) }
    return drawWithContent {
        drawContent()
        val width = size.width * .5f * (1f - opening.value)
        if (width < 1f) return@drawWithContent
        for (left in listOf(true, false)) {
            val x = if (left) 0f else size.width - width
            val edge = if (left) width else x
            val velvet = Brush.horizontalGradient(listOf(Plum, Wine, Plum, Wine, Plum), x, x + width)
            drawRect(velvet, Offset(x, 0f), Size(width, size.height))
            drawLine(Gold, Offset(edge, 0f), Offset(edge, size.height), 1.dp.toPx())
        }
    }
}

@Composable
fun Modifier.verdict(correct: Boolean?): Modifier {
    if (correct == null) return this
    if (correct) return celebrate(confetti = false)
    val shake = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        shake.animateTo(1f, tween(330, easing = LinearEasing))
    }
    return graphicsLayer {
        val t = shake.value
        translationX = sin(t * 6 * PI).toFloat() * (1f - t) * 10.dp.toPx()
    }
}

private data class Particle(val x: Float, val y: Float, val drift: Float, val delay: Float)

@Composable
fun Modifier.celebrate(confetti: Boolean = true): Modifier {
    val time = remember { Animatable(0f) }
    val particles = remember(confetti) {
        val random = Random(101)
        List(if (confetti) 86 else 30) {
            Particle(random.nextFloat(), random.nextFloat(), random.nextFloat() - .5f,
                random.nextFloat() * .25f)
        }
    }
    LaunchedEffect(Unit) { time.animateTo(1f, tween(if (confetti) 2600 else 1450, easing = LinearEasing)) }
    return drawWithContent {
        drawContent()
        if (time.value == 1f) return@drawWithContent
        particles.forEachIndexed { i, particle ->
            val t = (time.value - particle.delay) / .75f
            if (t !in 0f..1f) return@forEachIndexed
            val pulse = sin(t * PI).toFloat()
            if (confetti) {
                val x = size.width * (.5f + (particle.x - .5f) * 1.4f * t) +
                    12.dp.toPx() * sin(11f * t + i)
                val y = size.height * (.24f - (1f + particle.y) * t + 2.65f * t * t)
                val point = Offset(x, y)
                val color = when (i % 4) { 
                    0 -> Rose
                    1 -> Sage
                    2 -> Gold
                    else -> Cream
                }
                rotate(i * 29f + 720f * t, point) {
                    drawRect(color.copy(alpha = pulse), point,
                        Size((2f + 4f * abs(cos(t * 16f + i))).dp.toPx(), 10.dp.toPx()))
                }
            } else {
                val p = Offset(size.width * particle.x, size.height * particle.y - t * 48.dp.toPx())
                val r = (6f + 6f * particle.drift).dp.toPx() * pulse
                drawCircle(Gold.copy(.17f * pulse), r * 1.5f, p)
                drawLine(Gold.copy(pulse), p - Offset(r, 0f), p + Offset(r, 0f), 1.5.dp.toPx())
                drawLine(Cream.copy(pulse), p - Offset(0f, r), p + Offset(0f, r), 1.5.dp.toPx())
            }
        }
    }
}
