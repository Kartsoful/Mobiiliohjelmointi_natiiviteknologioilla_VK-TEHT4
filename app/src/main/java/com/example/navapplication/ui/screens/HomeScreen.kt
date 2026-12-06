package com.example.navapplication.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.navapplication.ui.components.MainTopAppBar

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = { MainTopAppBar("My App", navController) }
    ) { innerPadding ->
        Text(
            text = "Home screen",
            modifier = Modifier.padding(innerPadding)
        )
    }
}