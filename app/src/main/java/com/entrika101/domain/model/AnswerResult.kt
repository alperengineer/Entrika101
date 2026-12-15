package com.entrika101.domain.model

import com.entrika101.data.model.AnswerOption

data class AnswerResult(
    val option: AnswerOption,
    val correct: Boolean?,
    val solution: String?,
    val character: String,
    val gif: String?
)
