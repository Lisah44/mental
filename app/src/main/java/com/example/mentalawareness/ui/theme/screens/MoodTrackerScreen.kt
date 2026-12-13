
package com.example.mentalawareness.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mentalawareness.models.MoodModel
import com.example.mentalawareness.viewmodel.AppViewModel

private val TrackerNavy = Color(0xFF101827)
private val TrackerLavender = Color(0xFF9D8CFF)
private val TrackerTeal = Color(0xFF80D6C2)
private val TrackerBackground = Color(0xFFF5F5FC)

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

    val moods = listOf("😄", "🙂", "😐", "😢", "😡")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TrackerBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // HEADER
        Text(
            text = "MINDCARE",
            color = TrackerLavender,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Mood Tracker 💜",
            color = TrackerNavy,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Take a moment for yourself. Your feelings matter, and this is your safe space.",
            color = Color.Gray,
            fontSize = 14.sp,
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        // MOOD SELECTION
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "How are you feeling today?",
                    color = TrackerNavy,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    moods.forEach { mood ->

                        val isSelected = selectedMood == mood

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    selectedMood = mood
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected)
                                TrackerLavender.copy(alpha = 0.25f)
                            else
                                TrackerBackground,
                            border = if (isSelected)
                                androidx.compose.foundation.BorderStroke(
                                    2.dp,
                                    TrackerLavender
                                )
                            else null
                        ) {
                            Text(
                                text = mood,
                                modifier = Modifier.padding(
                                    vertical = 13.dp
                                ),
                                fontSize = 25.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (selectedMood.isEmpty())
                        "Select the emoji that describes your mood."
                    else
                        "You've selected $selectedMood",
                    color = TrackerLavender,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // INTENSITY
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Mood Intensity",
                    color = TrackerNavy,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "How strongly do you feel it?",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )

                    Text(
                        text = "${intensity.toInt()}/10",
                        color = TrackerLavender,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Slider(
                    value = intensity,
                    onValueChange = { intensity = it },
                    valueRange = 1f..10f,
                    colors = SliderDefaults.colors(
                        thumbColor = TrackerLavender,
                        activeTrackColor = TrackerLavender,
                        inactiveTrackColor = TrackerLavender.copy(
                            alpha = 0.2f
                        )
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Gentle", color = Color.Gray, fontSize = 11.sp)
                    Text("Very strong", color = Color.Gray, fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // THOUGHTS
        Text(
            text = "Express Yourself ✍️",
            color = TrackerNavy,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("What's on your mind?") },
            placeholder = {
                Text("Write anything you'd like to express...")
            },
            minLines = 3,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TrackerLavender,
                unfocusedBorderColor = Color.LightGray,
                focusedLabelColor = TrackerLavender
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // TRIGGER
        OutlinedTextField(
            value = trigger,
            onValueChange = { trigger = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("What triggered this feeling?") },
            placeholder = {
                Text("School, work, relationships...")
            },
            minLines = 2,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TrackerLavender,
                unfocusedBorderColor = Color.LightGray
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        // COPING METHOD
        OutlinedTextField(
            value = copingMethod,
            onValueChange = { copingMethod = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("How are you coping?") },
            placeholder = {
                Text("Prayer, music, talking, resting...")
            },
            minLines = 2,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TrackerLavender,
                unfocusedBorderColor = Color.LightGray
            )
        )

        Spacer(modifier = Modifier.height(25.dp))

        // SAVE BUTTON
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
                    popUpTo("moodTracker") {
                        inclusive = true
                    }
                }
            },
            enabled = selectedMood.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(17.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = TrackerNavy,
                disabledContainerColor = Color.LightGray
            )
        ) {
            Text(
                text = "Save My Mood  💜",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "Every emotion deserves to be understood.",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.Gray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MoodTrackerScreenPreview() {
    MaterialTheme {
        MoodTrackerScreen(
            navController = rememberNavController(),
            viewModel = AppViewModel()
        )
    }
}
