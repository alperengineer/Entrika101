package com.entrika101.media

import android.content.Context
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.entrika101.data.model.MediaAsset
import com.entrika101.data.model.AudioRole
import com.entrika101.domain.model.TrollEventType
import com.entrika101.presentation.state.GamePhase
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LifecycleResumeEffect
import coil.ImageLoader
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder

class MediaManager(context: Context) {
    private val audio = AudioManager(context)
    private val images = lazy {
        ImageLoader.Builder(context)
            .networkObserverEnabled(false)
            .diskCache(null)
            .components {
                if (Build.VERSION.SDK_INT >= 28) add(ImageDecoderDecoder.Factory())
                else add(GifDecoder.Factory())
            }.build()
    }
    val loader get() = images.value

    fun play(clip: MediaAsset) = audio.play(clip)
    fun stop() = audio.stop()
    fun dispose() {
        stop()
        if (images.isInitialized()) loader.shutdown()
    }
}

@Composable
fun rememberMediaManager(
    clip: MediaAsset?,
    paused: Boolean,
    phase: GamePhase,
    index: Int,
    event: TrollEventType?,
    replayCount: Int
): MediaManager {
    val context = LocalContext.current.applicationContext
    val manager = remember(context) { MediaManager(context) }
    DisposableEffect(manager) { onDispose { manager.dispose() } }
    // A cue plays once per scene, including when adjacent scenes share the same file.
    var played by rememberSaveable(phase, index, event, clip, replayCount) { mutableStateOf(false) }
    LifecycleResumeEffect(phase, index, event, clip, replayCount, paused, manager) {
        if (clip != null && !paused && (!played || clip.role == AudioRole.MUSIC)) {
            played = true
            manager.play(clip)
        }
        onPauseOrDispose { manager.stop() }
    }
    return manager
}
