package com.misterfrog.weatherwiseai.features.home.presentation

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.misterfrog.weatherwiseai.core.designsystem.components.AppCard
import com.misterfrog.weatherwiseai.core.designsystem.components.AppPrimaryButton
import com.misterfrog.weatherwiseai.core.designsystem.tokens.AppColors
import com.misterfrog.weatherwiseai.core.designsystem.tokens.AppShapes
import com.misterfrog.weatherwiseai.core.designsystem.tokens.AppSpacing
import com.misterfrog.weatherwiseai.features.home.presentation.demo.HomeDemoData
import com.misterfrog.weatherwiseai.features.home.presentation.model.HomeUiModel
import com.misterfrog.weatherwiseai.features.home.presentation.model.HourlyForecastUiModel
import com.misterfrog.weatherwiseai.ui.theme.WeatherWiseAITheme

@Composable
internal fun HomeScreen(
    model: HomeUiModel,
    onSelectCity: () -> Unit,
    onUseCurrentLocation: () -> Unit,
    onPlanWithAI: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = AppSpacing.medium
            )
            .padding(
                top = AppSpacing.large,
                bottom = AppSpacing.xLarge
            ),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)
    ) {
        Text(
            text = "WeatherWise AI",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = model.greeting,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        if (model.isDemonstrationData) {
            Text(
                text = "Dados demonstrativos — sem previsão em tempo real",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(AppSpacing.xSmall)
        ) {
            TextButton(
                onClick = onSelectCity,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text("Selecionar cidade: ${model.city}")
            }

            OutlinedButton(
                onClick = onUseCurrentLocation,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Minha localização")
            }
        }

        CurrentWeatherSection(model = model)

        HourlyForecastSection(
            forecast = model.hourlyForecast
        )

        AppCard {
            Column(
                verticalArrangement = Arrangement.spacedBy(AppSpacing.xSmall)
            ) {
                Text(
                    text = "Sugestão do dia",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = model.suggestion,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        AppPrimaryButton(onClick = onPlanWithAI) {
            Text("Planejar com IA")
        }
    }
}

@Composable
private fun CurrentWeatherSection(model: HomeUiModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        AppColors.brandSecondary,
                        AppColors.brandPrimary
                    )
                ),
                shape = AppShapes.hero
            )
            .padding(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)
    ) {
        Text(
            text = model.temperature,
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = 56.sp,
                lineHeight = 64.sp,
                fontWeight = FontWeight.Bold
            ),
            color = Color.White
        )

        Text(
            text = model.condition,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.xSmall)
        ) {
            WeatherMetric(
                label = "Sensação",
                value = model.feelsLike,
                modifier = Modifier.weight(1f)
            )

            WeatherMetric(
                label = "Chuva",
                value = model.precipitation,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun WeatherMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(
                color = Color.White.copy(alpha = 0.18f),
                shape = AppShapes.control
            )
            .padding(AppSpacing.small),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.xxSmall)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White
        )

        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )
    }
}

@Composable
private fun HourlyForecastSection(forecast: List<HourlyForecastUiModel>) {
    AppCard {
        Column(
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
        ) {
            Text(
                text = "Previsão por hora",
                style = MaterialTheme.typography.titleMedium
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(
                    AppSpacing.medium
                )
            ) {
                items(
                    items = forecast,
                    key = { it.id }
                ) { item ->
                    HourlyForecastItem(item = item)
                }
            }
        }
    }
}

@Composable
private fun HourlyForecastItem(item: HourlyForecastUiModel) {
    Column(
        modifier = Modifier.width(116.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.xxSmall)
    ) {
        Text(
            text = item.time,
            style = MaterialTheme.typography.bodySmall
        )

        Text(
            text = item.temperature,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = item.condition,
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(
    name = "Home - Light",
    showBackground = true
)
@Preview(
    name = "Home - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun HomeScreenPreview() {
    WeatherWiseAITheme {
        HomeScreen(
            model = HomeDemoData.home,
            onSelectCity = {},
            onUseCurrentLocation = {},
            onPlanWithAI = {}
        )
    }
}
