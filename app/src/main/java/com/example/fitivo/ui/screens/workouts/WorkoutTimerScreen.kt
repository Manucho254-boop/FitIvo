package com.example.fitivo.ui.screens.workouts

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fitivo.ui.theme.FitIvoTheme
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutTimerScreen(navController: NavController, activityName: String = "WORKOUT") {
    var timeLeft by remember { mutableIntStateOf(45 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    
    // AI Analytics Simulation
    val performanceData = remember { mutableStateListOf<Float>() }
    val feedbackMessages = listOf("FORM: EXCELLENT", "INTENSITY: HIGH", "POSTURE: ALIGNED", "CORE: ENGAGED")
    var currentFeedback by remember { mutableStateOf(feedbackMessages[0]) }

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
                if (timeLeft % 3 == 0) {
                    performanceData.add(Random.nextFloat() * (1f - 0.4f) + 0.4f)
                    if (performanceData.size > 20) performanceData.removeAt(0)
                    currentFeedback = feedbackMessages.random()
                }
            }
        }
    }

    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val timeDisplay = String.format("%02d:%02d", minutes, seconds)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("AI NEURAL SESSION", style = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.primary, letterSpacing = 1.sp))
                        Text(activityName.uppercase(), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp))
                    }
                },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // AI VIDEO DEMONSTRATION & HUD
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.Black)
                    .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f), RoundedCornerShape(24.dp))
            ) {
                DemonstrationAnimation(activityName)
                
                // HUD Overlays
                Column(modifier = Modifier.padding(16.dp).align(Alignment.TopStart)) {
                    Text("LIVE KINEMATIC ANALYSIS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    Text(currentFeedback, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Black), color = Color.White)
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(Color.Red.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(8.dp).background(Color.Red, RoundedCornerShape(4.dp)))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("REC", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black), color = Color.Red)
                    }
                }
                
                // Real-time Progression Chart within HUD
                ProgressionMiniChart(
                    data = performanceData,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // AI BIOMETRICS
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BiometricCard("VELOCITY", "2.4 m/s", Icons.Default.Speed, Modifier.weight(1f))
                BiometricCard("STABILITY", "92%", Icons.Default.SelfImprovement, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // CIRCULAR HUD TIMER
            Box(
                modifier = Modifier.size(220.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = { if (timeLeft > 0) timeLeft / (45f * 60f) else 0f },
                    modifier = Modifier.fillMaxSize().graphicsLayer(rotationZ = -90f),
                    color = MaterialTheme.colorScheme.primary,
                    strokeWidth = 12.dp,
                    trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                )
                
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = timeDisplay,
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontWeight = FontWeight.Black,
                            fontSize = 56.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text("REMAINING", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // CONTROLS
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(
                    onClick = { 
                        isRunning = false
                        timeLeft = 45 * 60
                        performanceData.clear()
                    },
                    modifier = Modifier.size(64.dp),
                    colors = IconButtonDefaults.filledTonalIconButtonColors(containerColor = Color.Red.copy(alpha = 0.1f), contentColor = Color.Red),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset")
                }

                Button(
                    onClick = { isRunning = !isRunning },
                    modifier = Modifier.height(64.dp).width(180.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = Color.Black)
                ) {
                    Icon(if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(if (isRunning) "PAUSE AI" else "START AI", fontWeight = FontWeight.Black, fontSize = 18.sp)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun BiometricCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {
        Column {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black))
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        }
    }
}

@Composable
fun ProgressionMiniChart(data: List<Float>, modifier: Modifier) {
    Canvas(modifier = modifier) {
        if (data.size < 2) return@Canvas
        
        val path = Path()
        val width = size.width
        val height = size.height
        val stepX = width / (data.size - 1)
        
        path.moveTo(0f, height - (data[0] * height))
        
        data.forEachIndexed { index, value ->
            if (index > 0) {
                path.lineTo(index * stepX, height - (value * height))
            }
        }
        
        drawPath(
            path = path,
            color = Color.Cyan,
            style = Stroke(width = 3.dp.toPx())
        )
        
        // Fill area under path
        val fillPath = Path().apply {
            addPath(path)
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                colors = listOf(Color.Cyan.copy(alpha = 0.3f), Color.Transparent)
            )
        )
    }
}

@Composable
fun PulseGraph(modifier: Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 100f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Canvas(modifier = modifier) {
        val path = Path()
        val width = size.width
        val height = size.height
        val points = 30
        val step = width / points

        path.moveTo(0f, height / 2)
        for (i in 0..points) {
            val x = i * step
            val y = height / 2 + (sin((i + phase).toDouble() * 0.4).toFloat() * 10f)
            path.lineTo(x, y)
        }

        drawPath(
            path = path,
            color = Color.Cyan.copy(alpha = 0.3f),
            style = Stroke(width = 1.dp.toPx())
        )
    }
}

@Composable
fun DemonstrationAnimation(activityName: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "demo")
    
    val scanY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 280f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scan"
    )

    val scale by infiniteTransition.animateFloat(
        initialValue = 0.98f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val alphaPulse by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        // BACKGROUND SOFT GLOW
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.Cyan.copy(alpha = 0.15f * alphaPulse), Color.Transparent),
                    center = center,
                    radius = size.minDimension / 1.5f
                ),
                radius = size.minDimension / 1.5f,
                center = center
            )
        }

        // AI VIRTUAL GENERATION LAYER
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)) {
            Text(
                text = when {
                    activityName.contains("RUN", true) -> "🏃"
                    activityName.contains("YOGA", true) || activityName.contains("MEDITATION", true) -> "🧘"
                    activityName.contains("CORE", true) || activityName.contains("GYM", true) -> "🏋️"
                    activityName.contains("LEG", true) -> "🦵"
                    activityName.contains("SWIM", true) -> "🏊"
                    activityName.contains("CYCLING", true) || activityName.contains("BIKE", true) -> "🚴"
                    activityName.contains("WALK", true) -> "🚶"
                    activityName.contains("HIKING", true) -> "🏔️"
                    activityName.contains("BOXING", true) -> "🥊"
                    else -> "🤸"
                },
                fontSize = 120.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "OPTIMIZING FORM...",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
            )
        }

        // BIO-SCAN OVERLAY (FRIENDLIER THAN LASER)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 3.dp.toPx()
            val y = scanY.dp.toPx()
            
            // Main scan line
            drawLine(
                color = Color.Cyan.copy(alpha = 0.6f),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = strokeWidth
            )
            
            // Soft trail
            drawRect(
                brush = Brush.verticalGradient(
                    0f to Color.Transparent,
                    1f to Color.Cyan.copy(alpha = 0.1f * alphaPulse),
                    startY = y - 40.dp.toPx(),
                    endY = y
                ),
                topLeft = Offset(0f, y - 40.dp.toPx()),
                size = Size(size.width, 40.dp.toPx())
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkoutTimerScreenPreview() {
    FitIvoTheme {
        WorkoutTimerScreen(rememberNavController(), "RUN")
    }
}
