package com.finplus.idbi.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.finplus.idbi.presentation.analytics.AnalyticsScreen
import com.finplus.idbi.presentation.dashboard.DashboardScreen
import com.finplus.idbi.presentation.dashboard.HealthDetailsScreen
import com.finplus.idbi.presentation.goals.GoalsScreen
import com.finplus.idbi.presentation.loan.LoanScreen
import com.finplus.idbi.presentation.login.LoginScreen
import com.finplus.idbi.presentation.aiassistant.AiAssistantScreen
import com.finplus.idbi.presentation.profile.ProfileScreen
import com.finplus.idbi.presentation.splash.SplashScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(Screen.HealthDetails.route) {
            HealthDetailsScreen(navController = navController)
        }
        composable(Screen.Analytics.route) {
            AnalyticsScreen(navController = navController)
        }
        composable(Screen.Goals.route) {
            GoalsScreen(navController = navController)
        }
        composable(Screen.LoanChecker.route) {
            LoanScreen(navController = navController)
        }
        composable(Screen.AiAssistant.route) {
            AiAssistantScreen(navController = navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
    }
}
