package com.misterfrog.weatherwiseai.core.navigation

import android.content.res.Configuration
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.misterfrog.weatherwiseai.ui.theme.WeatherWiseAITheme

internal enum class AppTab {
    Home,
    Planner,
    Forecast
}

@Composable
internal fun AppBottomBar(selectedTab: AppTab, onTabSelected: (AppTab) -> Unit, modifier: Modifier = Modifier) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        AppTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onTabSelected(tab) },
                icon = {
                    Icon(
                        imageVector = tab.icon(),
                        contentDescription = null
                    )
                },
                label = {
                    Text(tab.label())
                },
                alwaysShowLabel = true
            )
        }
    }
}

private fun AppTab.label(): String = when (this) {
    AppTab.Home -> "Início"
    AppTab.Planner -> "Planejar"
    AppTab.Forecast -> "Previsão"
}

private fun AppTab.icon(): ImageVector = when (this) {
    AppTab.Home -> TabIcons.home
    AppTab.Planner -> TabIcons.planner
    AppTab.Forecast -> TabIcons.forecast
}

private object TabIcons {
    val home = buildTabIcon("Home") {
        moveTo(3f, 10f)
        lineTo(12f, 3f)
        lineTo(21f, 10f)

        moveTo(5f, 9f)
        lineTo(5f, 21f)
        lineTo(19f, 21f)
        lineTo(19f, 9f)

        moveTo(9f, 21f)
        lineTo(9f, 14f)
        lineTo(15f, 14f)
        lineTo(15f, 21f)
    }

    val planner = buildTabIcon("Planner") {
        moveTo(4f, 6f)
        lineTo(20f, 6f)
        lineTo(20f, 21f)
        lineTo(4f, 21f)
        close()

        moveTo(4f, 11f)
        lineTo(20f, 11f)

        moveTo(8f, 3f)
        lineTo(8f, 8f)

        moveTo(16f, 3f)
        lineTo(16f, 8f)

        moveTo(8f, 15f)
        lineTo(10f, 15f)

        moveTo(14f, 15f)
        lineTo(16f, 15f)
    }

    val forecast = buildTabIcon("Forecast") {
        moveTo(7f, 19f)
        curveTo(4.8f, 19f, 3f, 17.2f, 3f, 15f)
        curveTo(3f, 12.9f, 4.7f, 11.2f, 6.8f, 11.1f)
        curveTo(7.8f, 8.7f, 10f, 8f, 12.5f, 8.7f)
        curveTo(14.3f, 9.2f, 15.5f, 10.8f, 15.9f, 12.6f)
        curveTo(18.6f, 12.3f, 21f, 14.3f, 21f, 16.1f)
        curveTo(21f, 18f, 19.5f, 19f, 17.6f, 19f)
        close()
    }
}

private fun buildTabIcon(name: String, pathBuilder: PathBuilder.() -> Unit): ImageVector = ImageVector.Builder(
    name = name,
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).apply {
    path(
        stroke = SolidColor(Color.Black),
        strokeLineWidth = 2f,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathBuilder = pathBuilder
    )
}.build()

@Preview(name = "Bottom Bar - Light", showBackground = true)
@Composable
private fun AppBottomBarLightPreview() {
    WeatherWiseAITheme {
        AppBottomBar(
            selectedTab = AppTab.Home,
            onTabSelected = {}
        )
    }
}

@Preview(
    name = "Bottom Bar - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun AppBottomBarDarkPreview() {
    WeatherWiseAITheme {
        AppBottomBar(
            selectedTab = AppTab.Planner,
            onTabSelected = {}
        )
    }
}
