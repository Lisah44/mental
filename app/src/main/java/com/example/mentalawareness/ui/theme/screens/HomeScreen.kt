package com.example.mentalawareness.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    userType: String,
    onNavigateToMoodTracker: () -> Unit,
    onNavigateToJournal: () -> Unit,
    onNavigateToResources: () -> Unit,
    onNavigateToHistory: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = if (userType == "MOTHER") "Welcome 💙" else "Hey 👋",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (userType == "MOTHER")
                "How are you feeling today?"
            else
                "What's your vibe today?",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (userType == "MOTHER")
                "Welcome Mama 💙 You are doing great"
            else
                "Hey Teen 👋 You’ve got this!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToMoodTracker,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Track Mood")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onNavigateToJournal,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Journal")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onNavigateToResources,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Resources")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onNavigateToHistory,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mood History")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        userType = "TEEN",
        onNavigateToMoodTracker = {},
        onNavigateToJournal = {},
        onNavigateToResources = {},
        onNavigateToHistory = {}
    )
}