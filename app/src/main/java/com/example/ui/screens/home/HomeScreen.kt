package com.example.ui.screens.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.MasteryStatus
import com.example.ui.components.AvatarRingBadge
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.components.MasteryStatusPill
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.StatusConsolidated
import com.example.ui.theme.StatusMastered
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore
import com.example.ui.viewmodel.AppShellState

@Composable
fun HomeScreen(
    state: AppShellState,
    onOpenModule: (String) -> Unit,
    onOpenCurriculum: () -> Unit,
    onOpenProfessor: () -> Unit,
    onOpenDiagnostic: () -> Unit,
    onOpenMext: () -> Unit
) {
    val totalModules = state.modules.size.coerceAtLeast(24)
    val academicProgress = state.masteredCount.toFloat() / totalModules.toFloat()
    val xpInLevel = state.stats.xp % 150
    val nextModule = state.nextRecommendedModule

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "ALL MIGHT ACADEMY · BY MULAMI",
                        style = MaterialTheme.typography.labelSmall,
                        color = MagentaCore
                    )
                    Text(
                        text = "MATHEMATICS INFINITE",
                        style = MaterialTheme.typography.headlineLarge,
                        color = TextPrimary
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(StatusMastered.copy(alpha = 0.16f))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.CloudDone,
                            contentDescription = "Mode hors ligne actif",
                            tint = StatusMastered,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = "Hors ligne",
                            style = MaterialTheme.typography.labelSmall,
                            color = StatusMastered
                        )
                    }
                }
            }
        }

        // Priority 1 Hero Card: Next Course
        item {
            ObsidianGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                borderColor = VioletCore.copy(alpha = 0.65f),
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "PRIORITÉ MATHÉMATIQUES",
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricBlue
                        )
                        nextModule?.let {
                            MasteryStatusPill(
                                status = runCatching { MasteryStatus.valueOf(it.masteryStatus) }
                                    .getOrDefault(MasteryStatus.AVAILABLE)
                            )
                        }
                    }

                    Text(
                        text = nextModule?.let { "${it.code} · ${it.titleFr}" } ?: "Module 00 · Introduction",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = nextModule?.subtitleFr ?: "Commencez votre parcours vers l’examen MEXT.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    GradientPrimaryButton(
                        text = "Reprendre la leçon",
                        leadingIcon = Icons.Rounded.PlayArrow,
                        testTag = "home_resume_button",
                        onClick = { nextModule?.let { onOpenModule(it.id) } ?: onOpenCurriculum() },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Dual Independent Progressions: Academic vs RPG
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionHeader(
                    kicker = "HIÉRARCHIE STRICTE",
                    title = "Deux progressions indépendantes"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Academic Progression
                    ObsidianGlassCard(
                        modifier = Modifier.weight(1f),
                        borderColor = ElectricBlue.copy(alpha = 0.5f),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.School,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "ACADÉMIQUE",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricBlue
                            )
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(68.dp)) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    drawArc(
                                        color = SurfaceElevated,
                                        startAngle = 0f,
                                        sweepAngle = 360f,
                                        useCenter = false,
                                        style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                                    )
                                    drawArc(
                                        brush = Brush.sweepGradient(listOf(ElectricBlue, VioletCore)),
                                        startAngle = -90f,
                                        sweepAngle = (academicProgress * 360f).coerceAtLeast(10f),
                                        useCenter = false,
                                        style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                                    )
                                }
                                Text(
                                    text = "${state.masteredCount}/$totalModules",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary
                                )
                            }
                            Text(
                                text = "Rang ${state.academicRank.code}",
                                style = MaterialTheme.typography.labelLarge,
                                color = TextPrimary
                            )
                            Text(
                                text = state.academicRank.titleFr,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextMuted
                            )
                        }
                    }

                    // RPG Progression (cannot unlock lessons!)
                    ObsidianGlassCard(
                        modifier = Modifier.weight(1f),
                        borderColor = MagentaCore.copy(alpha = 0.45f),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = MagentaCore,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "LUDIQUE / RPG",
                                style = MaterialTheme.typography.labelSmall,
                                color = MagentaCore
                            )
                            Text(
                                text = "NV. ${state.stats.rpgLevel}",
                                style = MaterialTheme.typography.displayMedium,
                                color = TextPrimary
                            )
                            LinearProgressIndicator(
                                progress = { xpInLevel / 150f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = MagentaCore,
                                trackColor = SurfaceElevated
                            )
                            Text(
                                text = "${state.stats.xp} XP · ${state.stats.rpgTitle}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                            Text(
                                text = "N’ouvre pas les cours",
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusConsolidated
                            )
                        }
                    }
                }
            }
        }

        // AI Professor Quick Card
        item {
            ObsidianGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                onClick = onOpenProfessor,
                testTag = "home_professor_card",
                borderColor = VioletCore.copy(alpha = 0.55f),
                contentPadding = PaddingValues(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    AvatarRingBadge(
                        resId = R.drawable.img_professor_avatar,
                        contentDescription = stringResource(R.string.cd_professor_avatar),
                        size = 56.dp
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Professeur Intelligent",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Posez une question de maths ou demandez une correction étape par étape.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = ElectricBlue
                    )
                }
            }
        }

        // Diagnostic & MEXT shortcuts
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ObsidianGlassCard(
                    modifier = Modifier.weight(1f),
                    onClick = onOpenDiagnostic,
                    testTag = "home_diagnostic_card",
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.Timeline,
                            contentDescription = null,
                            tint = ElectricBlue
                        )
                        Text(
                            text = "Diagnostic",
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary
                        )
                        Text(
                            text = state.preferences.diagnosticLevelFr,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted,
                            maxLines = 2
                        )
                    }
                }
                ObsidianGlassCard(
                    modifier = Modifier.weight(1f),
                    onClick = onOpenMext,
                    testTag = "home_mext_card",
                    borderColor = MagentaCore.copy(alpha = 0.45f),
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.School,
                            contentDescription = null,
                            tint = MagentaCore
                        )
                        Text(
                            text = "Examens MEXT",
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary
                        )
                        Text(
                            text = "Modules 19–20 & arène chrono",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted,
                            maxLines = 2
                        )
                    }
                }
            }
        }

        // Stats Footer
        item {
            ObsidianGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    MiniStat("Réussites", state.stats.totalCorrectAnswers.toString())
                    MiniStat("Exercices", state.stats.totalExercisesCompleted.toString())
                    MiniStat("En attente sync", state.stats.pendingSyncEvents.toString())
                }
            }
        }
    }
}

@Composable
private fun MiniStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = ElectricBlue
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextMuted
        )
    }
}
