package com.entrika101.presentation.state

sealed interface GameAction {
    data object Start : GameAction
    data class SelectOption(val id: String) : GameAction
    data object Continue : GameAction
    data object SkipEvent : GameAction
    data object RevealReward : GameAction
    data object Finish : GameAction
    data object Restart : GameAction
    data object ReplayQuote : GameAction
    data object ToggleSound : GameAction
}
