package com.example.fitivo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fitivo.navigation.*
import com.example.fitivo.utils.VoiceAssistant

@Composable
fun VoiceTrigger(navController: NavController) {
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current
    var isListening by remember { mutableStateOf(false) }
    
    val voiceAssistant = if (isPreview) null else remember {
        var assistant: VoiceAssistant? = null
        assistant = VoiceAssistant.create(context) { command ->
            isListening = false
            when {
                command.contains("home") || command.contains("dashboard") -> {
                    navController.navigate(ROUTE_HOME)
                    assistant?.speak("Navigating to Dashboard")
                }
                command.contains("workout") -> {
                    navController.navigate(ROUTE_WORKOUTS)
                    assistant?.speak("Opening Workout Library")
                }
                command.contains("profile") -> {
                    navController.navigate(ROUTE_PROFILE)
                    assistant?.speak("Opening your Profile")
                }
                command.contains("chat") || command.contains("coach") -> {
                    navController.navigate(ROUTE_AI_CHAT)
                    assistant?.speak("Opening AI Coach Chat")
                }
                command.contains("goal") -> {
                    navController.navigate(ROUTE_GOALS)
                    assistant?.speak("Viewing your goals")
                }
                command.contains("setting") -> {
                    navController.navigate(ROUTE_SETTINGS)
                    assistant?.speak("Opening Settings")
                }
                else -> {
                    assistant?.speak("Command not recognized. Try saying Home, Workouts, or Profile.")
                }
            }
        }
        assistant
    }

    DisposableEffect(Unit) {
        onDispose {
            voiceAssistant?.shutdown()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(
            onClick = {
                isListening = true
                voiceAssistant?.speak("How can I help you?")
                voiceAssistant?.listen()
            },
            containerColor = if (isListening) Color.Red else MaterialTheme.colorScheme.primary,
            contentColor = Color.Black,
            shape = RoundedCornerShape(4.dp),
            modifier = Modifier
                .size(56.dp)
                .offset(y = (-80).dp) // Avoid overlap with bottom bar FAB
                .border(2.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
        ) {
            Icon(Icons.Default.Mic, contentDescription = "Voice Assistant")
        }
    }
}
