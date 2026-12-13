
package com.example.mentalawareness.ui.theme.screens

import com.example.mentalawareness.ui.theme.MentalAwarenessTheme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ProfileNavy = Color(0xFF101827)
private val ProfileLavender = Color(0xFF9D8CFF)
private val ProfileTeal = Color(0xFF80D6C2)
private val ProfileBackground = Color(0xFFF5F5FC)
private val ProfileText = Color(0xFF252B3A)

@Composable
fun UserTypeSelectionScreen(
    onContinue: (String) -> Unit
) {
    var selectedType by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfileBackground)
            .padding(horizontal = 22.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🧠",
            fontSize = 45.sp
        )

        Text(
            text = "MINDCARE",
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold,
            color = ProfileNavy,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Choose Your Profile",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Let's personalize your mental wellness journey.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(30.dp))

        ProfileCard(
            emoji = "🤱",
            title = "New Mother",
            description = "Postpartum emotional support and recovery tracking.",
            selected = selectedType == "mother",
            onClick = { selectedType = "mother" }
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileCard(
            emoji = "🌱",
            title = "Teen User",
            description = "Mood tracking and tools for understanding your emotions.",
            selected = selectedType == "teen",
            onClick = { selectedType = "teen" }
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileCard(
            emoji = "💜",
            title = "Caregiver",
            description = "Guidance and support while caring for someone else.",
            selected = selectedType == "caregiver",
            onClick = { selectedType = "caregiver" }
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { onContinue(selectedType) },
            enabled = selectedType.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ProfileNavy,
                disabledContainerColor = Color.LightGray
            )
        ) {
            Text(
                text = "Continue →",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ProfileCard(
    emoji: String,
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected)
                Color(0xFFEAE5FF)
            else Color.White
        ),
        border = if (selected)
            androidx.compose.foundation.BorderStroke(
                2.dp,
                ProfileLavender
            )
        else null,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emoji,
                fontSize = 34.sp
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileNavy
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = description,
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            if (selected) {
                Text(
                    text = "✓",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileLavender
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserTypeSelectionPreview() {
    MentalAwarenessTheme {
        UserTypeSelectionScreen(
            onContinue = {}
        )
    }
}
