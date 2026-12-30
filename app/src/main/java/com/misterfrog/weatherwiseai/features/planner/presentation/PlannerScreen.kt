package com.misterfrog.weatherwiseai.features.planner.presentation

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.misterfrog.weatherwiseai.core.designsystem.components.AppCard
import com.misterfrog.weatherwiseai.core.designsystem.components.AppPrimaryButton
import com.misterfrog.weatherwiseai.core.designsystem.tokens.AppShapes
import com.misterfrog.weatherwiseai.core.designsystem.tokens.AppSpacing
import com.misterfrog.weatherwiseai.ui.theme.WeatherWiseAITheme

private data class PlannerSuggestion(val title: String, val example: String)

private val plannerSuggestions = listOf(
    PlannerSuggestion(
        title = "Atividades",
        example = "Quero correr amanhã de manhã. Como estará o tempo?"
    ),
    PlannerSuggestion(
        title = "Eventos",
        example = "Vou a um show no sábado à noite. Devo levar um casaco?"
    ),
    PlannerSuggestion(
        title = "Viagens",
        example = "Vou viajar para Recife no próximo fim de semana. Devo levar guarda-chuva?"
    ),
    PlannerSuggestion(
        title = "Passeios",
        example = "Quero passear ao ar livre neste domingo. Qual seria o melhor horário?"
    )
)

@Composable
internal fun PlannerScreen(
    city: String,
    onSelectCity: () -> Unit,
    onAnalyzePlan: (String) -> Unit,
    initialQuestion: String = "",
    modifier: Modifier = Modifier
) {
    var question by rememberSaveable {
        mutableStateOf(initialQuestion)
    }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val trimmedQuestion = question.trim()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(AppSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.large)
        ) {
            PlannerHeader()

            PlannerSuggestions(
                onSuggestionSelected = { example ->
                    question = example
                    focusRequester.requestFocus()
                }
            )

            PlannerQuestionEditor(
                question = question,
                onQuestionChange = { question = it },
                focusRequester = focusRequester
            )

            PlannerReferenceCity(
                city = city,
                onSelectCity = onSelectCity
            )
        }

        HorizontalDivider()

        AppPrimaryButton(
            onClick = {
                keyboardController?.hide()
                onAnalyzePlan(trimmedQuestion)
            },
            enabled = trimmedQuestion.isNotEmpty(),
            modifier = Modifier.padding(
                horizontal = AppSpacing.medium,
                vertical = AppSpacing.small
            )
        ) {
            Text("Analisar meus planos")
        }
    }
}

@Composable
private fun PlannerHeader() {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
    ) {
        Text(
            text = "Planejar com IA",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Conte seus planos e descubra como o clima pode influenciar sua experiência.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PlannerSuggestions(onSuggestionSelected: (String) -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
    ) {
        Text(
            text = "Inspire-se",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Escolha uma sugestão ou escreva livremente.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)
        ) {
            items(
                items = plannerSuggestions,
                key = { it.title }
            ) { suggestion ->
                AssistChip(
                    onClick = {
                        onSuggestionSelected(suggestion.example)
                    },
                    label = {
                        Text(suggestion.title)
                    },
                    modifier = Modifier.heightIn(min = 48.dp),
                    shape = CircleShape
                )
            }
        }
    }
}

@Composable
private fun PlannerQuestionEditor(
    question: String,
    onQuestionChange: (String) -> Unit,
    focusRequester: FocusRequester
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
    ) {
        Text(
            text = "Como posso ajudar com seus planos?",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        OutlinedTextField(
            value = question,
            onValueChange = onQuestionChange,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
            label = {
                Text("Descreva seus planos")
            },
            placeholder = {
                Text("Ex.: Vou ao jogo do Bahia amanhã. Vai fazer muito calor?")
            },
            minLines = 5,
            maxLines = 8,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences
            ),
            shape = AppShapes.card
        )

        Text(
            text = "Inclua o local, a data e o horário, se souber. Você não precisa escolher uma categoria.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PlannerReferenceCity(city: String, onSelectCity: () -> Unit) {
    AppCard {
        Column(
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
        ) {
            Text(
                text = "Cidade de referência",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = city,
                style = MaterialTheme.typography.bodyLarge
            )

            TextButton(
                onClick = onSelectCity,
                modifier = Modifier.semantics {
                    contentDescription = "Alterar cidade de referência"
                }
            ) {
                Text("Alterar")
            }

            Text(
                text = "Se você mencionar outra cidade na pergunta, ela terá prioridade na análise.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(
    name = "Planner - Empty / Light",
    showBackground = true
)
@Composable
private fun PlannerEmptyPreview() {
    WeatherWiseAITheme {
        PlannerScreen(
            city = "Salvador, BA",
            onSelectCity = {},
            onAnalyzePlan = {}
        )
    }
}

@Preview(
    name = "Planner - Draft / Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun PlannerDraftPreview() {
    WeatherWiseAITheme {
        PlannerScreen(
            city = "Salvador, BA",
            onSelectCity = {},
            onAnalyzePlan = {},
            initialQuestion = "Quero correr amanhã de manhã. Como estará o tempo?"
        )
    }
}
