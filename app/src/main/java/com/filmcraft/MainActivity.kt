package com.filmcraft

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.filmcraft.engine.VideoEngine
import com.filmcraft.ui.theme.FilmCraftTheme
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FilmCraftTheme { HomeScreen() }
        }
    }
}

@Composable
fun HomeScreen() {
    val context = LocalContext.current
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var processing by remember { mutableStateOf(false) }

    val pickVideo = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { selectedUri = it }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("FilmCraft", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { pickVideo.launch("video/*") }) {
            Text("Seleccionar video")
        }

        selectedUri?.let { uri ->
            Spacer(modifier = Modifier.height(8.dp))
            Text("Seleccionado: ${uri.lastPathSegment ?: ""}")

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    processing = true
                    val configJson = Json.encodeToString(
                        com.filmcraft.engine.VideoConfig(
                            inputPath = uri.toString(),
                            outputPath = "${context.cacheDir}/output.mp4"
                        )
                    )
                    val result = VideoEngine.processVideo(configJson)
                    processing = false
                    result.fold(
                        onSuccess = { Toast.makeText(context, "Procesado en $it ms", Toast.LENGTH_LONG).show() },
                        onFailure = { Toast.makeText(context, "Error: ${it.message}", Toast.LENGTH_LONG).show() }
                    )
                },
                enabled = !processing
            ) { Text(if (processing) "Procesando..." else "Procesar con motor Blood") }
        }
    }
}
