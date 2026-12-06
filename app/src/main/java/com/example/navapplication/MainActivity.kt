package com.example.navapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navapplication.ui.components.ScaffoldApp
import com.example.navapplication.ui.theme.NavApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavApplicationTheme {
                ScaffoldApp()
            }
        }
    }
}

