package com.entrika101.presentation.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import coil.compose.SubcomposeAsyncImage
import com.entrika101.domain.model.AnswerResult
import com.entrika101.media.MediaManager
import com.entrika101.presentation.animation.shimmer
import com.entrika101.presentation.theme.*

@Composable
fun ReactionMedia(answer: AnswerResult, media: MediaManager) {
    val gif = answer.gif
    if (gif == null) Seal(answer.character.take(1))
    else SubcomposeAsyncImage(model = "file:///android_asset/$gif", imageLoader = media.loader,
        contentDescription = answer.character, modifier = Modifier.fillMaxWidth().height(180.dp)
            .clip(RoundedCornerShape(15.dp)), contentScale = ContentScale.Fit,
        loading = { Seal(answer.character.take(1)) }, error = { Seal(answer.character.take(1)) })
    Eyebrow("Anlatıcı  •  " + answer.character)
}

@Composable
fun Seal(letter: String) {
    val pulse by shimmer()
    Box(Modifier.size(104.dp), contentAlignment = Alignment.Center) {
        Box(Modifier.size(94.dp).graphicsLayer {
            scaleX = 1f + pulse * .08f
            scaleY = scaleX
        }.border(1.dp, Gold.copy(.45f), CircleShape))
        Box(Modifier.size(84.dp).background(Brush.linearGradient(listOf(Wine, Plum)), CircleShape)
            .border(1.dp, Gold, CircleShape), contentAlignment = Alignment.Center) {
            Text(letter, fontFamily = FontFamily.Serif, fontStyle = FontStyle.Italic,
                fontSize = 42.sp, color = Gold)
        }
    }
}
