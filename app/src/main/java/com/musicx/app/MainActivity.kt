
package com.musicx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MusicXScreen()
        }
    }
}

@Composable
fun MusicXScreen() {
    var musicName by remember { mutableStateOf("Aguardando música...") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("MusicX", style = MaterialTheme.typography.headlineLarge)

            Spacer(modifier = Modifier.height(20.dp))

            Text(musicName)

            Spacer(modifier = Modifier.height(30.dp))

            Button(onClick = {
                musicName = "Reconhecimento em desenvolvimento"
            }) {
                Text("IDENTIFICAR MÚSICA")
            }
        }
    }
}
