package com.entrika101.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.entrika101.data.model.Series
import com.entrika101.media.rememberMediaManager
import com.entrika101.presentation.animation.enterScene
import com.entrika101.presentation.animation.verdict
import com.entrika101.presentation.animation.celebrate
import com.entrika101.presentation.components.*
import com.entrika101.presentation.screens.*
import com.entrika101.presentation.state.*
import com.entrika101.presentation.state.GameAction.*
import com.entrika101.presentation.state.GamePhase.*
import com.entrika101.presentation.state.GameUiState.Ready
import com.entrika101.presentation.theme.*
import com.entrika101.presentation.viewmodel.GameViewModel

@Composable
fun Entrika101App(game: GameViewModel, exit: () -> Unit) {
    val current by game.state.collectAsStateWithLifecycle()
    val ui = current as? Ready
    if (ui == null) {
        Box(Modifier.fillMaxSize().background(Plum).safeDrawingPadding(), contentAlignment = Alignment.Center) {
            if (current == GameUiState.Error) Body("Entrika 101 oyun verileri okunamadı.")
            else CircularProgressIndicator(color = Gold)
        }
        return
    }
    val s = ui.session
    var confirmExit by rememberSaveable { mutableStateOf(false) }
    BackHandler(enabled = s.phase != Welcome && s.phase != Credits) { confirmExit = true }
    if (confirmExit) {
        AlertDialog(onDismissRequest = { confirmExit = false }, title = { Text(ui.config.title) },
            text = { Text("Sezondan çıkarsan ilerlemen silinecek.") },
            confirmButton = { TextButton(onClick = exit) { Text("Çık") } },
            dismissButton = { TextButton(onClick = { confirmExit = false }) { Text("Oyunda kal") } })
    }
    val media = rememberMediaManager(ui.audio, confirmExit, s.phase, s.index, s.scene?.type, s.replayCount)
    val dispatch: (GameAction) -> Unit = { game.dispatch(ui, it) }
    val episode = s.phase == Question || s.phase == Reaction || s.phase == Event
    val tint = if (episode && ui.question.series == Series.YAPRAK_DOKUMU) Olive else Wine
    val backdrop = if (s.phase == Welcome || s.phase == Credits) listOf(Plum, Plum, Color(0xff291a24))
        else listOf(tint.copy(.54f), Plum, Plum)
    Box(Modifier.fillMaxSize().background(Plum).background(Brush.verticalGradient(backdrop))
        .safeDrawingPadding(), contentAlignment = Alignment.TopCenter) {
        Column(Modifier.widthIn(max = 560.dp).fillMaxSize().padding(horizontal = 22.dp)) {
            Row(Modifier.fillMaxWidth().heightIn(min = 60.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("◆", color = Gold, fontSize = 16.sp)
                Spacer(Modifier.width(10.dp))
                Text(if (s.phase == Welcome) "Dizi gecesi" else ui.config.title,
                    Modifier.weight(1f), color = Gold, fontFamily = FontFamily.Serif, fontSize = 19.sp)
                SoundToggle(s.sound) { dispatch(ToggleSound) }
            }
            key(s.phase, s.index, s.scene?.type) {
                BoxWithConstraints(Modifier.weight(1f).fillMaxWidth()) {
                    val height = maxHeight
                    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = height)
                        .padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        if (episode) {
                            EpisodeHeader(ui)
                            Gap(26)
                        }
                        Spacer(Modifier.weight(1f))
                        val effect = when (s.phase) {
                            Reaction -> Modifier.verdict(ui.result?.correct)
                            RewardReveal -> Modifier.celebrate()
                            else -> Modifier
                        }
                        Column(Modifier.fillMaxWidth().enterScene().then(effect),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center) {
                            when (s.phase) {
                                Welcome -> WelcomeScreen(ui) { dispatch(Start) }
                                Question -> QuestionScreen(ui,
                                    listen = { dispatch(if (s.sound) ReplayQuote else ToggleSound) },
                                    choose = { dispatch(SelectOption(it)) })
                                Reaction -> ReactionScreen(ui, media) { dispatch(Continue) }
                                Event -> SpecialEventScreen(requireNotNull(s.scene),
                                    { dispatch(Continue) }, { dispatch(SkipEvent) })
                                Finale -> FinaleScreen(ui) { dispatch(RevealReward) }
                                RewardReveal -> RewardScreen(ui) { dispatch(Finish) }
                                Credits -> CreditsScreen(ui) { dispatch(Restart) }
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        Gap(14)
                    }
                }
            }
        }
    }
}
