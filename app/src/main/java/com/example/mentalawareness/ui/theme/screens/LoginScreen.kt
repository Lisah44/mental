
package com.example.mentalawareness.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val navy = Color(0xFF101827)
    val lavender = Color(0xFF9D8CFF)
    val background = Color(0xFFF5F5FC)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // LOGO
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = navy
            ) {
                Text(
                    text = "🧠",
                    modifier = Modifier.padding(22.dp),
                    fontSize = 45.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "MINDCARE",
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold,
                color = navy,
                letterSpacing = 4.sp
            )

            Text(
                text = "Your safe space for a healthier mind",
                color = Color.Gray,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(38.dp))

            // WELCOME
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Welcome back 👋",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    color = navy
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = "We're happy to see you again. Sign in to continue your wellness journey.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    lineHeight = 21.sp
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // EMAIL
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email address") },
                placeholder = { Text("Enter your email") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = lavender,
                    unfocusedBorderColor = Color.LightGray,
                    focusedLabelColor = lavender
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") },
                placeholder = { Text("Enter your password") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None
                else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Icon(
                            imageVector = if (passwordVisible)
                                Icons.Filled.VisibilityOff
                            else Icons.Filled.Visibility,
                            contentDescription = "Toggle password visibility"
                        )
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = lavender,
                    unfocusedBorderColor = Color.LightGray,
                    focusedLabelColor = lavender
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            // LOGIN BUTTON
            Button(
                onClick = onLoginSuccess,
                enabled = email.isNotBlank() && password.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = navy,
                    disabledContainerColor = Color.LightGray
                )
            ) {
                Text(
                    text = "Sign In  →",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // REGISTER
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "New to MindCare? ",
                    color = Color.Gray,
                    fontSize = 13.sp
                )

                TextButton(onClick = onNavigateToRegister) {
                    Text(
                        text = "Create account",
                        color = lavender,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Your mental wellness matters 💜",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}
