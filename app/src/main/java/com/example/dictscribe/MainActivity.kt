package com.example.dictscribe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.dictscribe.ui.theme.DictscribeTheme

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    DictscribeTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            // Greeting(
                // name = "Android",
                // modifier = Modifier.padding(innerPadding)
            // )
            RecordButton()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DictscribeTheme {
        Greeting("Android")
    }
}

enum class RecordingState {
    IDLE, RECORDING, PAUSED
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecordButton() {
    var recordingState by remember { mutableStateOf(RecordingState.IDLE) }

    Crossfade(
        targetState = recordingState,
        animationSpec = tween(durationMillis = 300),
        label = "Button state transition"
    ) { state ->
        when (state) {
            RecordingState.IDLE -> {
                ExtendedFloatingActionButton(
                    onClick = { recordingState = RecordingState.RECORDING },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = "Record")
                    Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                    Text("Record")
                }
            }
            RecordingState.RECORDING -> {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { recordingState = RecordingState.PAUSED },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.Pause, contentDescription = "Pause")
                        Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                        Text("Pause")
                    }
                    Button(
                        onClick = { recordingState = RecordingState.IDLE },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.Stop, contentDescription = "Stop")
                        Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                        Text("Stop")
                    }
                }
            }
            RecordingState.PAUSED -> {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { recordingState = RecordingState.RECORDING },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = "Resume")
                        Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                        Text("Resume")
                    }
                    Button(
                        onClick = { recordingState = RecordingState.IDLE },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.Stop, contentDescription = "Stop")
                        Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                        Text("Stop")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRecordButton() {
    MaterialTheme {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            RecordButton()
        }
    }
}