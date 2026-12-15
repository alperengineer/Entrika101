package com.entrika101.domain.model

data class GameScore(val correct: Int = 0, val points: Int = 0, val bonus: Int = 0) {
    val total get() = points + bonus
}
