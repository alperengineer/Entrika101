package com.entrika101.data.model

import kotlinx.serialization.Serializable

@Serializable
data class MediaAsset(
    val id: String,
    val type: MediaType,
    val localPath: String,
    val sourcePage: String? = null,
    val verifiedLocal: Boolean,
    val volume: Float = 1f,
    val startMs: Long = 0,
    val endMs: Long? = null,
    val role: AudioRole = AudioRole.EFFECT
)

@Serializable
enum class AudioRole { SPEECH, MUSIC, EFFECT }

@Serializable
enum class MediaType { GIF, AUDIO }
