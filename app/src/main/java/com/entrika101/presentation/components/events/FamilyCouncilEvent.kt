package com.entrika101.presentation.components.events

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun FamilyCouncilEvent(scene: Scene) {
    Eyebrow("Ünal ailesi   •   Tutanak 06")
    Heading(scene.title)
    HorizontalDivider(color = Gold.copy(.42f))
    Body(scene.context, Gold)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        for (name in listOf("Pembe", "Kıvılcım", "Nilay")) {
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(name.take(1), Modifier.background(Wine, androidx.compose.foundation.shape.CircleShape)
                    .padding(horizontal = 14.dp, vertical = 9.dp), color = Cream)
                Gap(4)
                Text(name, color = Muted, fontSize = 13.sp, textAlign = TextAlign.Center)
            }
        }
    }
    Body(scene.message, Cream)
    Text("KARAR YOK", Modifier.rotate(-5f).border(2.dp, Rose).padding(8.dp),
        color = Rose, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
}
