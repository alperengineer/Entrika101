package com.entrika101.domain.engine

import com.entrika101.data.repository.GameData
import com.entrika101.domain.model.*
import com.entrika101.domain.model.TrollEventType.*

class TrollEngine(private val data: GameData) {
    private val narrator = Narrator(data.config)

    fun play(type: TrollEventType, answers: Map<Int, AnswerResult>): Scene {
        val content = data.events.getValue(type)
        val base = Scene(type, content.title, content.message, narrator.line(content.context, answers))
        val config = data.config
        return when (type) {
            TWITTER -> {
                val comment = content.variants[answers.getValue(3).option.id]
                base.copy(posts = listOfNotNull(comment) + content.posts.map { narrator.line(it, answers) })
            }
            VAR -> if (answers.getValue(4).correct == true)
                base.copy(message = content.correct)
            else base.copy(message = content.wrong, bonus = config.varWrongBonus)
            BREAKING_NEWS -> {
                val selected = answers.getValue(5).option
                base.copy(
                    context = "Ekran görüntüsünü paylaşan kişi: " + selected.text,
                    chatTitle = content.chatTitle,
                    chat = content.chat.map { line ->
                        if (line.attachment) line.copy(
                            sender = selected.text,
                            text = content.variants[selected.id] ?: line.text
                        ) else line
                    }
                )
            }
            AD_BREAK -> base.copy(skipLabel = content.skipLabel)
            FAMILY_COUNCIL -> base.copy(context = "Gündem önerisi: " + answers.getValue(6).option.text)
            CALLBACK -> {
                val old = answers.getValue(5).option
                base.copy(context = "Bölüm 05  /  " + old.text,
                    message = if (old.id == "A") content.ifQ5A else content.default)
            }
            ACHIEVEMENT -> base.copy(context = narrator.player)
            BONUS -> base.copy(bonus = config.achievementBonus)
            ADMIN_BONUS -> base.copy(bonus = config.adminBonus)
            PERSONAL_CALLBACK -> base.copy(message =
                if (answers.getValue(9).option.id == "D") content.ifQ9D else content.default)
            SCRIPT_OVERRIDE -> base
        }
    }
}
