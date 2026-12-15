package com.entrika101

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.entrika101.presentation.Entrika101App
import com.entrika101.presentation.theme.Entrika101Theme
import com.entrika101.presentation.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    private val game by viewModels<GameViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bars = SystemBarStyle.dark(Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
        setContent {
            Entrika101Theme { Entrika101App(game) { finish() } }
        }
    }
}
