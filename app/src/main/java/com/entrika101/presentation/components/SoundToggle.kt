package com.entrika101.presentation.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.*
import com.entrika101.presentation.theme.*

@Composable
fun SoundToggle(enabled: Boolean, toggle: () -> Unit) {
    IconToggleButton(checked = enabled, onCheckedChange = { toggle() },
        modifier = Modifier.semantics { contentDescription = if (enabled) "Sesi kapat" else "Sesi aç" }) {
        Canvas(Modifier.size(23.dp)) {
            val unit = size.width / 24f
            val speaker = Path().apply {
                moveTo(1*unit, 9*unit)
                lineTo(6*unit, 9*unit)
                lineTo(12*unit, 4*unit)
                lineTo(12*unit, 20*unit)
                lineTo(6*unit, 15*unit)
                lineTo(unit, 15*unit)
                close()
            }
            drawPath(speaker, Gold)
            fun line(x: Int, y: Int, x2: Int, y2: Int) = drawLine(Gold,
                Offset(x*unit, y*unit), Offset(x2*unit, y2*unit), 2*unit, StrokeCap.Round)
            if (enabled) {
                line(16, 9, 16, 15)
                line(21, 6, 21, 18)
            } else {
                line(16, 9, 22, 15)
                line(16, 15, 22, 9)
            }
        }
    }
}
