package com.entrika101.domain.engine

import com.entrika101.data.model.GameConfig
import com.entrika101.domain.model.GameScore

class ScoreEngine(private val config: GameConfig) {
    fun answer(score: GameScore, correct: Boolean?) = if (correct == true)
        score.copy(correct = score.correct + 1, points = score.points + config.factPoints)
    else score

    fun bonus(score: GameScore, amount: Int) = score.copy(bonus = score.bonus + amount)
}
