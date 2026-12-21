package com.example.waterlog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.waterlog.ui.navigation.WaterApp
import com.example.waterlog.ui.theme.WaterLogTheme

// An Activity is the entry point of an Android app. Android starts this class when you tap the app icon.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // Let the parent class do its own setup first (always required)
        setContent {
            // Wrap everything in the theme so all screens also share the same look
            WaterLogTheme {
                WaterApp() // Start the app: this sets up navigation and shows the Home screen
            }
        }
    }
}
