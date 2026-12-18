package com.entrika101.domain.engine

import com.entrika101.data.model.AudioRole
import com.entrika101.data.model.MediaAsset
import com.entrika101.data.repository.GameData
import com.entrika101.domain.model.GameSession
import com.entrika101.domain.model.TrollEventType
import com.entrika101.presentation.state.GameAction
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import com.entrika101.presentation.state.GameUiState

class GameEngine(private val data: GameData) {
    private val reactions = ReactionEngine(data.media)
    private val trolls = TrollEngine(data)
    private val narrator = Narrator(data.config)
    private val scores = ScoreEngine(data.config)

    fun initial() = GameSession(sound = data.config.soundEnabledByDefault)

    fun render(s: GameSession, action: GameAction? = null): GameUiState.Ready {
        val q = data.questions[s.index]
        return GameUiState.Ready(data.config, s, q, data.questions.size,
            data.questions.count { it.correctAnswer != null }, RewardEngine.rank(s.score.correct),
            audioFor(s, action),
            hasQuote = hasQuote(s),
            narration = if (s.phase == Reaction) narrator.line(data.config.narrator[q.id.toString()].orEmpty(), s.answers) else "",
            producerNote = narrator.line(data.config.producerNote),
            creditLines = data.config.creditLines.map { narrator.line(it) }
        )
    }

    private fun hasQuote(s: GameSession): Boolean =
        s.phase == Question &&
            data.media.audio(data.questions[s.index].optionalAudioId)?.role == AudioRole.SPEECH

    private fun audioFor(s: GameSession, action: GameAction?): MediaAsset? {
        if (!s.sound) return null
        val question = data.questions[s.index]
        val media = data.media
        // Only one local clip is ever handed to the player. Dialogue takes precedence.
        val id = when (s.phase) {
            Question -> question.optionalAudioId ?: "suspense"
            Reaction -> when (s.answers.getValue(question.id).correct) {
                true -> "correct"
                false -> "incorrect"
                null -> "vine_boom"
            }
            Event -> {
                val type = requireNotNull(s.scene).type
                val preferred = when (type) {
                    TrollEventType.BREAKING_NEWS -> "breaking_news"
                    TrollEventType.ACHIEVEMENT -> "applause"
                    TrollEventType.FAMILY_COUNCIL -> "dramatic"
                    else -> null
                }
                media.audio(preferred)?.id ?: data.events.getValue(type).optionalAudioId
            }
            Finale -> media.audio("heartbeat")?.id ?: "tv_static"
            RewardReveal -> media.audio("romantic")?.id ?: "tada"
            Welcome -> "intro"
            Credits -> "credits"
        }
        // Give immediate feedback when unmuting a scene with no available audio.
        return data.media.audio(id) ?: if (action == ToggleSound) data.media.audio("notification") else null
    }

    fun reduce(s: GameSession, action: GameAction): GameSession {
        if (action == ToggleSound) return s.copy(sound = !s.sound)
        return when (s.phase) {
            Welcome -> if (action == Start) s.copy(phase = Question) else s
            Question -> when {
                action is SelectOption -> select(s, action.id)
                action == ReplayQuote && s.sound && hasQuote(s) -> s.copy(replayCount = s.replayCount + 1)
                else -> s
            }
            Reaction -> if (action == Continue) advance(s) else s
            Event -> if (action == Continue || action == SkipEvent) advance(s) else s
            Finale -> if (action == RevealReward) s.copy(phase = RewardReveal) else s
            RewardReveal -> if (action == Finish) s.copy(phase = Credits) else s
            Credits -> if (action == Restart) initial() else s
        }
    }

    private fun select(s: GameSession, id: String): GameSession {
        val q = data.questions[s.index]
        val option = q.options.find { it.id == id } ?: return s
        val result = reactions.resolve(q, option, s.answers[q.id - 1]?.gif)
        return s.copy(phase = Reaction, replayCount = 0, answers = s.answers + (q.id to result),
            score = scores.answer(s.score, result.correct), queue = EventScheduler.schedule(q))
    }

    // Consume the event and credit its bonus together, even if the player skips it.
    private fun advance(s: GameSession): GameSession {
        val next = s.queue.firstOrNull()
        if (next != null) {
            val scene = trolls.play(next, s.answers)
            return s.copy(phase = Event, scene = scene, queue = s.queue.drop(1),
                score = scores.bonus(s.score, scene.bonus))
        }
        return if (s.index == data.questions.lastIndex) s.copy(phase = Finale, scene = null)
        else s.copy(phase = Question, index = s.index + 1, scene = null)
    }
}
