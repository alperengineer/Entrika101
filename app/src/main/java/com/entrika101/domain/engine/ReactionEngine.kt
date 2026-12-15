package com.entrika101.domain.engine

import com.entrika101.data.model.*
import com.entrika101.domain.model.AnswerResult
import com.entrika101.media.MediaCatalog

class ReactionEngine(private val media: MediaCatalog) {
    fun resolve(q: Question, choice: AnswerOption, lastGif: String?): AnswerResult {
        val id = choice.reaction.mediaId
        val name = when (id.substringBefore('_')) {
            "ferhunde" -> "Ferhunde"
            "hayriye" -> "Hayriye Hanım"
            "ali" -> "Ali Rıza Bey"
            "fikret" -> "Fikret ve Cevriye"
            "nursema" -> "Nursema"
            "nilay" -> "Nilay"
            "omer" -> "Ömer"
            "pembe" -> "Pembe ve Görkem"
            else -> "Anlatıcı"
        }
        val solution = q.options.find { it.id == q.correctAnswer }
        return AnswerResult(choice, solution?.let { it.id == choice.id }, solution?.text, name,
            media.path(id, MediaType.GIF)?.takeUnless { it == lastGif })
    }
}
