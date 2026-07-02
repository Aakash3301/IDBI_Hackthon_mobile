package com.finplus.idbi.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object HealthDetails : Screen("health_details")
    object Analytics : Screen("analytics")
    object Goals : Screen("goals")
    object LoanChecker : Screen("loan_checker")
    object AiAssistant : Screen("ai_assistant")
    object Profile : Screen("profile")
}
