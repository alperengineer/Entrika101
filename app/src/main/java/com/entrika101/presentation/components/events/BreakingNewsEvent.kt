package com.entrika101.presentation.components.events

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun BreakingNewsEvent(scene: Scene) {
    Row(Modifier.fillMaxWidth().background(Wine).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Text(scene.title, Modifier.weight(1f), color = Cream, fontWeight = FontWeight.Black)
        Text("● CANLI", color = Cream, fontWeight = FontWeight.Bold)
    }
    FamilyChat(scene)
    if (scene.chat.isEmpty()) {
        Heading(scene.context)
        Body(scene.message, Cream)
    }
    Box(Modifier.fillMaxWidth().background(Gold).padding(vertical = 8.dp)) {
        Text("   SON DAKİKA   ◆   " + scene.message + "   ◆   " + scene.context,
            Modifier.basicMarquee(iterations = Int.MAX_VALUE, initialDelayMillis = 0, velocity = 52.dp),
            color = Plum, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}
