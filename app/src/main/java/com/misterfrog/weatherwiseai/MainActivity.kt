package com.misterfrog.weatherwiseai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import com.misterfrog.weatherwiseai.core.designsystem.tokens.AppSpacing
import com.misterfrog.weatherwiseai.core.navigation.AppBottomBar
import com.misterfrog.weatherwiseai.core.navigation.AppDestination
import com.misterfrog.weatherwiseai.core.navigation.AppNavHost
import com.misterfrog.weatherwiseai.core.navigation.AppTab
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
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val selectedTab = when {
        currentDestination?.hasRoute<AppDestination.Planner>() == true ||
            currentDestination?.hasRoute<AppDestination.AiAnalysis>() == true -> AppTab.Planner

        currentDestination?.hasRoute<AppDestination.Forecast>() == true -> AppTab.Forecast

        else -> AppTab.Home
    }

    var pendingMessage by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            AppBottomBar(
                selectedTab = selectedTab,
                onTabSelected = navController::navigateToTab
            )
        }
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            homeContent = {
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
                        navController.navigateToTab(AppTab.Planner)
                    }
                )
            },
            plannerContent = {
                FeaturePlaceholder("Planejador em desenvolvimento")
            },
            forecastContent = {
                FeaturePlaceholder("Previsão em desenvolvimento")
            },
            aiAnalysisContent = {
                FeaturePlaceholder("Análise com IA em desenvolvimento")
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

private fun NavHostController.navigateToTab(tab: AppTab) {
    val options = navOptions {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }

    when (tab) {
        AppTab.Home -> navigate(AppDestination.Home, options)
        AppTab.Planner -> navigate(AppDestination.Planner, options)
        AppTab.Forecast -> navigate(AppDestination.Forecast, options)
    }
}

@Composable
private fun FeaturePlaceholder(title: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppSpacing.large),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
