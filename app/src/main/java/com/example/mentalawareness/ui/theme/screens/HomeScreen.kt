
package com.example.mentalawareness.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101827)
private val Lavender = Color(0xFF9D8CFF)
private val Teal = Color(0xFF80D6C2)
private val SoftBackground = Color(0xFFF5F5FC)
private val DarkText = Color(0xFF20243A)

@Composable
fun HomeScreen(
    userType: String,
    onNavigateToMoodTracker: () -> Unit,
    onNavigateToJournal: () -> Unit,
    onNavigateToResources: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val isMother = userType.equals("MOTHER", ignoreCase = true)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "MINDCARE",
                    color = Navy,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Text(
                    text = "Your safe space 💜",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = Lavender.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = if (isMother) "👩" else "🌸",
                        modifier = Modifier.padding(12.dp),
                        fontSize = 24.sp
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "⚙️",
                    modifier = Modifier
                        .clickable {
                            onNavigateToSettings()
                        }
                        .padding(10.dp),
                    fontSize = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // WELCOME SECTION
        Text(
            text = if (isMother)
                "Welcome, Mama 💙"
            else
                "Hey, beautiful soul 👋",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isMother)
                "You matter too. Take a moment for yourself today."
            else
                "Your feelings matter. Let's make today count.",
            fontSize = 15.sp,
            color = Color.Gray,
            lineHeight = 23.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        // DAILY MOOD CHECK-IN
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Navy
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "DAILY CHECK-IN",
                    color = Teal,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "How are you feeling today?",
                    color = Color.White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("😄", "🙂", "😐", "😢", "😡").forEach { mood ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = mood,
                                modifier = Modifier.padding(10.dp),
                                fontSize = 25.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = onNavigateToMoodTracker,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Lavender,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "Check in now →",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // WELLNESS FEATURES
        Text(
            text = "Your Wellness Space",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Small steps towards a healthier mind.",
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            FeatureCard(
                emoji = "📖",
                title = "My Journal",
                description = "Express your thoughts",
                color = Color(0xFFEDE8FF),
                modifier = Modifier.weight(1f),
                onClick = onNavigateToJournal
            )

            FeatureCard(
                emoji = "📚",
                title = "Resources",
                description = "Learn and grow",
                color = Color(0xFFE0F5F0),
                modifier = Modifier.weight(1f),
                onClick = onNavigateToResources
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            FeatureCard(
                emoji = "📊",
                title = "Mood History",
                description = "See your progress",
                color = Color(0xFFFFEEDB),
                modifier = Modifier.weight(1f),
                onClick = onNavigateToHistory
            )

            FeatureCard(
                emoji = "💜",
                title = "Self Care",
                description = "You deserve a break",
                color = Color(0xFFFFE7EF),
                modifier = Modifier.weight(1f),
                onClick = onNavigateToResources
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // MOTIVATIONAL REMINDER
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "A LITTLE REMINDER ✨",
                    color = Lavender,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "\"You don't have to be perfect. Just take it one day at a time.\"",
                    color = DarkText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 25.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Made with 💜 for your mental wellness",
            modifier = Modifier.fillMaxWidth(),
            color = Color.Gray,
            fontSize = 11.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(15.dp))
    }
}

// REUSABLE FEATURE CARD
@Composable
fun FeatureCard(
    emoji: String,
    title: String,
    description: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(155.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = emoji,
                fontSize = 29.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                color = Navy,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                color = Color.DarkGray,
                fontSize = 11.sp
            )
        }
    }
}

// PREVIEW
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen(
            userType = "TEEN",
            onNavigateToMoodTracker = {},
            onNavigateToJournal = {},
            onNavigateToResources = {},
            onNavigateToHistory = {},
            onNavigateToSettings = {}
        )
    }
}
