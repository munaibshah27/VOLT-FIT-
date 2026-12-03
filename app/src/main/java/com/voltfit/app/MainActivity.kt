
package com.voltfit.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF1769E0)
private val LightBlue = Color(0xFFEAF2FF)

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
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF7F9FC)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                "VOLT FIT ⚡",
                color = Blue,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "BUILD YOUR STRONGER SELF",
                color = Color.Gray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(28.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Blue
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(22.dp)) {
                    Text(
                        "YOUR FITNESS JOURNEY",
                        color = Color.White
                    )
                    Text(
                        "Ready to train?",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Choose a workout and get started.",
                        color = Color.White
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Explore workouts",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            WorkoutCard("Home Workout", "Train without equipment")
            WorkoutCard("Gym Workout", "Build your gym routine")
            WorkoutCard("Full Body", "Train your whole body")
            WorkoutCard("Beginner Plan", "Start with the basics")
        }
    }
}

@Composable
fun WorkoutCard(title: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightBlue
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    title,
                    color = Blue,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    subtitle,
                    color = Color.DarkGray
                )
            }
        }
    }
}
