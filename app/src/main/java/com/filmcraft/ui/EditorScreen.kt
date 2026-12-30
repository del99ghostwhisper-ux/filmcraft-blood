package com.filmcraft.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EditorScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .padding(8.dp)) {
            Text("Video Preview")
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { }) { Text("Recortar") }
            Button(onClick = { }) { Text("Dividir") }
            Button(onClick = { }) { Text("Velocidad") }
            Button(onClick = { }) { Text("Keyframes") }
        }
        
        Box(modifier = Modifier
            .height(200.dp)
            .fillMaxWidth()
            .padding(8.dp)) {
            Text("Timeline")
        }
    }
}
