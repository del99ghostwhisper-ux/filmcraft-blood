package com.filmcraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filmcraft.ui.theme.FilmCraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FilmCraftTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("FilmCraft", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = { }) { Text("Desde Fotos") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { }) { Text("Desde Archivos") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { }) { Text("Proyecto en Blanco") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { }) { Text("Extraer Audio") }
    }
}
