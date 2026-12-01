package com.misterfrog.weatherwiseai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.misterfrog.weatherwiseai.features.home.presentation.HomeScreen
import com.misterfrog.weatherwiseai.features.home.presentation.demo.HomeDemoData
import com.misterfrog.weatherwiseai.ui.theme.WeatherWiseAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            WeatherWiseAITheme {
                WeatherWiseApp()
            }
        }
    }
}

@Composable
private fun WeatherWiseApp() {
    var pendingMessage by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        HomeScreen(
            model = HomeDemoData.home,
            onSelectCity = {
                pendingMessage =
                    "A seleção manual de cidade estará disponível em breve."
            },
            onUseCurrentLocation = {
                pendingMessage =
                    "A localização será solicitada somente quando você decidir utilizar esse recurso."
            },
            onPlanWithAI = {
                pendingMessage =
                    "O planejador com IA estará disponível em breve."
            },
            modifier = Modifier.padding(innerPadding)
        )
    }

    pendingMessage?.let { message ->
        AlertDialog(
            onDismissRequest = {
                pendingMessage = null
            },
            title = {
                Text("Recurso em desenvolvimento")
            },
            text = {
                Text(message)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pendingMessage = null
                    }
                ) {
                    Text("Entendi")
                }
            }
        )
    }
}
