
package com.example.mentalawareness.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ResourcesScreen(
    onBack: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Mental Health Resources 💜",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        ResourceCard(
            title = "Manage Stress",
            description = "Take slow breaths, rest when needed and break difficult tasks into smaller steps."
        )

        ResourceCard(
            title = "Practice Self-Care",
            description = "Eat regularly, get enough sleep, exercise gently and make time for activities you enjoy."
        )

        ResourceCard(
            title = "Understand Your Emotions",
            description = "Recognize your feelings without judging yourself. Writing them down can help."
        )

        ResourceCard(
            title = "Ask for Support",
            description = "Talk to someone you trust or seek support from a qualified mental health professional."
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}

@Composable
fun ResourceCard(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = description)
        }
    }
}
