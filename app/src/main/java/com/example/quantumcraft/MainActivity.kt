package com.example.quantumcraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.example.quantumcraft.ui.theme.QuantumCraftTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            QuantumCraftTheme {

                var status by remember { mutableStateOf("Idle") }

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Quantum Craft",
                            fontSize = 28.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(text = "Status: $status")

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(onClick = {
                            status = "Engine Running 🚀"
                        }) {
                            Text("Start Quantum Engine")
                        }
                    }
                }
            }
        }
    }
}