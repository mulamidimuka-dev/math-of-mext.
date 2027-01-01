package com.example.ui.screens.diagnostic

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.DiagnosticReport
import com.example.ui.components.AvatarRingBadge
import com.example.ui.components.CosmicObsidianBackground
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.StatusMastered
import com.example.ui.theme.StatusRemediation
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore
import com.example.ui.viewmodel.DiagnosticUiState

@Composable
fun DiagnosticScreen(
    state: DiagnosticUiState,
    onSelectOption: (String) -> Unit,
    onSubmitAnswer: () -> Unit,
    onCompleteToApp: () -> Unit
) {
    CosmicObsidianBackground {
        val report = state.report
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .widthIn(max = 620.dp)
                .align(Alignment.Center)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Header with Professor
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    AvatarRingBadge(
                        resId = R.drawable.img_professor_avatar,
                        contentDescription = stringResource(R.string.cd_professor_avatar),
                        size = 56.dp
                    )
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "DIAGNOSTIC INITIAL",
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricBlue
                        )
                        Text(
                            text = "Professeur Mathematics Infinite",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                    }
                }
                if (report == null) {
                    TextButton(
                        onClick = onCompleteToApp,
                        modifier = Modifier.testTag("diagnostic_skip_button")
                    ) {
                        Text("Plus tard", color = TextSecondary)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            if (report != null) {
                DiagnosticReportView(
                    report = report,
                    onContinue = onCompleteToApp
                )
            } else {
                val question = state.currentQuestion ?: return@Column
                val progress = (state.currentIndex.toFloat() / state.totalCount.toFloat()).coerceIn(0.05f, 1f)

                ObsidianGlassCard(
                    borderColor = VioletCore.copy(alpha = 0.55f),
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Text(
                        text = "Je vais évaluer votre niveau en commençant par les fondamentaux. Si des lacunes importantes apparaissent, j’interromprai les questions avancées pour construire une base solide — sans jamais supprimer de chapitre.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }

                Spacer(Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${question.topic.titleFr} · ${if (question.topic.isFundamental) "Fondamental" else "Avancé"}",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (question.topic.isFundamental) ElectricBlue else MagentaCore
                    )
                    Text(
                        text = "${state.currentIndex + 1} / ${state.totalCount}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = MagentaCore,
                    trackColor = SurfaceElevated
                )

                Spacer(Modifier.height(20.dp))

                ObsidianGlassCard(
                    contentPadding = PaddingValues(20.dp)
                ) {
                    Column {
                        Text(
                            text = question.promptFr,
                            style = MaterialTheme.typography.headlineMedium,
                            color = TextPrimary
                        )
                        Spacer(Modifier.height(18.dp))
                        question.choices.forEachIndexed { idx, choice ->
                            val isSelected = state.selectedOption == choice
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isSelected) VioletCore.copy(alpha = 0.25f) else SurfaceElevated,
                                border = BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) MagentaCore else SurfaceStroke
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp)
                                    .heightIn(min = 52.dp)
                                    .clickable { onSelectOption(choice) }
                                    .testTag("diagnostic_choice_$idx")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = choice,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                        ),
                                        color = TextPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                state.lastFeedback?.let { fb ->
                    Spacer(Modifier.height(12.dp))
                    ObsidianGlassCard(
                        borderColor = (if (fb.isCorrect) StatusMastered else StatusRemediation).copy(alpha = 0.5f),
                        contentPadding = PaddingValues(12.dp)
                    ) {
                        Text(
                            text = if (fb.isCorrect) "Question précédente : exacte !" else "Question précédente : à consolider.",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (fb.isCorrect) StatusMastered else StatusRemediation
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                GradientPrimaryButton(
                    text = "Valider ma réponse",
                    enabled = state.selectedOption.isNotBlank(),
                    onClick = onSubmitAnswer,
                    testTag = "diagnostic_submit_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun DiagnosticReportView(
    report: DiagnosticReport,
    onContinue: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ObsidianGlassCard(
            borderColor = if (report.haltedEarly) StatusRemediation.copy(alpha = 0.6f) else StatusMastered.copy(alpha = 0.6f),
            contentPadding = PaddingValues(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (report.haltedEarly) Icons.Rounded.WarningAmber else Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = if (report.haltedEarly) StatusRemediation else StatusMastered,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = report.levelLabelFr,
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                }
                Text(
                    text = report.professorMessageFr,
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary
                )
                report.haltReasonFr?.let { reason ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(StatusRemediation.copy(alpha = 0.14f))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = reason,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextPrimary
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ScoreCard(
                label = "Fondamentaux",
                percent = (report.fundamentalScore * 100).toInt(),
                accent = ElectricBlue,
                modifier = Modifier.weight(1f)
            )
            ScoreCard(
                label = "Avancé",
                percent = if (report.haltedEarly) 0 else (report.advancedScore * 100).toInt(),
                accent = MagentaCore,
                modifier = Modifier.weight(1f)
            )
        }

        ObsidianGlassCard(contentPadding = PaddingValues(16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = VioletCore,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Bilan par domaine",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                }
                report.topicScores.forEach { (topic, ok) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = topic.titleFr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Text(
                            text = if (ok) "Acquis" else "À renforcer",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (ok) StatusMastered else StatusRemediation
                        )
                    }
                }
            }
        }

        GradientPrimaryButton(
            text = "Accéder à mon programme",
            onClick = onContinue,
            testTag = "diagnostic_continue_button",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun ScoreCard(
    label: String,
    percent: Int,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    ObsidianGlassCard(
        modifier = modifier,
        borderColor = accent.copy(alpha = 0.45f),
        contentPadding = PaddingValues(16.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "$percent %",
                style = MaterialTheme.typography.displayMedium,
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}
