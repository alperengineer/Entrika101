package com.entrika101.presentation.state

import com.entrika101.data.model.GameConfig
import com.entrika101.data.model.MediaAsset
import com.entrika101.data.model.Question
import com.entrika101.domain.model.GameSession

sealed interface GameUiState {
    data object Loading : GameUiState
    data object Error : GameUiState
    data class Ready(
        val config: GameConfig,
        val session: GameSession,
        val question: Question,
        val count: Int,
        val graded: Int,
        val rank: String,
        val audio: MediaAsset?,
        val hasQuote: Boolean,
        val narration: String,
        val producerNote: String,
        val creditLines: List<String>
    ) : GameUiState {
        val result get() = session.answers[question.id]
    }
}
