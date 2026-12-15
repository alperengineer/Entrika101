package com.entrika101

import com.entrika101.domain.engine.*
import com.entrika101.domain.model.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test

class ReactionEngineTest {
    @Test fun everyOptionShowsItsOwnReaction() {
        val messages = mutableSetOf<String>()
        for (letter in "ABCD") {
            val play = Play()
            val end = play.play(letter.toString().repeat(10))
            for (q in play.data.questions) {
                val answer = end.answers.getValue(q.id)
                assertEquals(q.options.single { it.id == letter.toString() }, answer.option)
                assertEquals(q.correctAnswer?.let { it == letter.toString() }, answer.correct)
                assertTrue(answer.character.isNotBlank())
                assertNull(answer.gif)
                messages += answer.option.reaction.message
            }
        }
        assertEquals(40, messages.size)
    }

    @Test fun localMediaOnlyAndNoConsecutiveGif() {
        val data = gameData(true)
        val engine = ReactionEngine(data.media)
        val q = data.questions.first()
        val first = engine.resolve(q, q.options.first(), null)
        assertEquals("gifs/hayriye_shock.gif", first.gif)
        assertNull(engine.resolve(q, q.options.first(), first.gif).gif)
        val third = data.questions[2]
        assertNull(engine.resolve(third, third.options[2], null).gif)
        assertEquals("audio/ali_replik.mp3", GameEngine(data).render(Play().play("A").copy(sound = true)).audio?.localPath)
    }
}
