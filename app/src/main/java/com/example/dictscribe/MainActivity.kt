package com.example.dictscribe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dictscribe.ui.theme.DictscribeTheme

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
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.BottomCenter
            ) {
                RecordButton()
            }
        }
    }
}

enum class RecordingState {
    IDLE, RECORDING, PAUSED
}

@Composable
fun RecordButton() {
    var recordingState by remember { mutableStateOf(RecordingState.IDLE) }

    val buttonHeight = 72.dp
    val buttonWidth = 200.dp
    val iconSize = 36.dp

    Crossfade(
        targetState = recordingState,
        animationSpec = tween(durationMillis = 300),
        label = "Button state transition"
    ) { state ->
        Row(
            modifier = Modifier
                .padding(16.dp)
                .height(buttonHeight)
                .width(buttonWidth)
                .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
                .clip(CircleShape),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when (state) {
                RecordingState.IDLE -> {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { recordingState = RecordingState.RECORDING }) {
                            Icon(
                                Icons.Filled.PlayArrow,
                                contentDescription = "Record",
                                modifier = Modifier.size(iconSize)
                            )
                        }
                    }
                }
                RecordingState.RECORDING -> {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { recordingState = RecordingState.PAUSED }) {
                            Icon(
                                Icons.Filled.Pause,
                                contentDescription = "Pause",
                                modifier = Modifier.size(iconSize)
                            )
                        }
                        VerticalDivider(
                            modifier = Modifier.height(buttonHeight * 0.6f),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        TextButton(onClick = { recordingState = RecordingState.IDLE }) {
                            Icon(
                                Icons.Filled.Stop,
                                contentDescription = "Stop",
                                modifier = Modifier.size(iconSize)
                            )
                        }
                    }
                }
                RecordingState.PAUSED -> {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { recordingState = RecordingState.RECORDING }) {
                            Icon(
                                Icons.Filled.PlayArrow,
                                contentDescription = "Resume",
                                modifier = Modifier.size(iconSize)
                            )
                        }
                        VerticalDivider(
                            modifier = Modifier.height(buttonHeight * 0.6f),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        TextButton(onClick = { recordingState = RecordingState.IDLE }) {
                            Icon(
                                Icons.Filled.Stop,
                                contentDescription = "Stop",
                                modifier = Modifier.size(iconSize)
                            )
                        }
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
