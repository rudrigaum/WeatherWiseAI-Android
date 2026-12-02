package com.misterfrog.weatherwiseai.core.navigation

import kotlinx.serialization.Serializable

internal object AppDestination {
    @Serializable
    data object Home

    @Serializable
    data object Planner

    @Serializable
    data object Forecast

    @Serializable
    data object AiAnalysis
}
