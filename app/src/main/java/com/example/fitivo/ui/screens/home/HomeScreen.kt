package com.example.fitivo.ui.screens.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fitivo.navigation.*
import com.example.fitivo.ui.components.VoiceChatBar
import com.example.fitivo.ui.theme.FitIvoTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fitivo.viewmodel.MainViewModel
import java.util.Calendar
import androidx.compose.animation.*
import androidx.compose.animation.core.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: MainViewModel) {
    // Firebase Data from ViewModel
    val stats by viewModel.userStats
    val userSteps = stats.steps
    val userCalories = stats.calories
    val weeklyData = stats.weeklyProgress
    
    val hasSeenTutorial by viewModel.hasSeenTutorial

    Scaffold(
        topBar = {
            Box {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "FITIVO DASHBOARD",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp
                            )
                        )
                    },
                    actions = {
                        IconButton(onClick = { navController.navigate(ROUTE_NOTIFICATIONS) }) {
                            Icon(Icons.Default.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        },
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary,
                tonalElevation = 8.dp
            ) {
                IconButton(onClick = { /* Home */ }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Home, contentDescription = "Home", tint = MaterialTheme.colorScheme.primary)
                }
                IconButton(onClick = { navController.navigate(ROUTE_WORKOUTS) }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.FitnessCenter, contentDescription = "Workouts")
                }
                FloatingActionButton(
                    onClick = { navController.navigate(ROUTE_AI_CHAT) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.Black,
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.offset(y = (-20).dp)
                ) {
                    Icon(Icons.Default.SmartToy, contentDescription = "AI Coach")
                }
                IconButton(onClick = { navController.navigate(ROUTE_GOALS) }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.BarChart, contentDescription = "Stats")
                }
                IconButton(onClick = { navController.navigate(ROUTE_PROFILE) }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Person, contentDescription = "Profile")
                }
            }
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                // Welcome Section
                AnimatedVisibility(visible = true, enter = slideInVertically() + fadeIn()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f), RoundedCornerShape(32.dp))
                            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(32.dp))
                            .padding(20.dp)
                    ) {
                        Column {
                            Text(
                                text = "STATUS: ACTIVE",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "READY FOR YOUR WORKOUT?",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            VoiceChatBar(navController, viewModel.userName.value)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionHeader("WEEKLY PROGRESS")
                AnimatedVisibility(visible = true, enter = expandVertically() + fadeIn()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(32.dp))
                            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), RoundedCornerShape(32.dp))
                            .padding(20.dp)
                    ) {
                        ProgressChart(weeklyData, modifier = Modifier.fillMaxSize())
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionHeader("YOUR STATS")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BoxStatCard("CALORIES", String.format("%,d", userCalories), "kcal", Icons.Default.LocalFireDepartment, Modifier.weight(1f))
                    BoxStatCard("STEPS", String.format("%,d", userSteps), "steps", Icons.Default.DirectionsWalk, Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionHeader("QUICK START")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(activities) { activity ->
                        BoxActivityItem(activity) {
                            navController.navigate(ROUTE_WORKOUT_TIMER + "/${activity.name}")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionHeader("TODAY'S PLAN")
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(32.dp))
                        .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(32.dp))
                        .padding(20.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "HIIT CORE BLAST",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black)
                            )
                            Text(
                                "45 MIN • HIGH INTENSITY",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Button(
                            onClick = { navController.navigate(ROUTE_WORKOUT_TIMER + "/HIIT CORE BLAST") },
                            shape = RoundedCornerShape(28.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = Color.Black)
                        ) {
                            Text("START", fontWeight = FontWeight.Black)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(80.dp))
            }
            
            // Simple Tutorial Overlay
            if (!hasSeenTutorial) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.8f))
                        .clickable { viewModel.setTutorialSeen() },
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
                        Icon(Icons.Default.TouchApp, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(64.dp))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "WELCOME TO FITIVO!",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black, color = Color.White),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "TAP ANYWHERE TO START EXPLORING YOUR WORKOUTS AND TRACKING YOUR PROGRESS.",
                            style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.8f)),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(
                            onClick = { viewModel.setTutorialSeen() },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = Color.Black)
                        ) {
                            Text("GOT IT!", fontWeight = FontWeight.Black)
                        }
                    }
                }
            }

            Box(modifier = Modifier.align(Alignment.BottomCenter)) {
                // VoiceChatBar moved up
            }
        }
    }
}
}

@Composable
fun BoxStatCard(title: String, value: String, unit: String, icon: ImageVector, modifier: Modifier) {
    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(32.dp))
            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f), RoundedCornerShape(32.dp))
            .padding(20.dp)
    ) {
        Column {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black))
            Text(unit, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text(title, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun BoxActivityItem(activity: ActivityData, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.92f else 1f,
        animationSpec = tween(durationMillis = 100),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .size(100.dp)
            .scale(scale)
            .background(
                color = if (isPressed) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(32.dp)
            )
            .border(
                width = 1.dp,
                color = if (isPressed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                shape = RoundedCornerShape(32.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                activity.icon, 
                contentDescription = null, 
                tint = if (isPressed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                activity.name.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Black,
                    fontSize = 10.sp
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
fun ProgressChart(data: List<Float>, modifier: Modifier) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val days = listOf("M", "T", "W", "T", "F", "S", "S")
    
    Column(modifier = modifier) {
        Box(modifier = Modifier.weight(1f)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                val barWidth = 24.dp.toPx()
                val spacing = (width - (data.size * barWidth)) / (data.size + 1)
                
                data.forEachIndexed { index, value ->
                    val x = spacing + (index * (barWidth + spacing))
                    val barHeight = height * value
                    
                    drawRoundRect(
                        color = primaryColor.copy(alpha = if (index == 3) 1f else 0.4f),
                        topLeft = Offset(x, height - barHeight),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            days.forEach { day ->
                Text(
                    day,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.width(24.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp),
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(bottom = 8.dp, top = 12.dp)
    )
}

data class ActivityData(val name: String, val icon: ImageVector)
val activities = listOf(
    ActivityData("Run", Icons.Default.DirectionsRun),
    ActivityData("Cycling", Icons.Default.DirectionsBike),
    ActivityData("Yoga", Icons.Default.SelfImprovement),
    ActivityData("Swim", Icons.Default.Pool),
    ActivityData("Gym", Icons.Default.FitnessCenter),
    ActivityData("Walk", Icons.Default.DirectionsWalk),
    ActivityData("Hiking", Icons.Default.Hiking),
    ActivityData("Boxing", Icons.Default.SportsMma),
    ActivityData("Meditation", Icons.Default.Spa)
)

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    FitIvoTheme {
        HomeScreen(rememberNavController(), viewModel())
    }
}
