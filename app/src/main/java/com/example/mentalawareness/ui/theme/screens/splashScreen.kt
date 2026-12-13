
package com.example.mentalawareness.ui.theme.screen

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay

private val SplashNavy = Color(0xFF101827)
private val SplashLavender = Color(0xFF9D8CFF)
private val SplashTeal = Color(0xFF80D6C2)

@Composable
fun SplashScreen(
    navController: NavHostController
) {
    LaunchedEffect(Unit) {
        delay(2500)

        navController.navigate("login") {
            popUpTo("splash") {
                inclusive = true
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")

    val scale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 900,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "logoScale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SplashNavy),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(125.dp)
                    .background(
                        color = Color(0xFF252F45),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🧠",
                    fontSize = 65.sp,
                    modifier = Modifier
                        .size(100.dp)
                        .wrapContentSize()
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "MINDCARE",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 4.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Your mind matters.",
                fontSize = 16.sp,
                color = SplashTeal
            )

            Spacer(modifier = Modifier.height(35.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(3) { index ->
                    Box(
                        modifier = Modifier
                            .size(9.dp)
                            .background(
                                color = if (index == 1)
                                    SplashTeal
                                else SplashLavender,
                                shape = CircleShape
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "TRACK  •  HEAL  •  GROW",
                fontSize = 11.sp,
                letterSpacing = 2.sp,
                color = Color.LightGray
            )
        }
    }
}
