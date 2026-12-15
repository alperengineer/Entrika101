package com.entrika101.presentation.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.entrika101.data.model.AnswerOption
import com.entrika101.presentation.theme.*

@Composable
fun AnswerButton(option: AnswerOption, accent: Color, click: () -> Unit) {
    Surface(onClick = click, shape = RoundedCornerShape(17.dp), color = Cream.copy(.065f),
        border = BorderStroke(1.dp, accent.copy(.26f))) {
        Row(Modifier.fillMaxWidth().heightIn(min = 68.dp).padding(horizontal = 15.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Box(Modifier.size(36.dp).background(accent.copy(.13f), CircleShape), contentAlignment = Alignment.Center) {
                Text(option.id, color = accent, fontWeight = FontWeight.Bold)
            }
            Text(option.text, Modifier.weight(1f), color = Cream, style = GameType.bodyLarge)
            Text("›", color = accent, fontSize = 22.sp)
        }
    }
}

@Composable
fun ActionButton(label: String, click: () -> Unit) {
    Button(onClick = click, modifier = Modifier.fillMaxWidth().heightIn(min = 58.dp),
        shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold)) {
        Text(label, Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text("→", fontSize = 22.sp)
    }
}
