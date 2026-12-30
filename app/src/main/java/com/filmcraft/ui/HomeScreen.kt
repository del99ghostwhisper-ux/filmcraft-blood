package com.filmcraft.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onProjectSelected: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("FilmCraft", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(onClick = { onProjectSelected("photos") }) {
            Text("Desde Fotos")
        }
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(onClick = { onProjectSelected("files") }) {
            Text("Desde Archivos")
        }
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(onClick = { onProjectSelected("blank") }) {
            Text("Proyecto en Blanco")
        }
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(onClick = { onProjectSelected("audio") }) {
            Text("Extraer Audio")
        }
    }
}
