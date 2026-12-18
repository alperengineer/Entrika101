package com.entrika101.presentation.components.events

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.entrika101.domain.model.ChatLine
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.theme.*
import kotlinx.coroutines.delay

private val Mint = Color(0xFF91E8C5)

@Composable
fun FamilyChat(scene: Scene) {
    val lines = scene.chat
    if (lines.isEmpty()) return
    var visible by rememberSaveable { mutableIntStateOf(1) }
    val owner = LocalLifecycleOwner.current
    val next = lines.getOrNull(visible)
    LaunchedEffect(owner, visible) {
        if (next != null) {
            owner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                delay(if (next.sender == null) 800L else 1450L)
                if (visible < lines.size) visible++
            }
        }
    }
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Color(0xFF101E20))) {
        Row(Modifier.fillMaxWidth().background(Color(0xFF154941)).padding(12.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(38.dp).background(Mint, CircleShape), contentAlignment = Alignment.Center) {
                Text("TA", fontWeight = FontWeight.Bold, color = Plum)
            }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(scene.chatTitle, color = Cream, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Kurgusal WhatsApp sohbeti", color = Mint, fontSize = 12.sp)
            }
        }
        val scroll = rememberScrollState()
        LaunchedEffect(scroll.maxValue) {
            if (scroll.maxValue != Int.MAX_VALUE) scroll.animateScrollTo(scroll.maxValue, tween(230))
        }
        Column(Modifier.fillMaxWidth().height(255.dp).verticalScroll(scroll).padding(9.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)) {
            lines.take(visible).forEach { line ->
                if (line.sender == null) {
                    Text(line.text, Modifier.fillMaxWidth().padding(vertical = 3.dp),
                        color = Muted, fontSize = 13.sp, textAlign = TextAlign.Center)
                } else ChatBubble(line)
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp).heightIn(min = 48.dp),
            verticalAlignment = Alignment.CenterVertically) {
            val status = next?.sender?.let { "$it yazıyor…" } ?: if (next == null) "Sohbet sona erdi" else "Tekin Ailesi"
            Text(status, Modifier.weight(1f), color = Mint, fontSize = 13.sp)
            if (next != null) {
                TextButton(onClick = { visible = lines.size }) { Text("Tümünü göster", color = Gold) }
            }
        }
    }
}

@Composable
private fun ColumnScope.ChatBubble(line: ChatLine) {
    val appear = remember { Animatable(0f) }
    LaunchedEffect(Unit) { appear.animateTo(1f, tween(240)) }
    val attachment = line.attachment
    val corners = if (attachment) RoundedCornerShape(13.dp, 2.dp, 13.dp, 13.dp)
        else RoundedCornerShape(2.dp, 13.dp, 13.dp, 13.dp)
    Column(Modifier.align(if (attachment) Alignment.End else Alignment.Start)
        .widthIn(max = 290.dp).graphicsLayer {
            alpha = appear.value
            translationY = 6.dp.toPx() * (1 - appear.value)
        }.background(if (attachment) Color(0xFF16584B) else Color(0xFF263638), corners)
        .padding(horizontal = 11.dp, vertical = 7.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(line.sender.orEmpty(), Modifier.weight(1f, fill = false), fontSize = 13.sp,
                color = if (attachment) Gold else Mint, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(10.dp))
            Text(line.time, color = Muted, fontSize = 11.sp)
        }
        if (attachment) {
            Text(line.attachmentLabel, Modifier.padding(vertical = 4.dp).background(Plum.copy(.35f),
                RoundedCornerShape(6.dp)).padding(7.dp), color = Cream, fontSize = 13.sp)
        }
        Text(line.text, color = Cream, fontSize = 15.sp, lineHeight = 20.sp)
    }
}
