package com.voltfit.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val Blue = Color(0xFF1769E0)
private val LightBlue = Color(0xFFEAF2FF)
private val Background = Color(0xFFF6F8FC)
private val Dark = Color(0xFF17243A)

data class Workout(
    val name: String,
    val description: String,
    val duration: Int,
    val category: String
)

private val workouts = listOf(
    Workout("Full Body Workout", "Train your whole body", 30, "Home"),
    Workout("Push-up Challenge", "Build upper body strength", 20, "Home"),
    Workout("Leg Day", "Train your lower body", 25, "Gym"),
    Workout("Chest Workout", "Build your chest routine", 30, "Gym"),
    Workout("Beginner Workout", "Start with simple exercises", 15, "Home"),
    Workout("Core Workout", "Train your core", 20, "Home")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                VoltFitApp()
            }
        }
    }
}

@Composable
fun VoltFitApp() {
    var page by remember { mutableStateOf("Home") }
    var selectedWorkout by remember { mutableStateOf<Workout?>(null) }
    var completed by remember { mutableIntStateOf(0) }
    var minutes by remember { mutableIntStateOf(0) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column {
            Box(modifier = Modifier.weight(1f)) {
                if (selectedWorkout != null) {
                    WorkoutScreen(
                        workout = selectedWorkout!!,
                        onBack = { selectedWorkout = null },
                        onComplete = {
                            completed++
                            minutes += selectedWorkout!!.duration
                            selectedWorkout = null
                            page = "Progress"
                        }
                    )
                } else {
                    when (page) {
                        "Home" -> HomeScreen(
                            onExplore = { page = "Workouts" },
                            onSelect = { selectedWorkout = it },
                            completed = completed
                        )
                        "Workouts" -> WorkoutsScreen(
                            onSelect = { selectedWorkout = it }
                        )
                        "Progress" -> ProgressScreen(
                            completed = completed,
                            minutes = minutes
                        )
                        else -> ProfileScreen()
                    }
                }
            }

            if (selectedWorkout == null) {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    listOf("Home", "Workouts", "Progress", "Profile")
                        .forEach { item ->
                            NavigationBarItem(
                                selected = page == item,
                                onClick = { page = item },
                                icon = {
                                    Text(
                                        when (item) {
                                            "Home" -> "⌂"
                                            "Workouts" -> "🏋"
                                            "Progress" -> "📊"
                                            else -> "👤"
                                        },
                                        fontSize = 20.sp
                                    )
                                },
                                label = { Text(item) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Blue,
                                    selectedTextColor = Blue,
                                    indicatorColor = LightBlue
                                )
                            )
                        }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    onExplore: () -> Unit,
    onSelect: (Workout) -> Unit,
    completed: Int
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "VOLT FIT ⚡",
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Blue
            )
            Text(
                "BUILD YOUR STRONGER SELF",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Blue),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(22.dp)) {
                    Text("YOUR FITNESS JOURNEY", color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Ready to train?",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        "Every workout is a new achievement.",
                        color = Color.White
                    )
                    Spacer(Modifier.height(15.dp))
                    Button(
                        onClick = onExplore,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Blue
                        )
                    ) {
                        Text("Explore workouts")
                    }
                }
            }
        }

        item {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard("Completed", completed.toString(), Modifier.weight(1f))
                StatCard("Goal", "Stay active", Modifier.weight(1f))
            }
        }

        item {
            Text(
                "Popular workouts",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Dark
            )
        }

        items(workouts.take(4)) { workout ->
            WorkoutCard(workout, onSelect)
        }
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Color.Gray, fontSize = 12.sp)
            Text(
                value,
                color = Blue,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun WorkoutCard(workout: Workout, onSelect: (Workout) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect(workout) },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(LightBlue, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("🏋️", fontSize = 25.sp)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    workout.name,
                    color = Dark,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
                Text(workout.description, color = Color.Gray, fontSize = 13.sp)
                Text(
                    "${workout.duration} minutes • ${workout.category}",
                    color = Blue,
                    fontSize = 12.sp
                )
            }
            Text("›", color = Blue, fontSize = 28.sp)
        }
    }
}

@Composable
fun WorkoutsScreen(onSelect: (Workout) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                "Workouts",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Dark
            )
            Text("Choose your next training session", color = Color.Gray)
        }
        item {
            Text("HOME WORKOUTS", color = Blue, fontWeight = FontWeight.Bold)
        }
        items(workouts.filter { it.category == "Home" }) {
            WorkoutCard(it, onSelect)
        }
        item {
            Text("GYM WORKOUTS", color = Blue, fontWeight = FontWeight.Bold)
        }
        items(workouts.filter { it.category == "Gym" }) {
            WorkoutCard(it, onSelect)
        }
    }
}

@Composable
fun WorkoutScreen(
    workout: Workout,
    onBack: () -> Unit,
    onComplete: () -> Unit
) {
    var seconds by remember(workout) { mutableIntStateOf(30) }
    var running by remember(workout) { mutableStateOf(false) }

    LaunchedEffect(running, seconds) {
        if (running && seconds > 0) {
            delay(1000)
            seconds--
        }
        if (seconds == 0) running = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "← Back",
                color = Blue,
                modifier = Modifier.clickable { onBack() }
            )
        }

        Spacer(Modifier.height(55.dp))
        Text("YOUR WORKOUT", color = Blue, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(
            workout.name,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Dark
        )
        Text(workout.description, color = Color.Gray)

        Spacer(Modifier.height(55.dp))

        Box(
            modifier = Modifier
                .size(220.dp)
                .background(LightBlue, RoundedCornerShape(110.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "00:${seconds.toString().padStart(2, '0')}",
                    color = Blue,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("SECONDS", color = Color.Gray)
            }
        }

        Spacer(Modifier.height(35.dp))

        Button(
            onClick = { running = !running },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) {
            Text(if (running) "Pause timer" else "Start timer")
        }

        OutlinedButton(
            onClick = {
                running = false
                seconds = 30
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset timer")
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onComplete,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF16834A)
            )
        ) {
            Text("Complete workout")
        }
    }
}

@Composable
fun ProgressScreen(completed: Int, minutes: Int) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Text(
            "Your Progress",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Dark
        )
        Spacer(Modifier.height(20.dp))
        StatCard("Completed workouts", completed.toString())
        Spacer(Modifier.height(12.dp))
        StatCard("Workout minutes", minutes.toString())
        Spacer(Modifier.height(20.dp))
        Text(
            "Keep going! Every completed workout counts.",
            color = Blue,
            fontSize = 16.sp
        )
        Spacer(Modifier.height(12.dp))
        Text(
            "Your progress is currently stored during this app session.",
            color = Color.Gray,
            fontSize = 13.sp
        )
    }
}

@Composable
fun ProfileScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Text(
            "Your Profile",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Dark
        )
        Spacer(Modifier.height(25.dp))
        Text("⚡ VOLT FIT", color = Blue, fontSize = 24.sp)
        Spacer(Modifier.height(12.dp))
        Text("BUILD YOUR STRONGER SELF", color = Color.Gray)
        Spacer(Modifier.height(20.dp))
        Text("Welcome to your fitness journey!")
    }
}
