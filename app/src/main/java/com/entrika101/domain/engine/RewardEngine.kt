package com.entrika101.domain.engine

object RewardEngine {
    fun rank(correct: Int) = when (correct) {
        4 -> "Entrika profesörü"
        3 -> "Aile meclisi başkanı"
        2 -> "Kulis muhabiri"
        1 -> "Gizli tanık"
        else -> "Sürpriz başrol"
    }
}
