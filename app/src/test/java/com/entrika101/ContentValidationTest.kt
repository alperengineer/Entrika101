package com.entrika101

import com.entrika101.domain.engine.*
import com.entrika101.domain.model.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class ContentValidationTest {
    @Test fun packagedContentHasExpectedDistributionAndReferences() {
        val data = gameData(true)
        val questions = data.questions
        assertEquals(6, questions.count { it.series.name == "YAPRAK_DOKUMU" })
        assertEquals(4, questions.count { it.series.name == "KIZILCIK_SERBETI" })
        assertEquals(4, questions.count { it.correctAnswer != null })
        assertFalse(data.config.soundEnabledByDefault)
        assertEquals(11, data.events.size)
        assertTrue(data.config.rewardMessage.isNotBlank())
        val catalog = kotlinx.serialization.json.Json.decodeFromString<List<com.entrika101.data.model.MediaAsset>>(
            File("src/main/assets/data/media_catalog.json").readText())
        val ids = catalog.map { it.id }
        assertEquals(catalog.size, ids.distinct().size)
        assertTrue(data.events.values.all { it.optionalAudioId in ids })
        assertTrue(questions.flatMap { it.options }.all { it.reaction.mediaId in ids })
        assertTrue(questions.mapNotNull { it.optionalAudioId }.all { it in ids })
    }
}
