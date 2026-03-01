package com.runscape.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object GpsConsent : Screen("gps_consent")
    object Username : Screen("username")
    object PrivacyPolicy : Screen("privacy_policy")
    object MapHome : Screen("map_home")
}

@Composable
fun RunScapeNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(navController = navController)
        }
        composable(Screen.GpsConsent.route) {
            GpsConsentScreen(navController = navController)
        }
        composable(Screen.Username.route) {
            UsernameScreen(navController = navController)
        }
        composable(Screen.PrivacyPolicy.route) {
            PrivacyPolicyScreen(navController = navController)
        }
        composable(Screen.MapHome.route) {
            MapHomeScreen(navController = navController)
        }
    }
}
