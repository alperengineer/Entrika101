package com.entrika101

import com.entrika101.domain.engine.*
import com.entrika101.domain.model.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test

class ScoreEngineTest {
    @Test fun correctWrongAndMixedScores() {
        assertEquals(GameScore(4,40,65), Play().play("BCDBAAAAAA").score)
        assertEquals(GameScore(0,0,70), Play().play("AAAAAAAAAA").score)
        assertEquals(GameScore(2,20,70), Play().play("BCACDADCBA", false).score)
        assertEquals(5, Play().play("AAAA").score.bonus)
        assertEquals(20, Play().play("AAAAAAA").score.bonus)
        assertEquals(70, Play().play("AAAAAAAA").score.bonus)
    }
}
