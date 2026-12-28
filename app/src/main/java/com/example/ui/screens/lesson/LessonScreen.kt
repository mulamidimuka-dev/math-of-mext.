package com.example.ui.screens.lesson

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ActivityEntity
import com.example.data.local.LessonEntity
import com.example.data.local.ModuleEntity
import com.example.domain.model.ActivityType
import com.example.domain.model.MasteryStatus
import com.example.ui.components.CosmicObsidianBackground
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.components.MasteryStatusPill
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.StatusConsolidated
import com.example.ui.theme.StatusMastered
import com.example.ui.theme.StatusRemediation
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore
import com.example.ui.viewmodel.LessonFeedbackState
import kotlinx.coroutines.delay

@Composable
fun LessonScreen(
    module: ModuleEntity?,
    lesson: LessonEntity?,
    activities: List<ActivityEntity>,
    feedback: LessonFeedbackState,
    onSubmitAnswer: (ActivityEntity, String, Boolean, Int) -> Unit,
    onAskProfessor: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    CosmicObsidianBackground {
        if (module == null || lesson == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Chargement de la leçon…", color = TextSecondary)
            }
            return@CosmicObsidianBackground
        }

        val status = runCatching { MasteryStatus.valueOf(module.masteryStatus) }
            .getOrDefault(MasteryStatus.AVAILABLE)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // Top App Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("lesson_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Retour au programme",
                        tint = TextPrimary
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${module.code} · ${module.titleFr}",
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricBlue,
                        maxLines = 1
                    )
                    Text(
                        text = lesson.titleFr,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 1
                    )
                }
                MasteryStatusPill(status = status)
                Spacer(Modifier.width(8.dp))
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 36.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Stages 1 to 11 clearly structured
                item { StageCard("1. Introduction", lesson.introductionFr, ElectricBlue) }
                item { StageCard("2. Objectif pédagogique", lesson.objectiveFr, VioletCore) }
                item { StageCard("3. Explication progressive", lesson.explanationFr, TextPrimary) }
                item { StageCard("4. Exemple illustré", lesson.illustratedExampleFr, MagentaCore) }
                item {
                    ObsidianGlassCard(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                        borderColor = ElectricBlue.copy(alpha = 0.55f)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "5. DÉMONSTRATION INTERACTIVE",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricBlue
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(SurfaceElevated)
                                    .padding(14.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = lesson.interactiveDemoFormula,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = ElectricBlue
                                )
                            }
                            Text(
                                text = lesson.interactiveDemoPromptFr,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }
                item {
                    StageCard(
                        "6. Exercice accompagné",
                        "${lesson.guidedExerciseFr}\n\nMéthode : ${lesson.guidedSolutionFr}",
                        StatusMastered
                    )
                }
                item {
                    StageCard(
                        "7–8. Exercice individuel & correction détaillée",
                        "${lesson.independentExerciseFr}\n\nCorrection : ${lesson.detailedCorrectionFr}",
                        VioletCore
                    )
                }

                // 9. Évaluation — Verified Interactive Activities
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "9. ÉVALUATION VÉRIFIÉE",
                            style = MaterialTheme.typography.labelLarge,
                            color = MagentaCore
                        )
                        TextButton(
                            onClick = { onAskProfessor("Aide-moi sur le module ${module.code} (${module.titleFr}) : ${lesson.titleFr}") },
                            modifier = Modifier.testTag("lesson_ask_prof_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text("Prof. IA", color = ElectricBlue)
                        }
                    }
                }

                items(activities, key = { it.id }) { activity ->
                    ActivityCard(
                        activity = activity,
                        feedback = feedback.takeIf { it.activityId == activity.id },
                        onSubmit = { answer, usedHint, seconds ->
                            onSubmitAnswer(activity, answer, usedHint, seconds)
                        }
                    )
                }

                // 5-Criterion Mastery Readout
                item {
                    ObsidianGlassCard(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                        borderColor = VioletCore.copy(alpha = 0.5f)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "MOTEUR DE MAÎTRISE — 5 CRITÈRES",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricBlue
                            )
                            CriterionBar("Exactitude", module.accuracy, ElectricBlue)
                            CriterionBar("Compréhension", module.comprehension, VioletCore)
                            CriterionBar("Autonomie", module.autonomy, StatusMastered)
                            CriterionBar("Application", module.application, MagentaCore)
                            CriterionBar("Stabilité", module.stability, StatusConsolidated)
                        }
                    }
                }

                feedback.remediation?.let { rem ->
                    item {
                        ObsidianGlassCard(
                            modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                            borderColor = StatusRemediation.copy(alpha = 0.6f)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "REMÉDIATION PERSONNALISÉE · ${rem.weakestCriterionFr.uppercase()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StatusRemediation
                                )
                                Text(
                                    text = rem.explanationFr,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextPrimary
                                )
                                rem.recommendedActions.forEach { action ->
                                    Text(
                                        text = "• $action",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }

                item { StageCard("10. Résumé", lesson.summaryFr, StatusConsolidated) }
                item { StageCard("11. Révision", lesson.revisionTipFr, ElectricBlue) }
            }
        }
    }
}

@Composable
private fun StageCard(
    heading: String,
    body: String,
    accent: androidx.compose.ui.graphics.Color
) {
    ObsidianGlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 680.dp),
        borderColor = accent.copy(alpha = 0.35f)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = heading.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = accent
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = TextPrimary
            )
        }
    }
}

@Composable
private fun ActivityCard(
    activity: ActivityEntity,
    feedback: LessonFeedbackState?,
    onSubmit: (String, Boolean, Int) -> Unit
) {
    val actType = runCatching { ActivityType.valueOf(activity.type) }.getOrDefault(ActivityType.NUMERIC)
    val options = remember(activity.optionsCsv) {
        activity.optionsCsv.split("|").map { it.trim() }.filter { it.isNotEmpty() }
    }
    var answerText by remember(activity.id) { mutableStateOf("") }
    var showHint by remember(activity.id) { mutableStateOf(false) }
    var elapsedSeconds by remember(activity.id) { mutableIntStateOf(0) }

    LaunchedEffect(activity.id) {
        while (true) {
            delay(1000)
            elapsedSeconds++
        }
    }

    ObsidianGlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 680.dp),
        borderColor = when (feedback?.verification?.isCorrect) {
            true -> StatusMastered.copy(alpha = 0.7f)
            false -> StatusRemediation.copy(alpha = 0.7f)
            null -> SurfaceStroke
        }
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = actType.labelFr.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = ElectricBlue
                )
                if (activity.timeLimitSeconds > 0) {
                    val remaining = (activity.timeLimitSeconds - elapsedSeconds).coerceAtLeast(0)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Timer,
                            contentDescription = "Chronomètre",
                            tint = if (remaining <= 10) StatusRemediation else StatusConsolidated,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "${remaining}s",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (remaining <= 10) StatusRemediation else StatusConsolidated
                        )
                    }
                }
            }

            Text(
                text = activity.promptFr,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )

            if (options.isNotEmpty()) {
                options.forEach { option ->
                    val selected = answerText == option
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) VioletCore.copy(alpha = 0.28f) else SurfaceElevated,
                        border = BorderStroke(
                            width = if (selected) 1.5.dp else 1.dp,
                            color = if (selected) MagentaCore else SurfaceStroke
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .clickable { answerText = option }
                    ) {
                        Box(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                            Text(text = option, color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            } else {
                OutlinedTextField(
                    value = answerText,
                    onValueChange = { answerText = it },
                    label = { Text("Votre réponse (ex : 12, 3/4, -3)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MagentaCore,
                        unfocusedBorderColor = SurfaceStroke,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("activity_input_${activity.id}")
                )
            }

            if (showHint) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(StatusConsolidated.copy(alpha = 0.14f))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Indice : ${activity.hintFr}",
                        style = MaterialTheme.typography.bodySmall,
                        color = StatusConsolidated
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = { showHint = true },
                    modifier = Modifier.testTag("activity_hint_${activity.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = StatusConsolidated,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Indice", color = StatusConsolidated)
                }
                GradientPrimaryButton(
                    text = "Vérifier",
                    enabled = answerText.isNotBlank(),
                    testTag = "activity_verify_${activity.id}",
                    onClick = { onSubmit(answerText, showHint, elapsedSeconds) },
                    modifier = Modifier.weight(1f),
                    height = 48.dp
                )
            }

            feedback?.verification?.let { result ->
                val color = if (result.isCorrect) StatusMastered else StatusRemediation
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(color.copy(alpha = 0.14f))
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (result.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                        contentDescription = null,
                        tint = color,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = result.feedbackFr,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = color
                        )
                        Text(
                            text = "Correction : ${activity.explanationFr}",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CriterionBar(
    label: String,
    value: Float,
    color: androidx.compose.ui.graphics.Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            Text("${(value * 100).toInt()} %", style = MaterialTheme.typography.labelSmall, color = color)
        }
        LinearProgressIndicator(
            progress = { value.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(50)),
            color = color,
            trackColor = SurfaceElevated
        )
    }
}
