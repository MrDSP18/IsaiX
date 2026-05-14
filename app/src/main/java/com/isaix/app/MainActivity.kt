package com.isaix.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.isaix.core.designsystem.theme.IsaiXTheme
import com.isaix.feature.home.HomeScreen
import com.isaix.feature.player.PlayerScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

            IsaiXTheme {
                when (currentScreen) {
                    is Screen.Home -> {
                        HomeScreen(
                            onTrackClick = { track ->
                                currentScreen = Screen.Player(track)
                            }
                        )
                    }
                    is Screen.Player -> {
                        PlayerScreen(
                            onDismiss = {
                                currentScreen = Screen.Home
                            }
                        )
                        
                        BackHandler {
                            currentScreen = Screen.Home
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen {
    object Home : Screen()
    data class Player(val track: com.isaix.core.model.Track) : Screen()
}
