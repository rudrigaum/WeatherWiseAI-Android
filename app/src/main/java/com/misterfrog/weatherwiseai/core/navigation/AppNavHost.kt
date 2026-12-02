package com.misterfrog.weatherwiseai.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
internal fun AppNavHost(
    navController: NavHostController,
    homeContent: @Composable () -> Unit,
    plannerContent: @Composable () -> Unit,
    forecastContent: @Composable () -> Unit,
    aiAnalysisContent: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.Home,
        modifier = modifier
    ) {
        composable<AppDestination.Home> {
            homeContent()
        }

        composable<AppDestination.Planner> {
            plannerContent()
        }

        composable<AppDestination.Forecast> {
            forecastContent()
        }

        composable<AppDestination.AiAnalysis> {
            aiAnalysisContent()
        }
    }
}
