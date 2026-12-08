package com.example.mentalawareness.navigation
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mentalawareness.viewmodel.AppViewModel
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.mentalawareness.ui.theme.screens.*

@Composable
fun AppNavHost(
    val appViewModel: AppViewModel = viewModel()
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.REGISTER
) {

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        // LOGIN
        composable(Routes.LOGIN) {
            LoginScreen(
                navController = navController,
                onLoginSuccess = {
                    navController.navigate(Routes.USER_TYPE)
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.REGISTER)
                }
            )
        }

        // REGISTER
        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Routes.USER_TYPE)
                },
                onNavigateToLogin = {
                    navController.navigate(Routes.LOGIN)
                }
            )
        }



        // USER TYPE
        composable(Routes.USER_TYPE) {
            UserTypeSelectionScreen(
                onContinue = { userType ->
                    navController.navigate("${Routes.HOME}/$userType")
                }
            )
        }

        // HOME (PERSONALIZED)
        composable("${Routes.HOME}/{userType}") { backStackEntry ->

            val userType =
                backStackEntry.arguments?.getString("userType") ?: "TEEN"

            HomeScreen(
                userType = userType,
                onNavigateToMoodTracker = {
                    navController.navigate(Routes.MOODTRACKER)
                },
                onNavigateToJournal = { },
                onNavigateToResources = { },
                onNavigateToHistory = {
                    navController.navigate(Routes.HISTORY)
                }
            )
        }

        // MOOD TRACKER
composable(Routes.MOODTRACKER) {
    MoodTrackerScreen(
        navController = navController,
        viewModel = appViewModel
    )
}

        // HISTORY
        composable(Routes.HISTORY) {
            MoodHistoryScreen()
        }
    }
}
