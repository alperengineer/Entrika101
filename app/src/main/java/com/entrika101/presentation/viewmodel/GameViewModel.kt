package com.entrika101.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.entrika101.data.local.AssetDataSource
import com.entrika101.data.repository.QuestionRepository
import com.entrika101.domain.engine.GameEngine
import com.entrika101.presentation.state.GameAction
import com.entrika101.presentation.state.GameUiState
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class GameViewModel(app: Application) : AndroidViewModel(app) {
    private lateinit var engine: GameEngine
    private val mutable = MutableStateFlow<GameUiState>(GameUiState.Loading)
    val state = mutable.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                engine = withContext(Dispatchers.IO) {
                    val assets = AssetDataSource(app.assets)
                    GameEngine(QuestionRepository(assets::read, assets::exists).load())
                }
                mutable.value = engine.render(engine.initial())
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutable.value = GameUiState.Error
            }
        }
    }

    fun dispatch(from: GameUiState.Ready, action: GameAction) {
        // Reject callbacks from a screen that has already advanced.
        if (mutable.value !== from) return
        val next = engine.reduce(from.session, action)
        if (next !== from.session) mutable.value = engine.render(next, action)
    }
}
