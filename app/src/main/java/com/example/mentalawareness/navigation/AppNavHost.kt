
package com.example.mentalawareness.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.mentalawareness.viewmodel.AppViewModel
import com.example.mentalawareness.ui.theme.screens.*
import com.example.mentalawareness.ui.theme.screen.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.SPLASH
) {
    val appViewModel: AppViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        // SPLASH
        composable(Routes.SPLASH) {
            SplashScreen(
                navController = navController
            )
        }

        // LOGIN
        composable(Routes.LOGIN) {
            LoginScreen(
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

        // HOME
        composable("${Routes.HOME}/{userType}") { backStackEntry ->

            val userType =
                backStackEntry.arguments?.getString("userType") ?: "teen"

            HomeScreen(
                userType = userType,

                onNavigateToMoodTracker = {
                    navController.navigate(Routes.MOODTRACKER)
                },

                onNavigateToJournal = {
                    navController.navigate(Routes.JOURNAL)
                },

                onNavigateToResources = {
                    navController.navigate(Routes.RESOURCES)
                },

                onNavigateToHistory = {
                    navController.navigate(Routes.HISTORY)
                },

                onNavigateToSettings = {
                    navController.navigate(Routes.SETTINGS)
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

        // MOOD HISTORY
        composable(Routes.HISTORY) {
            MoodHistoryScreen()
        }

        // JOURNAL
        composable(Routes.JOURNAL) {
            JournalScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // RESOURCES
        composable(Routes.RESOURCES) {
            ResourcesScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // SETTINGS
        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
