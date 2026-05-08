package com.example.fitivo.ui.screens.workouts

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fitivo.navigation.ROUTE_WORKOUT_TIMER
import com.example.fitivo.ui.components.VoiceChatBar
import com.example.fitivo.ui.theme.FitIvoTheme
import com.example.fitivo.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutsScreen(navController: NavController, viewModel: MainViewModel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("AI WORKOUT LIBRARY", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        "GENERATING PERSONALIZED SESSIONS...",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                items(workoutList) { workout ->
                    WorkoutCard(workout) {
                        navController.navigate(ROUTE_WORKOUT_TIMER + "/${workout.name}")
                    }
                }
                
                item { Spacer(modifier = Modifier.height(100.dp)) }
            }
            
            Box(modifier = Modifier.align(Alignment.BottomCenter)) {
                VoiceChatBar(navController, viewModel.userName.value)
            }
        }
    }
}

@Composable
fun WorkoutCard(workout: Workout, onStart: () -> Unit) {
    val isAdvanced = workout.difficulty == "Advanced"
    val infiniteTransition = rememberInfiniteTransition(label = "card_glow")
    
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = glowAlpha), RoundedCornerShape(24.dp))
            .clickable { onStart() }
    ) {
        Column {
            // Simulated AI Video Demonstration Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Black, MaterialTheme.colorScheme.surface)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                WorkoutMiniDemo(workout.name)
                
                // AI Badge
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                        .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("AI GEN", style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.primary)
                }

                if (isAdvanced) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.TopEnd).padding(12.dp).size(20.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(workout.name.uppercase(), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black))
                    Text(
                        "${workout.duration} • ${workout.difficulty}".uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                Button(
                    onClick = onStart,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = Color.Black),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("PREVIEW", fontSize = 10.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
fun WorkoutMiniDemo(name: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "mini_demo")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = when {
                name.contains("POWER", true) -> "🏋️"
                name.contains("YOGA", true) -> "🧘"
                name.contains("CORE", true) -> "💪"
                name.contains("LEG", true) -> "🦵"
                else -> "🏃"
            },
            fontSize = 48.sp,
            modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)
        )
        Text(
            "AI DEMO READY",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Black),
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
        )
    }
}

data class Workout(val name: String, val duration: String, val difficulty: String)
val workoutList = listOf(
    Workout("Full Body Power", "45 min", "Advanced"),
    Workout("Morning Yoga", "20 min", "Beginner"),
    Workout("Core Blast", "15 min", "Intermediate"),
    Workout("Leg Day Pro", "60 min", "Advanced"),
    Workout("Cardio Burn", "30 min", "Intermediate")
)

@Preview(showBackground = true)
@Composable
fun WorkoutsScreenPreview() {
    FitIvoTheme {
        WorkoutsScreen(rememberNavController(), viewModel())
    }
}
