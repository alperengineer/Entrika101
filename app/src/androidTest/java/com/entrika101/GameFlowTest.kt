package com.entrika101

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.lifecycle.Lifecycle
import androidx.test.espresso.Espresso
import com.entrika101.data.local.AssetDataSource
import com.entrika101.data.repository.QuestionRepository
import com.entrika101.domain.model.TrollEventType
import org.junit.Rule
import org.junit.Test

class GameFlowTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun tap(label: String) {
        rule.onNodeWithText(label).performScrollTo().assertIsDisplayed().performClick()
    }

    @Test fun rapidTapsOnlyScoreOnce() {
        rule.waitUntil(10_000) { rule.onAllNodesWithText("Sezonu başlat").fetchSemanticsNodes().isNotEmpty() }
        tap("Sezonu başlat")
        rule.onNodeWithText("Bankada").performScrollTo().performTouchInput { doubleClick() }
        rule.onNodeWithText("10 puan").assertExists()
        rule.onNodeWithText("Devam et").assertExists()
        tap("Devam et")
        rule.onNodeWithText("Senin ilacın bende Hayriye", substring = true).assertExists()
        rule.onNodeWithText("10 puan").assertExists()
    }

    @Test fun fullSeasonSurvivesRecreationAndReturnsToWelcome() {
        val source = AssetDataSource(rule.activity.assets)
        val data = QuestionRepository(source::read, source::exists).load()
        rule.waitUntil(10_000) { rule.onAllNodesWithText("Sezonu başlat").fetchSemanticsNodes().isNotEmpty() }
        rule.onNodeWithContentDescription("Sesi aç").performClick()
        tap("Sezonu başlat")
        val scenario = rule.activityRule.scenario
        for (q in data.questions) {
            rule.onNodeWithText(q.question).assertExists()
            if (q.id == 5) {
                tap("Sesi aç ve dinle")
                rule.onNodeWithText("Repliği tekrar dinle").assertExists()
            }
            val choice = q.options.first()
            tap(choice.text)
            rule.onNodeWithText(choice.reaction.message).assertExists()
            if (q.id == 2) {
                scenario.recreate()
                rule.onNodeWithText(choice.reaction.message).assertExists()
                rule.onNodeWithContentDescription("Sesi kapat").performClick()
                Espresso.pressBack()
                rule.onNodeWithText("Oyunda kal").performClick()
                scenario.moveToState(Lifecycle.State.CREATED)
                scenario.moveToState(Lifecycle.State.RESUMED)
                rule.onNodeWithText(choice.reaction.message).assertExists()
            }
            tap("Devam et")
            for (event in q.events) {
                val content = data.events.getValue(event)
                if (content.title.isNotBlank()) rule.onNodeWithText(content.title).assertExists()
                if (event == TrollEventType.BREAKING_NEWS) {
                    rule.onNodeWithText(content.chatTitle).assertExists()
                    tap("Tümünü göster")
                    rule.onNodeWithText(content.variants.getValue(choice.id)).assertExists()
                    rule.onNodeWithText(content.chat.last().text).assertExists()
                }
                tap(if (event == TrollEventType.AD_BREAK) content.skipLabel else "Geç")
            }
        }
        rule.onNodeWithText("70 puan").assertExists()
        tap("Hediye kutusunu aç")
        rule.onNodeWithText(data.config.rewardMessage).assertExists()
        rule.onNodeWithText(data.config.playerName, substring = true).assertExists()
        tap("Jeneriği izle")
        rule.onNodeWithText(data.config.credits).assertExists()
        rule.onNodeWithText(data.config.adminName).assertExists()
        tap("Yeniden oyna")
        rule.onNodeWithText("Sezonu başlat").assertExists()
        rule.onNodeWithContentDescription("Sesi aç").assertExists()
    }
}
