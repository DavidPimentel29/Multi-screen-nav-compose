package com.example.multi_screen_nav_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.multi_screen_nav_compose.ui.theme.MultiscreennavcomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiscreennavcomposeTheme {
                AppNavigation()
            }
        }
    }
}
