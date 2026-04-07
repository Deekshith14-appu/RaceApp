package com.example.raceapp
git

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                RaceApp()
            }
        }
    }
}

@Composable
fun RaceApp() {

    var player1Progress by remember { mutableStateOf(0f) }
    var player2Progress by remember { mutableStateOf(0f) }
    var isRunning by remember { mutableStateOf(false) }

    // Animation logic
    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(100)

            if (player1Progress < 1f) {
                player1Progress += 0.02f
            }

            if (player2Progress < 1f) {
                player2Progress += 0.03f
            }

            if (player1Progress >= 1f && player2Progress >= 1f) {
                isRunning = false
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Run a race",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🏃 RUNNER IMAGE (ICON)
            Icon(
                imageVector = Icons.Default.DirectionsRun,
                contentDescription = "Runner",
                modifier = Modifier.size(100.dp),
                tint = Color.Black
            )

            Spacer(modifier = Modifier.height(30.dp))

            // PLAYER 1
            Text("Player 1 ${(player1Progress * 100).toInt()}%")
            LinearProgressIndicator(
                progress = player1Progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
                color = Color(0xFF8B2500)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // PLAYER 2
            Text("Player 2 ${(player2Progress * 100).toInt()}%")
            LinearProgressIndicator(
                progress = player2Progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
                color = Color(0xFF8B2500)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // START / PAUSE BUTTON
            Button(
                onClick = {
                    isRunning = !isRunning
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF8B2500)
                )
            ) {
                Text(
                    text = if (isRunning) "Pause" else "Start",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // RESET BUTTON
            OutlinedButton(
                onClick = {
                    player1Progress = 0f
                    player2Progress = 0f
                    isRunning = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reset")
            }
        }
    }
}