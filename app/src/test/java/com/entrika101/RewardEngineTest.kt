package com.entrika101

import com.entrika101.domain.engine.*
import com.entrika101.domain.model.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test

class RewardEngineTest {
    @Test fun everyLastCompanionGetsAPersonalNoteAndGift() {
        for (companion in "ABCD") {
            val play = Play()
            val finale = play.play("AAAAAAAA" + companion + "A")
            val gift = play.engine.render(play.engine.reduce(finale, RevealReward))
            assertEquals(RewardReveal, gift.session.phase)
            assertTrue(gift.producerNote.contains(gift.config.playerName))
            assertTrue(gift.creditLines.contains(gift.config.adminName))
            assertTrue(gift.creditLines.contains(gift.config.playerName))
            assertTrue(gift.config.rewardAlways)
        }
    }

    @Test fun allGradedPathsReachTheSameGift() {
        val ranks = mutableSetOf<String>()
        for (mask in 0..15) {
            val play = Play()
            val answers = "BCDB".mapIndexed { i, c -> if ((mask and (1 shl i)) != 0) c else 'A' }
            val finale = play.play(answers.joinToString("") + "CCCCCC")
            ranks += play.engine.render(finale).rank
            assertEquals(Integer.bitCount(mask), finale.score.correct)
            assertEquals(RewardReveal, play.engine.reduce(finale, RevealReward).phase)
        }
        assertEquals(5, ranks.size)
    }
}
