package com.entrika101.data.repository

import com.entrika101.data.model.*
import com.entrika101.domain.model.TrollEventType
import com.entrika101.media.MediaCatalog
import kotlinx.serialization.json.Json

data class GameData(
    val config: GameConfig,
    val questions: List<Question>,
    val events: Map<TrollEventType, EventContent>,
    val media: MediaCatalog
)

class QuestionRepository(private val read: (String) -> String, private val exists: (String) -> Boolean) {
    fun load(): GameData {
        val config = Json.decodeFromString<GameConfig>(read("game_config"))
        val questions = Json.decodeFromString<List<Question>>(read("questions"))
        val events = Json.decodeFromString<Map<TrollEventType, EventContent>>(read("events"))
        val assets = Json.decodeFromString<List<MediaAsset>>(read("media_catalog"))
        require(config.title == "Entrika 101" && config.rewardAlways)
        require(questions.map { it.id } == (1..10).toList())
        require(events.getValue(TrollEventType.BONUS).points == config.achievementBonus)
        require(events.getValue(TrollEventType.ADMIN_BONUS).points == config.adminBonus)
        for (q in questions) {
            require(q.options.map { it.id } == listOf("A", "B", "C", "D"))
            require(q.options.all { it.text.isNotBlank() && it.reaction.message.isNotBlank() })
            require(if (q.type == QuestionType.TROLL) q.correctAnswer == null
                else q.options.any { it.id == q.correctAnswer })
            require(q.events.distinct() == q.events && q.events.all { it in events })
        }
        return GameData(config, questions, events, MediaCatalog(assets, exists))
    }
}
