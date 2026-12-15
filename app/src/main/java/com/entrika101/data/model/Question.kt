package com.entrika101.data.model

import com.entrika101.domain.model.TrollEventType
import kotlinx.serialization.Serializable

@Serializable
data class Question(
    val id: Int,
    val series: Series,
    val type: QuestionType,
    val question: String,
    val correctAnswer: String?,
    val options: List<AnswerOption>,
    val events: List<TrollEventType>,
    val optionalAudioId: String? = null,
    val sourceNote: String? = null,
    val sourcePage: String? = null
)

@Serializable
enum class Series(val label: String) {
    YAPRAK_DOKUMU("Yaprak Dökümü"), KIZILCIK_SERBETI("Kızılcık Şerbeti")
}

@Serializable
enum class QuestionType { FACT, QUOTE, TROLL }
