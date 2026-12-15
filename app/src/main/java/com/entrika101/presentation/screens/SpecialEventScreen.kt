package com.entrika101.presentation.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.style.TextAlign
import com.entrika101.domain.model.Scene
import com.entrika101.domain.model.TrollEventType.*
import com.entrika101.presentation.components.*
import com.entrika101.presentation.components.events.*

@Composable
fun SpecialEventScreen(scene: Scene, next: () -> Unit, skip: () -> Unit) {
    Panel {
        when (scene.type) {
            TWITTER -> TwitterEvent(scene)
            VAR -> VarEvent(scene)
            BREAKING_NEWS -> BreakingNewsEvent(scene)
            AD_BREAK -> AdBreakEvent(scene)
            FAMILY_COUNCIL -> FamilyCouncilEvent(scene)
            CALLBACK -> CallbackEvent(scene)
            ACHIEVEMENT -> AchievementEvent(scene)
            BONUS -> BonusEvent(scene)
            ADMIN_BONUS -> AdminBonusEvent(scene)
            PERSONAL_CALLBACK -> PersonalCallbackEvent(scene)
            SCRIPT_OVERRIDE -> ScriptOverrideEvent(scene)
        }
    }
    Gap(22)
    ActionButton("Devam et", next)
    TextButton(onClick = skip) { Text(scene.skipLabel, textAlign = TextAlign.Center) }
}
