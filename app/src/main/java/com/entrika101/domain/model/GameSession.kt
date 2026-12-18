package com.entrika101.domain.model

import com.entrika101.presentation.state.GamePhase

data class GameSession(
    val sound: Boolean,
    val phase: GamePhase = GamePhase.Welcome,
    val index: Int = 0,
    val replayCount: Int = 0,
    val answers: Map<Int, AnswerResult> = emptyMap(),
    val score: GameScore = GameScore(),
    val queue: List<TrollEventType> = emptyList(),
    val scene: Scene? = null
)
