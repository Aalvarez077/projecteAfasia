package com.example.afasiaproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.afasiaproject.ui.VocabularyManager
import com.example.afasiaproject.ui.theme.AfasiaProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        VocabularyManager.init(this)
        enableEdgeToEdge()
        setContent {
            AfasiaProjectTheme {
                AfasiaApp()
            }
        }
    }
}
