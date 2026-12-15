package com.entrika101.presentation.components.events

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import com.entrika101.domain.model.Scene
import com.entrika101.presentation.components.*
import com.entrika101.presentation.theme.*

@Composable
fun TwitterEvent(scene: Scene) {
    Eyebrow("Twitter  •  Kurgusal parodi", Rose)
    Heading(scene.title)
    scene.posts.forEach { post ->
        Column(Modifier.fillMaxWidth().background(Plum.copy(.55f), RoundedCornerShape(14.dp)).padding(14.dp)) {
            Text(post.substringBefore(":"), color = Gold, fontWeight = FontWeight.Bold)
            Gap(4)
            Text(post.substringAfter(": "), color = Cream)
        }
    }
}
