
package com.misterfrog.weatherwiseai

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.espresso.Espresso
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainNavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun bottomNavigationSwitchesBetweenMainDestinations() {
        composeRule.onNodeWithText("WeatherWise AI").assertIsDisplayed()

        composeRule.onNodeWithText("Planejar").performClick()
        composeRule.onNodeWithText("Planejador em desenvolvimento").assertIsDisplayed()

        composeRule.onNodeWithText("Previsão").performClick()
        composeRule.onNodeWithText("Previsão em desenvolvimento").assertIsDisplayed()

        composeRule.onNodeWithText("Início").performClick()
        composeRule.onNodeWithText("WeatherWise AI").assertIsDisplayed()
    }

    @Test
    fun planWithAiNavigatesToPlanner() {
        val plannerPlaceholder =
            composeRule.onNodeWithText("Planejador em desenvolvimento")

        composeRule
            .onNodeWithText("Planejar com IA")
            .performScrollTo()
            .assertIsDisplayed()
            .performClick()

        composeRule.waitUntil(timeoutMillis = 10_000L) {
            plannerPlaceholder.isDisplayed()
        }

        plannerPlaceholder.assertIsDisplayed()
    }

    @Test
    fun backNavigationReturnsFromPlannerToHome() {
        composeRule.onNodeWithText("Planejar").performClick()
        composeRule.onNodeWithText("Planejador em desenvolvimento").assertIsDisplayed()

        Espresso.pressBack()

        composeRule.onNodeWithText("WeatherWise AI").assertIsDisplayed()
    }
}
