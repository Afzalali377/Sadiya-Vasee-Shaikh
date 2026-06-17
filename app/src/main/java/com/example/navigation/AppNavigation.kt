package com.example.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.MainScreen
import com.example.ui.screens.LoginScreen

object Routes {
    const val LOGIN = "login"
    const val MAIN = "main"
    const val ADMIN = "admin"
    const val PRAYER_TIMES = "prayer_times"
    const val REPORT = "report"
    const val ATTENDANCE = "attendance"
    const val GASHT = "gasht"
    const val MEMBERS = "members"
    const val ANALYTICS = "analytics"
    const val DONATE = "donate"
}

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.MAIN) {
            MainScreen(rootNavController = navController)
        }
        composable(Routes.ADMIN) {
            com.example.ui.screens.AdminScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.PRAYER_TIMES) {
            com.example.ui.screens.PrayerTimesScreen(navController)
        }
        composable(Routes.REPORT) {
            com.example.ui.screens.ReportScreen(navController)
        }
        composable(Routes.ATTENDANCE) {
            com.example.ui.screens.AttendanceScreen(navController)
        }
        composable(Routes.GASHT) {
            com.example.ui.screens.GashtScreen(navController)
        }
        composable(Routes.MEMBERS) {
            com.example.ui.screens.MembersScreen(navController)
        }
        composable(Routes.ANALYTICS) {
            com.example.ui.screens.AnalyticsScreen(navController)
        }
        composable(Routes.DONATE) {
            com.example.ui.screens.DonateScreen(navController)
        }
    }
}
