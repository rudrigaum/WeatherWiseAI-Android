package com.misterfrog.weatherwiseai

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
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
        assertEventuallyDisplayed("WeatherWise AI")

        composeRule.onNodeWithText("Planejar").performClick()
        assertEventuallyDisplayed("Como posso ajudar com seus planos?")

        composeRule.onNodeWithText("Previsão").performClick()
        assertEventuallyDisplayed("Previsão em desenvolvimento")

        composeRule.onNodeWithText("Início").performClick()
        assertEventuallyDisplayed("WeatherWise AI")
    }

    @Test
    fun backNavigationReturnsFromPlannerToHome() {
        composeRule.onNodeWithText("Planejar").performClick()
        assertEventuallyDisplayed("Como posso ajudar com seus planos?")

        composeRule.runOnUiThread {
            composeRule.activity.onBackPressedDispatcher.onBackPressed()
        }

        assertEventuallyDisplayed("WeatherWise AI")
    }

    @Test
    fun planWithAiNavigatesToPlanner() {
        composeRule
            .onNodeWithText("Planejar com IA")
            .performScrollTo()
            .assertIsDisplayed()
            .performClick()

        assertEventuallyDisplayed("Como posso ajudar com seus planos?")
        composeRule.onNodeWithText("Inspire-se").assertIsDisplayed()
        composeRule.onNodeWithText("Analisar meus planos").assertIsNotEnabled()
    }

    @Test
    fun plannerAnalysisRequiresNonBlankQuestion() {
        composeRule.onNodeWithText("Planejar").performClick()
        assertEventuallyDisplayed("Como posso ajudar com seus planos?")

        val analyzeButton = composeRule.onNodeWithText("Analisar meus planos")

        analyzeButton.assertIsNotEnabled()

        composeRule
            .onNode(hasSetTextAction())
            .performTextInput("   ")

        analyzeButton.assertIsNotEnabled()
    }

    @Test
    fun plannerSuggestionEnablesAnalysisAndShowsUnavailableAlert() {
        composeRule.onNodeWithText("Planejar").performClick()
        assertEventuallyDisplayed("Como posso ajudar com seus planos?")

        composeRule.onNodeWithText("Atividades").performClick()

        composeRule
            .onNode(hasSetTextAction())
            .assertTextContains(
                "Quero correr amanhã de manhã. Como estará o tempo?"
            )

        val analyzeButton = composeRule.onNodeWithText("Analisar meus planos")
        analyzeButton.assertIsEnabled()
        analyzeButton.performClick()

        assertEventuallyDisplayed("Análise indisponível")
        assertEventuallyDisplayed(
            "A análise por IA ainda não está disponível. Sua pergunta não foi enviada."
        )

        composeRule.onNodeWithText("Entendi").performClick()
    }

    @Test
    fun plannerCitySelectionShowsInformationalAlert() {
        composeRule.onNodeWithText("Planejar").performClick()
        assertEventuallyDisplayed("Como posso ajudar com seus planos?")

        composeRule
            .onNodeWithText("Alterar")
            .performScrollTo()
            .performClick()

        assertEventuallyDisplayed("Selecionar cidade")
        assertEventuallyDisplayed(
            "A seleção manual de cidade estará disponível em breve."
        )
    }

    private fun assertEventuallyDisplayed(text: String) {
        composeRule.waitUntil(timeoutMillis = 10_000L) {
            runCatching {
                composeRule.onNodeWithText(text).isDisplayed()
            }.getOrDefault(false)
        }

        composeRule.onNodeWithText(text).assertIsDisplayed()
    }
}
