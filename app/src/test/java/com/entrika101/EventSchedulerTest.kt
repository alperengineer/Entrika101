package com.entrika101

import com.entrika101.domain.engine.*
import com.entrika101.domain.model.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test

class EventSchedulerTest {
    @Test fun everyScreenshotSenderHasTheirOwnChatAndTheAdStillFollows() {
        val captions = mutableSetOf<String>()
        for (letter in "ABCD") {
            val play = Play()
            val state = play.play("AAAA" + letter)
            val news = play.scenes[2]
            val shared = news.chat.single { it.attachment }
            assertEquals(state.answers.getValue(5).option.text, shared.sender)
            captions += shared.text
            assertTrue(news.chat.any { it.sender == null && it.text.contains("ayrıldı") })
            assertTrue(news.chat.any { it.sender == null && it.text.contains("ekledi") })
            assertEquals(TrollEventType.AD_BREAK, play.scenes[3].type)
            assertEquals(5, state.index)
        }
        assertEquals(4, captions.size)
    }

    @Test fun commentaryUsesTheCurrentSessionAndConfiguredNames() {
        val tweets = mutableSetOf<String>()
        for (letter in "ABCD") {
            val p = Play()
            val end = p.play(letter.toString().repeat(10))
            tweets += p.scenes.first().posts.first()
            assertTrue(p.scenes.first().posts.last().contains(end.answers.getValue(1).option.text))
            assertTrue(p.scenes[9].context.contains(end.answers.getValue(9).option.text))
            assertTrue(p.scenes[8].context.contains(p.data.config.adminName))
            assertTrue(p.scenes[8].context.contains(p.data.config.playerName))
            val reaction = p.engine.render(end.copy(phase = Reaction))
            assertTrue(reaction.narration.contains(end.answers.getValue(1).option.text))
            assertFalse(reaction.creditLines.any { it.contains("{") })
        }
        assertEquals(4, tweets.size)
        val anonymous = Narrator(gameData().config.copy(playerName = "  ", adminName = ""))
        assertEquals("Başrol • Admin", anonymous.line("{player} • {admin}"))
    }

    @Test fun scenesFollowTheScriptWithOrWithoutSkipping() {
        for (skip in listOf(true, false)) {
            val play = Play()
            assertEquals(Finale, play.play("AAAAAAAAAA", skip).phase)
            assertEquals(TrollEventType.entries.toList(), play.scenes.map { it.type })
            assertEquals(listOf(0,0,1,1,2,1,3,1,1,1), play.data.questions.map { it.events.size })
            assertTrue(play.scenes[2].context.contains("Ferhunde"))
            assertTrue(play.scenes[4].context.contains("Pembe"))
        }
    }

    @Test fun personalAndArchiveBranchesUseTheRightChoice() {
        for (letter in "ABCD") {
            val p = Play()
            p.play(letter.toString().repeat(10))
            val archive = p.data.events.getValue(TrollEventType.CALLBACK)
            val personal = p.data.events.getValue(TrollEventType.PERSONAL_CALLBACK)
            assertEquals(if (letter == 'A') archive.ifQ5A else archive.default, p.scenes[5].message)
            assertEquals(if (letter == 'D') personal.ifQ9D else personal.default, p.scenes[9].message)
        }
    }
}
