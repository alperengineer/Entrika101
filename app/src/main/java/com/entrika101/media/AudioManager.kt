package com.entrika101.media

import android.content.Context
import android.util.Log
import com.entrika101.data.model.MediaAsset
import com.entrika101.data.model.AudioRole
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer

internal class AudioManager(private val context: Context) {
    private var player: ExoPlayer? = null

    fun play(asset: MediaAsset) {
        stop()
        try {
            val attributes = AudioAttributes.Builder().setUsage(C.USAGE_GAME)
                .setContentType(when (asset.role) {
                    AudioRole.SPEECH -> C.AUDIO_CONTENT_TYPE_SPEECH
                    AudioRole.MUSIC -> C.AUDIO_CONTENT_TYPE_MUSIC
                    AudioRole.EFFECT -> C.AUDIO_CONTENT_TYPE_SONIFICATION
                }).build()
            val range = MediaItem.ClippingConfiguration.Builder().setStartPositionMs(asset.startMs)
            asset.endMs?.let { range.setEndPositionMs(it) }
            val item = MediaItem.Builder().setUri("asset:///${asset.localPath}")
                .setClippingConfiguration(range.build()).build()
            val clip = ExoPlayer.Builder(context).build()
            player = clip
            clip.setAudioAttributes(attributes, true)
            clip.volume = asset.volume.coerceIn(0f, 1f)
            clip.addListener(object : Player.Listener {
                override fun onPlayerError(error: PlaybackException) {
                    Log.w("EntrikaAudio", "Ses oynatılamadı: ${asset.id}", error)
                    if (player === clip) stop()
                }
                override fun onPlaybackStateChanged(playbackState: Int) {
                    if (playbackState == Player.STATE_ENDED && player === clip) stop()
                }
            })
            clip.setMediaItem(item)
            clip.prepare()
            clip.play()
        } catch (error: RuntimeException) {
            Log.w("EntrikaAudio", "Ses başlatılamadı: ${asset.id}", error)
            stop()
        }
    }

    fun stop() {
        val old = player
        player = null
        old?.release()
    }
}
