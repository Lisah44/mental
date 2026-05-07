package com.example.mentalawareness.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mentalawareness.ui.theme.MentalAwarenessTheme

@Composable
fun UserTypeSelectionScreen(
    onContinue: (String) -> Unit
) {
    var selectedType by remember { mutableStateOf("") }

    val isSelected = selectedType.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Choose Your Profile",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "This helps personalize your mental wellness experience",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // MOTHER
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { selectedType = "mother" },
            colors = CardDefaults.cardColors(
                containerColor =
                    if (selectedType == "mother")
                        MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surface
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("New Mother", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Postpartum emotional support and recovery tracking")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // TEEN
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { selectedType = "teen" },
            colors = CardDefaults.cardColors(
                containerColor =
                    if (selectedType == "teen")
                        MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surface
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Teen User", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Mood tracking and emotional awareness tools")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // CAREGIVER
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { selectedType = "caregiver" },
            colors = CardDefaults.cardColors(
                containerColor =
                    if (selectedType == "caregiver")
                        MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surface
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Caregiver", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Support and monitor another user's wellbeing")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onContinue(selectedType) },
            enabled = isSelected,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue")
        }


    }
}