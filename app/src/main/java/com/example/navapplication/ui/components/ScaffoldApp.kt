package com.example.navapplication.ui.components

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navapplication.ui.screens.HomeScreen
import com.example.navapplication.ui.screens.InfoScreen
import com.example.navapplication.ui.screens.SettingsScreen

@Composable
fun ScaffoldApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(
            route = "home"
        ) {
            HomeScreen(navController)
        }
        composable(
            route = "info"
        ) {
            InfoScreen(navController)
        }
        composable(
            route = "settings"
        ) {
            SettingsScreen(navController)
        }
    }
}