package com.filmcraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.filmcraft.ui.HomeScreen
import com.filmcraft.ui.theme.FilmCraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FilmCraftTheme {
                HomeScreen(onProjectSelected = { projectType ->
                    // Navegar a EditorScreen según el tipo de proyecto
                })
            }
        }
    }
}
