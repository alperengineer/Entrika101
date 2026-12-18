package com.entrika101

import com.entrika101.data.repository.QuestionRepository
import com.entrika101.domain.engine.GameEngine
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class GameAudioTest {
    private val assets = File("src/main/assets")
    private val originalEffects = setOf("correct", "incorrect", "vine_boom", "notification", "var_whistle",
        "tv_static", "cash_register", "tada", "error")
    private val engine = GameEngine(QuestionRepository(
        { assets.resolve("data/$it.json").readText() },
        { it.substringAfter('/').substringBefore('.') in originalEffects }
    ).load())

    @Test fun originalEffectsStillWorkWithoutMusicOrVoice() {
        val toggle = engine.reduce(engine.initial(), ToggleSound)
        assertEquals("notification", engine.render(toggle, ToggleSound).audio?.id)
        var session = engine.reduce(toggle, Start)
        val played = mutableSetOf<String>()
        val choices = "BAAAAAAAAA"
        for (choice in choices) {
            val question = engine.render(session).question
            assertEquals(Question, session.phase)
            session = engine.reduce(session, SelectOption(choice.toString()))
            val effect = requireNotNull(engine.render(session).audio)
            val expected = when (question.id) {
                1 -> "correct"
                in 2..4 -> "incorrect"
                else -> "vine_boom"
            }
            assertEquals(expected, effect.id)
            played += effect.id
            session = engine.reduce(session, Continue)
            while (session.phase == Event) {
                val eventEffect = requireNotNull(engine.render(session).audio)
                played += eventEffect.id
                assertEquals("audio/${eventEffect.id}.mp3", eventEffect.localPath)
                session = engine.reduce(session, SkipEvent)
            }
        }
        assertEquals("tv_static", engine.render(session).audio?.id)
        val reward = engine.reduce(session, RevealReward)
        assertEquals("tada", engine.render(reward).audio?.id)
        assertNull(engine.render(engine.reduce(reward, Finish)).audio)
        assertEquals(setOf("correct", "incorrect", "vine_boom", "notification", "var_whistle",
            "tv_static", "cash_register", "tada", "error"), played)
    }

    @Test fun togglingSoundDoesNotChangeTheScoreOrAdvanceTheScene() {
        val first = engine.reduce(engine.initial(), Start)
        val muted = engine.reduce(first, SelectOption("B"))
        assertNull(engine.render(muted).audio)
        val audible = engine.reduce(muted, ToggleSound)
        assertEquals("correct", engine.render(audible, ToggleSound).audio?.id)
        assertEquals(muted, engine.reduce(audible, ToggleSound))
        assertNull(engine.render(engine.reduce(audible, Continue)).audio)
    }

    @Test fun speechOverridesMusicAndEachFinalScreenOwnsItsTrack() {
        val full = GameEngine(gameData(true))
        var s = full.reduce(full.initial(), ToggleSound)
        assertEquals("intro", full.render(s).audio?.id)
        s = full.reduce(s, Start)
        val lines = mapOf(2 to "ali_replik", 5 to "cevriye_replik", 7 to "ferhunde_replik", 8 to "fatih_replik")
        for (episode in 1..10) {
            assertEquals(lines[episode] ?: "suspense", full.render(s).audio?.id)
            s = full.reduce(s, SelectOption("A"))
            do { s = full.reduce(s, Continue) } while (s.phase == Event)
        }
        assertEquals("heartbeat", full.render(s).audio?.id)
        s = full.reduce(s, RevealReward)
        assertEquals("romantic", full.render(s).audio?.id)
        assertEquals("credits", full.render(full.reduce(s, Finish)).audio?.id)
    }

    @Test fun replayOnlyRestartsAvailableSpeechOnAnAudibleQuestion() {
        val full = GameEngine(gameData(true))
        val first = full.reduce(full.reduce(full.initial(), Start), ToggleSound)
        assertFalse(full.render(first).hasQuote)
        assertSame(first, full.reduce(first, ReplayQuote))
        for (episode in listOf(2, 5, 7, 8)) {
            val question = first.copy(index = episode - 1)
            val muted = question.copy(sound = false)
            assertTrue(full.render(muted).hasQuote)
            assertSame(muted, full.reduce(muted, ReplayQuote))
            assertFalse(engine.render(question).hasQuote)
            assertSame(question, engine.reduce(question, ReplayQuote))
            val twice = full.reduce(full.reduce(question, ReplayQuote), ReplayQuote)
            assertEquals(question.copy(replayCount = 2), twice)
            assertEquals(full.render(question).audio, full.render(twice).audio)
            val answer = full.reduce(twice, SelectOption("A"))
            assertEquals(0, answer.replayCount)
            assertFalse(full.render(answer).hasQuote)
            assertSame(answer, full.reduce(answer, ReplayQuote))
        }
    }

    @Test fun absentEffectsAndQuoteRemainSilent() {
        val empty = GameEngine(gameData(false))
        val enabled = empty.reduce(empty.initial(), ToggleSound)
        assertNull(empty.render(enabled, ToggleSound).audio)
        val reaction = empty.reduce(empty.reduce(enabled, Start), SelectOption("A"))
        assertNull(empty.render(reaction).audio)
        assertNull(empty.render(empty.reduce(reaction, Continue)).audio)
    }
}
