package com.misterfrog.weatherwiseai.features.home.presentation.demo

import com.misterfrog.weatherwiseai.features.home.presentation.model.HomeUiModel
import com.misterfrog.weatherwiseai.features.home.presentation.model.HourlyForecastUiModel

internal object HomeDemoData {
    val home = HomeUiModel(
        greeting = "Bom dia!",
        city = "Salvador, BA",
        temperature = "27°",
        condition = "Parcialmente nublado",
        feelsLike = "29°",
        precipitation = "20%",
        hourlyForecast = listOf(
            HourlyForecastUiModel(
                id = "10",
                time = "10h",
                temperature = "27°",
                condition = "Parcialmente nublado"
            ),
            HourlyForecastUiModel(
                id = "11",
                time = "11h",
                temperature = "28°",
                condition = "Parcialmente nublado"
            ),
            HourlyForecastUiModel(
                id = "12",
                time = "12h",
                temperature = "28°",
                condition = "Parcialmente nublado"
            ),
            HourlyForecastUiModel(
                id = "13",
                time = "13h",
                temperature = "27°",
                condition = "Nublado"
            ),
            HourlyForecastUiModel(
                id = "14",
                time = "14h",
                temperature = "27°",
                condition = "Nublado"
            )
        ),
        suggestion = "Exemplo ilustrativo: condições agradáveis para atividades ao ar livre.",
        isDemonstrationData = true
    )
}
