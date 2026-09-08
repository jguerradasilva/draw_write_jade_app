package com.cadernoinfantil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) { CadernoApp() }
            }
        }
    }
}

private enum class Screen { HOME, DRAW, WRITE }

@Composable
private fun CadernoApp() {
    var screen by rememberSaveable { mutableStateOf(Screen.HOME) }
    when (screen) {
        Screen.HOME -> HomeScreen(onDraw = { screen = Screen.DRAW }, onWrite = { screen = Screen.WRITE })
        Screen.DRAW -> DrawScreen(onBack = { screen = Screen.HOME })
        Screen.WRITE -> WriteScreen(onBack = { screen = Screen.HOME })
    }
}
