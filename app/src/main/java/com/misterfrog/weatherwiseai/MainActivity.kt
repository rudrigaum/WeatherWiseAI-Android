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
import com.misterfrog.weatherwiseai.features.planner.presentation.PlannerScreen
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
private enum class PendingAction(val title: String, val message: String) {
    SelectCity(
        title = "Selecionar cidade",
        message = "A seleção manual de cidade estará disponível em breve."
    ),
    CurrentLocation(
        title = "Minha localização",
        message = "A localização será solicitada somente quando você decidir utilizar esse recurso."
    ),
    AnalysisUnavailable(
        title = "Análise indisponível",
        message = "A análise por IA ainda não está disponível. Sua pergunta não foi enviada."
    )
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

    var pendingAction by rememberSaveable {
        mutableStateOf<PendingAction?>(null)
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
                        pendingAction = PendingAction.SelectCity
                    },
                    onUseCurrentLocation = {
                        pendingAction = PendingAction.CurrentLocation
                    },
                    onPlanWithAI = {
                        navController.navigateToTab(AppTab.Planner)
                    }
                )
            },
            plannerContent = {
                PlannerScreen(
                    city = HomeDemoData.home.city,
                    onSelectCity = {
                        pendingAction = PendingAction.SelectCity
                    },
                    onAnalyzePlan = { _ ->
                        pendingAction = PendingAction.AnalysisUnavailable
                    }
                )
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

    pendingAction?.let { action ->
        AlertDialog(
            onDismissRequest = {
                pendingAction = null
            },
            title = {
                Text(action.title)
            },
            text = {
                Text(action.message)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pendingAction = null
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
