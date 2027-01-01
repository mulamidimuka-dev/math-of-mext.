package com.example.ui.screens.curriculum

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonEntity
import com.example.data.local.ModuleEntity
import com.example.data.local.UserStatsEntity
import com.example.domain.engine.MasteryEngine
import com.example.domain.model.MasteryStatus
import com.example.ui.components.MasteryStatusPill
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.toColor
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore

private enum class CurriculumFilter(val labelFr: String) {
    ALL("Tous (24)"),
    UNLOCKED("Accessibles"),
    MEXT_CORE("Cœur MEXT")
}

// "Programme du jour" (31/12/2026) — réforme façon Brilliant/Duolingo : par défaut, l'écran
// Programme montre le calendrier jour par jour plutôt que la grille de 24 modules ; la grille
// reste disponible via le 2e onglet pour qui veut une vue d'ensemble ou réviser un module précis.
private enum class CurriculumViewMode(val labelFr: String) {
    DAILY_PROGRAM("Programme du jour"),
    MODULES("Vue par modules")
}

private enum class ProgramDayStatus { DONE, AVAILABLE, LOCKED }

/**
 * Un jour du calendrier est : DONE s'il a déjà été dépassé par la progression réelle, AVAILABLE
 * s'il est le tout prochain jour à faire (déverrouillage strictement linéaire, jamais basé sur
 * l'XP/niveau RPG), LOCKED sinon. `lastCompletedProgramDay` démarre à 0, donc le Jour 1 est
 * toujours AVAILABLE par défaut sur une installation neuve.
 */
private fun LessonEntity.programStatus(stats: UserStatsEntity): ProgramDayStatus = when {
    programDay <= stats.lastCompletedProgramDay -> ProgramDayStatus.DONE
    programDay == stats.lastCompletedProgramDay + 1 -> ProgramDayStatus.AVAILABLE
    else -> ProgramDayStatus.LOCKED
}

@Composable
fun CurriculumScreen(
    modules: List<ModuleEntity>,
    dailyProgram: List<LessonEntity>,
    stats: UserStatsEntity,
    onOpenModule: (String) -> Unit,
    onOpenLesson: (String, String) -> Unit
) {
    var viewMode by remember { mutableStateOf(CurriculumViewMode.DAILY_PROGRAM) }
    var filter by remember { mutableStateOf(CurriculumFilter.ALL) }
    var lockedNotice by remember { mutableStateOf<String?>(null) }

    val filteredModules = remember(modules, filter) {
        when (filter) {
            CurriculumFilter.ALL -> modules
            CurriculumFilter.UNLOCKED -> modules.filter { it.masteryStatus != MasteryStatus.LOCKED.name }
            CurriculumFilter.MEXT_CORE -> modules.filter { it.isMextCore }
        }
    }

    val groupedProgram = remember(dailyProgram) {
        dailyProgram
            .sortedBy { it.programDay }
            .groupBy { it.programMonth to it.programWeek }
            .toSortedMap(compareBy({ it.key.first }, { it.key.second }))
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionHeader(
                    kicker = "MATHS · ZÉRO ABSOLU → MEXT → PLUS ULTRA",
                    title = if (viewMode == CurriculumViewMode.DAILY_PROGRAM) "Programme du jour" else "Carte des compétences"
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CurriculumViewMode.entries.forEach { mode ->
                        FilterChip(
                            selected = viewMode == mode,
                            onClick = { viewMode = mode; lockedNotice = null },
                            label = { Text(mode.labelFr) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ElectricBlue.copy(alpha = 0.28f),
                                selectedLabelColor = TextPrimary,
                                containerColor = SurfaceCard,
                                labelColor = TextSecondary
                            ),
                            modifier = Modifier.testTag("curriculum_viewmode_${mode.name.lowercase()}")
                        )
                    }
                }

                if (viewMode == CurriculumViewMode.DAILY_PROGRAM) {
                    ObsidianGlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = ElectricBlue.copy(alpha = 0.45f),
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🔥", style = MaterialTheme.typography.headlineSmall)
                            Spacer(Modifier.width(10.dp))
                            Column {
                                val streak = stats.dailyStreak
                                Text(
                                    text = "$streak ${if (streak > 1) "jours de suite" else "jour"}",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Une leçon par jour, jamais sautée — direction la MEXT.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextMuted
                                )
                            }
                        }
                    }
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CurriculumFilter.entries.forEach { option ->
                            FilterChip(
                                selected = filter == option,
                                onClick = { filter = option },
                                label = { Text(option.labelFr) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = VioletCore.copy(alpha = 0.28f),
                                    selectedLabelColor = TextPrimary,
                                    containerColor = SurfaceCard,
                                    labelColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("curriculum_filter_${option.name.lowercase()}")
                            )
                        }
                    }
                }

                lockedNotice?.let { notice ->
                    ObsidianGlassCard(
                        borderColor = MagentaCore.copy(alpha = 0.55f),
                        contentPadding = PaddingValues(12.dp)
                    ) {
                        Text(
                            text = notice,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextPrimary
                        )
                    }
                }
            }
        }

        if (viewMode == CurriculumViewMode.DAILY_PROGRAM) {
            if (groupedProgram.isEmpty()) {
                item {
                    ObsidianGlassCard(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Text(
                            text = "Le calendrier jour par jour est en cours de construction (Mois 1 d'abord, puis la suite). " +
                                "En attendant, continue avec la Carte des compétences.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            } else {
                groupedProgram.forEach { (monthWeek, lessonsOfWeek) ->
                    item {
                        Text(
                            text = "Mois ${monthWeek.first} · Semaine ${monthWeek.second}",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = ElectricBlue,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                                .padding(top = 6.dp)
                        )
                    }
                    items(lessonsOfWeek, key = { "program_day_${it.id}" }) { lesson ->
                        val dayStatus = lesson.programStatus(stats)
                        val isLocked = dayStatus == ProgramDayStatus.LOCKED
                        val statusColor = when (dayStatus) {
                            ProgramDayStatus.DONE -> MasteryStatus.MASTERED.toColor()
                            ProgramDayStatus.AVAILABLE -> ElectricBlue
                            ProgramDayStatus.LOCKED -> TextMuted
                        }

                        ObsidianGlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            onClick = {
                                if (isLocked) {
                                    lockedNotice = "Termine d'abord les jours précédents avant \"${lesson.dayLabelFr.ifBlank { "Jour ${lesson.programDay}" }}\"."
                                } else {
                                    lockedNotice = null
                                    onOpenLesson(lesson.id, lesson.moduleId)
                                }
                            },
                            testTag = "program_day_card_${lesson.programDay}",
                            borderColor = if (isLocked) SurfaceElevated else statusColor.copy(alpha = 0.55f),
                            containerColor = if (isLocked) SurfaceCard.copy(alpha = 0.55f) else SurfaceCard.copy(alpha = 0.92f),
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(statusColor.copy(alpha = 0.18f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    when (dayStatus) {
                                        ProgramDayStatus.DONE -> Icon(
                                            imageVector = Icons.Rounded.Star,
                                            contentDescription = "Jour terminé",
                                            tint = statusColor,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        ProgramDayStatus.LOCKED -> Icon(
                                            imageVector = Icons.Rounded.Lock,
                                            contentDescription = "Jour verrouillé",
                                            tint = statusColor,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        ProgramDayStatus.AVAILABLE -> Text(
                                            text = "J${lesson.programDay}",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = statusColor
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = lesson.dayLabelFr.ifBlank { "Jour ${lesson.programDay}" },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ElectricBlue
                                    )
                                    Text(
                                        text = lesson.titleFr,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (isLocked) TextSecondary else TextPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            items(filteredModules, key = { it.id }) { module ->
                val status = runCatching { MasteryStatus.valueOf(module.masteryStatus) }
                    .getOrDefault(MasteryStatus.LOCKED)
                val isLocked = status == MasteryStatus.LOCKED
                val statusColor = status.toColor()
                val prereqs = MasteryEngine.parsePrerequisites(module.prerequisitesCsv)
                val weighted = (module.accuracy * 0.30f + module.comprehension * 0.25f +
                    module.autonomy * 0.15f + module.application * 0.20f + module.stability * 0.10f)

                ObsidianGlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    onClick = {
                        if (isLocked) {
                            lockedNotice = "${module.code} est verrouillé. Validez d’abord les prérequis : ${prereqs.joinToString(", ")}."
                        } else {
                            lockedNotice = null
                            onOpenModule(module.id)
                        }
                    },
                    testTag = "module_card_${module.code}",
                    borderColor = if (isLocked) SurfaceElevated else statusColor.copy(alpha = 0.55f),
                    containerColor = if (isLocked) SurfaceCard.copy(alpha = 0.55f) else SurfaceCard.copy(alpha = 0.92f),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Orbital Node Badge
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(statusColor.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isLocked) {
                                Icon(
                                    imageVector = Icons.Rounded.Lock,
                                    contentDescription = "Module verrouillé",
                                    tint = statusColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            } else {
                                Text(
                                    text = module.code,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = statusColor
                                )
                            }
                        }

                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = module.code,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ElectricBlue
                                    )
                                    if (module.isMextCore) {
                                        Spacer(Modifier.width(6.dp))
                                        Icon(
                                            imageVector = Icons.Rounded.Star,
                                            contentDescription = "Cœur MEXT",
                                            tint = MagentaCore,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                                MasteryStatusPill(status = status)
                            }
                            Text(
                                text = module.titleFr,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isLocked) TextSecondary else TextPrimary
                            )
                            Text(
                                text = module.subtitleFr,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextMuted
                            )
                            Spacer(Modifier.height(2.dp))
                            if (!isLocked && weighted > 0f) {
                                LinearProgressIndicator(
                                    progress = { weighted.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = statusColor,
                                    trackColor = SurfaceElevated
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = TextMuted,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "${module.estimatedMinutes} min",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextMuted
                                    )
                                }
                                if (prereqs.isNotEmpty()) {
                                    Text(
                                        text = "Préreq. : ${prereqs.joinToString(", ")}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextMuted
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
