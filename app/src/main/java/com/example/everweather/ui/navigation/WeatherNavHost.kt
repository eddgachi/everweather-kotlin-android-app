package com.example.everweather.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.everweather.ui.detail.DetailScreen
import com.example.everweather.ui.home.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail/{forecastId}") {
        fun createRoute(forecastId: String) = "detail/$forecastId"
    }
}

@Composable
fun WeatherNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onDailyForecastClick = { forecastId ->  // Changed from onForecastItemClick to onDailyForecastClick
                    navController.navigate(Screen.Detail.createRoute(forecastId))
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("forecastId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val forecastId = backStackEntry.arguments?.getString("forecastId") ?: ""
            DetailScreen(
                forecastId = forecastId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}