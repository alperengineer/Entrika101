package com.entrika101

import com.entrika101.data.repository.QuestionRepository
import com.entrika101.domain.engine.*
import com.entrika101.domain.model.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test
import java.io.File

internal fun gameData(media: Boolean = false) = QuestionRepository(
    { File("src/main/assets/data/$it.json").readText() }, { media }
).load()

internal class Play {
    val data = gameData()
    val engine = GameEngine(data)
    var session = engine.reduce(engine.initial(), Start)
    val scenes = mutableListOf<Scene>()

    fun play(choices: String, skip: Boolean = true): GameSession {
        choices.forEachIndexed { index, letter ->
            assertEquals(Question, session.phase)
            assertEquals(index, session.index)
            val select = SelectOption(letter.toString())
            session = engine.reduce(session, select)
            assertEquals(Reaction, session.phase)
            assertSame(session, engine.reduce(session, select))
            assertSame(session, engine.reduce(session, SkipEvent))
            session = engine.reduce(session, Continue)
            while (session.phase == Event) {
                scenes += requireNotNull(session.scene)
                assertSame(session, engine.reduce(session, select))
                session = engine.reduce(session, if (skip) SkipEvent else Continue)
            }
        }
        return session
    }
}

class GameEngineTest {
    @Test fun invalidActionsAreIgnoredAndRestartClearsEverything() {
        val play = Play()
        val engine = play.engine
        for (action in listOf(Start, SelectOption("X"), Continue, SkipEvent, RevealReward, Finish, Restart))
            assertSame(play.session, engine.reduce(play.session, action))
        val end = play.play("BCDBABCDDA")
        assertEquals(Finale, end.phase)
        assertSame(end, engine.reduce(end, Finish))
        val gift = engine.reduce(end, RevealReward)
        val credits = engine.reduce(gift, Finish)
        assertEquals(Credits, credits.phase)
        val loud = engine.reduce(credits, ToggleSound)
        assertTrue(loud.sound)
        assertEquals(engine.initial(), engine.reduce(loud, Restart))
    }
}
