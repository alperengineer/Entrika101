package com.entrika101

import android.media.AudioAttributes
import android.media.AudioManager
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.lifecycle.Lifecycle
import com.entrika101.data.local.AssetDataSource
import com.entrika101.data.repository.QuestionRepository
import com.entrika101.media.MediaManager
import org.junit.Rule
import org.junit.Test

class AudioPlaybackTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun waitForSound(active: Boolean) {
        val systemAudio = rule.activity.getSystemService(AudioManager::class.java)
        rule.waitUntil(5_000) {
            systemAudio.activePlaybackConfigurations.any {
                it.audioAttributes.usage == AudioAttributes.USAGE_GAME
            } == active
        }
    }

    @Test fun muteAndBackgroundStopTheActualAudioTrack() {
        rule.waitUntil(10_000) { rule.onAllNodesWithContentDescription("Sesi aç").fetchSemanticsNodes().isNotEmpty() }
        waitForSound(false)
        rule.onNodeWithContentDescription("Sesi aç").performClick()
        waitForSound(true)
        rule.onNodeWithContentDescription("Sesi kapat").performClick()
        waitForSound(false)
        rule.onNodeWithText("Sezonu başlat").performScrollTo().performClick()
        rule.onNodeWithText("Bankada").performScrollTo().performClick()
        rule.onNodeWithContentDescription("Sesi aç").performClick()
        waitForSound(true)
        val scenario = rule.activityRule.scenario
        scenario.moveToState(Lifecycle.State.STARTED)
        waitForSound(false)
        scenario.moveToState(Lifecycle.State.RESUMED)
        rule.onNodeWithText("Devam et").performScrollTo().performClick()
        if (AssetDataSource(rule.activity.assets).exists("audio/ali_replik.mp3")) {
            waitForSound(true)
            waitForSound(false)
            rule.onNodeWithText("Repliği tekrar dinle").performScrollTo().performClick()
            waitForSound(true)
            rule.onNodeWithText("10 puan").assertExists()
        }
        rule.onNodeWithContentDescription("Sesi kapat").performClick()
        waitForSound(false)
    }

    @Test fun bundledEffectsReachAndroidPlayback() {
        val source = AssetDataSource(rule.activity.assets)
        val data = QuestionRepository(source::read, source::exists).load()
        val manager = MediaManager(rule.activity.applicationContext)
        try {
            for (file in rule.activity.assets.list("audio").orEmpty().filter { it.endsWith(".mp3") }) {
                val sound = requireNotNull(data.media.audio(file.removeSuffix(".mp3"))) { file }
                rule.runOnUiThread { manager.play(sound) }
                waitForSound(true)
                rule.runOnUiThread { manager.stop() }
                waitForSound(false)
            }
        } finally {
            rule.runOnUiThread { manager.dispose() }
        }
    }
}
