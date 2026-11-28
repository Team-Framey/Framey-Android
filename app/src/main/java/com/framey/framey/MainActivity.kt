package com.framey.framey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.framey.framey.ui.FrameyApp
import com.framey.framey.ui.designsystem.theme.FrameyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FrameyTheme {
                FrameyApp()
            }
        }
    }
}
