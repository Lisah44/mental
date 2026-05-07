package com.example.mentalawareness.ui.theme.screens
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.mentalawareness.models.MoodModel
import com.example.mentalawareness.viewmodel.AppViewModel
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Slider

@Composable
fun MoodTrackerScreen(
    navController: NavHostController,
    viewModel: AppViewModel
) {
    var selectedMood by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var trigger by remember { mutableStateOf("") }
    var copingMethod by remember { mutableStateOf("") }
    var intensity by remember { mutableStateOf(5f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("How are you feeling?")

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            listOf("😄", "🙂", "😐", "😢", "😡").forEach { mood ->
                TextButton(onClick = { selectedMood = mood }) {
                    Text(mood)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Add note") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = trigger,
            onValueChange = { trigger = it },
            label = { Text("What triggered this mood?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = copingMethod,
            onValueChange = { copingMethod = it },
            label = { Text("Coping method") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Intensity: ${intensity.toInt()}")

        Slider(
            value = intensity,
            onValueChange = { intensity = it },
            valueRange = 1f..10f
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.addMood(
                    MoodModel(
                        mood = selectedMood,
                        intensity = intensity.toInt(),
                        trigger = trigger,
                        note = note,
                        copingMethod = copingMethod,
                        timestamp = System.currentTimeMillis()
                    )
                )
                navController.navigate("home") {
                    popUpTo("moodTracker") { inclusive = true }
                }
            },
            enabled = selectedMood.isNotEmpty()
        ) {
            Text("Save Mood")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MoodTrackerScreenPreview() {
    MoodTrackerScreen(
        navController = androidx.navigation.compose.rememberNavController(),
        viewModel = AppViewModel()
    )
}