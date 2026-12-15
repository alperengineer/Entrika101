package com.entrika101.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AnswerOption(val id: String, val text: String, val reaction: Reaction)
