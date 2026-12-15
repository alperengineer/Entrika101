package com.entrika101.domain.engine

import com.entrika101.data.model.GameConfig
import com.entrika101.domain.model.AnswerResult

class Narrator(config: GameConfig) {
    val player = config.playerName.trim().ifBlank { "Başrol" }
    val admin = config.adminName.trim().ifBlank { "Admin" }
    private val token = Regex("""\{(player|admin|q[0-9]+)\}""")

    fun line(template: String, answers: Map<Int, AnswerResult> = emptyMap()): String =
        token.replace(template) { match ->
            when (val name = match.groupValues[1]) {
                "player" -> player
                "admin" -> admin
                else -> answers[name.drop(1).toInt()]?.option?.text.orEmpty()
            }
        }
}
