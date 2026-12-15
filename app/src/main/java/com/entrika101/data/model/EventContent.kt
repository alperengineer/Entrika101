package com.entrika101.data.model

import kotlinx.serialization.Serializable

@Serializable
data class EventContent(
    val title: String = "",
    val variants: Map<String, String> = emptyMap(),
    val context: String = "",
    val message: String = "",
    val posts: List<String> = emptyList(),
    val correct: String = "",
    val wrong: String = "",
    val skipLabel: String = "",
    val ifQ5A: String = "",
    val ifQ9D: String = "",
    val default: String = "",
    val points: Int? = null,
    val optionalAudioId: String? = null
)
