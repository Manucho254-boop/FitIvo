package com.example.fitivo.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.fitivo.navigation.*
import com.example.fitivo.utils.VoiceAssistant
import kotlinx.coroutines.delay

@Composable
fun VoiceChatBar(navController: NavController, userName: String = "JOHN DOE") {
    val context = LocalContext.current
    val isPreview = androidx.compose.ui.platform.LocalInspectionMode.current
    var isListening by remember { mutableStateOf(false) }
    var statusText by remember { mutableStateOf("TAP OR SAY 'VOICE' TO START") }
    var hasGreeted by remember { mutableStateOf(false) }

    // Permission handling
    val permissionLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            statusText = "MICROPHONE PERMISSION DENIED"
        }
    }

    val voiceAssistant = if (isPreview) null else remember {
        var assistant: VoiceAssistant? = null
        assistant = VoiceAssistant.create(context, userName) { command ->
            when {
                command.contains("voice") -> {
                    isListening = true
                    statusText = "LISTENING..."
                    assistant?.speak("Hello $userName, I'm here to help. Where would you like to go?")
                    assistant?.listen()
                }
                command.contains("home") || command.contains("dashboard") -> {
                    navController.navigate(ROUTE_HOME)
                    assistant?.speak("Navigating to Dashboard")
                    isListening = false
                }
                command.contains("workout") || command.contains("timer") -> {
                    navController.navigate(ROUTE_WORKOUT_TIMER + "/Voice Workout")
                    assistant?.speak("Opening Workout Timer")
                    isListening = false
                }
                command.contains("profile") -> {
                    navController.navigate(ROUTE_PROFILE)
                    assistant?.speak("Opening your Profile")
                    isListening = false
                }
                command.contains("chat") || command.contains("coach") -> {
                    navController.navigate(ROUTE_AI_CHAT)
                    assistant?.speak("Opening AI Coach Chat")
                    isListening = false
                }
                command.contains("goal") -> {
                    navController.navigate(ROUTE_GOALS)
                    assistant?.speak("Viewing your goals")
                    isListening = false
                }
                command.contains("setting") -> {
                    navController.navigate(ROUTE_SETTINGS)
                    assistant?.speak("Opening Settings")
                    isListening = false
                }
                command.contains("help") -> {
                    assistant?.speak("I can help you navigate. Say Home, Timer, Profile, AI Coach, or Settings.")
                    assistant?.listen()
                }
                else -> {
                    if (isListening) {
                        assistant?.speak("I heard $command, but I'm not sure. Say Help for options.")
                        assistant?.listen()
                    }
                }
            }
            if (!isListening) statusText = "TAP OR SAY 'VOICE' TO START"
        }
        assistant
    }

    // Auto-listen for "voice" wake word
    LaunchedEffect(Unit) {
        permissionLauncher.launch(android.Manifest.permission.RECORD_AUDIO)
        delay(1000)
        if (!hasGreeted) {
            voiceAssistant?.speak("Welcome back $userName. You can tap the bar or say 'voice' to talk to me.")
            hasGreeted = true
        }
        voiceAssistant?.listen()
    }

    DisposableEffect(Unit) {
        onDispose {
            voiceAssistant?.shutdown()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(32.dp))
            .border(2.dp, if (isListening) Color.Red else MaterialTheme.colorScheme.primary, RoundedCornerShape(32.dp))
            .clickable {
                isListening = true
                statusText = "LISTENING..."
                voiceAssistant?.speak("Hello $userName, how can I help you?")
                voiceAssistant?.listen()
            }
            .padding(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = if (isListening) Icons.Default.RecordVoiceOver else Icons.Default.Mic,
                contentDescription = "Voice Assistant",
                tint = if (isListening) Color.Red else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = statusText,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                    fontSize = 11.sp
                ),
                color = if (isListening) Color.Red else MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.weight(1f))
            if (isListening) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = Color.Red
                )
            }
        }
    }
}
