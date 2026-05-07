package com.example.mentalawareness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mentalawareness.navigation.AppNavHost
import com.example.mentalawareness.ui.theme.MentalAwarenessTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MentalAwarenessTheme {
                AppNavHost()
            }
        }
    }
}