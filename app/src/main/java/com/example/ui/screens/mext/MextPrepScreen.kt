package com.example.ui.screens.mext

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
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
import com.example.data.local.ModuleEntity
import com.example.domain.engine.DeterministicMathEngine
import com.example.domain.model.AcademicRanks
import com.example.domain.model.MasteryStatus
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.components.MasteryStatusPill
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.components.SectionHeader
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
import kotlinx.coroutines.delay

private data class ArenaChallenge(
    val title: String,
    val prompt: String,
    val answer: String,
    val tip: String
)

private val ARENA_DRILLS = listOf(
    ArenaChallenge("Sprint Logarithmique", "log₂(64) + 3² = ?", "15", "2⁶ = 64 donc 6 + 9 = 15."),
    ArenaChallenge("Trigonométrie Exacte", "2·sin(30°) + tan(45°) = ?", "2", "2(1/2) + 1 = 2."),
    ArenaChallenge("Somme de Gauss", "1 + 2 + … + 15 = ?", "120", "15 × 16 / 2 = 120."),
    ArenaChallenge("Dérivée Rapide", "Pour f(x) = x³ − 2x, f’(2) = ?", "10", "3(2²) − 2 = 10."),
    ArenaChallenge("Intégrale MEXT", "∫₀³ 2x dx = ?", "9", "[x²]₀³ = 9.")
)

@Composable
fun MextPrepScreen(
    modules: List<ModuleEntity>,
    masteredCount: Int,
    onOpenModule: (String) -> Unit
) {
    val mextModules = remember(modules) {
        modules.filter { it.id == "MOD_19" || it.id == "MOD_20" }
    }
    var drillIdx by remember { mutableIntStateOf(0) }
    var answer by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }
    var secondsLeft by remember(drillIdx) { mutableIntStateOf(60) }
    var score by remember { mutableIntStateOf(0) }

    val drill = ARENA_DRILLS[drillIdx % ARENA_DRILLS.size]

    LaunchedEffect(drillIdx, feedback) {
        if (feedback == null) {
            while (secondsLeft > 0) {
                delay(1000)
                secondsLeft--
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                kicker = "PRÉPARATION SPÉCIFIQUE",
                title = "Examens MEXT & Arène",
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
            )
        }

        // Timed Math Arena Card
        item {
            ObsidianGlassCard(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                borderColor = MagentaCore.copy(alpha = 0.65f),
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Bolt, contentDescription = null, tint = MagentaCore)
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "MATH ARENA · ${drill.title.uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MagentaCore
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, tint = StatusConsolidated, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "${secondsLeft}s · $score pts",
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusConsolidated
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(SurfaceElevated)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = drill.prompt,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = ElectricBlue
                        )
                    }

                    OutlinedTextField(
                        value = answer,
                        onValueChange = { answer = it },
                        label = { Text("Réponse exacte") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MagentaCore,
                            unfocusedBorderColor = SurfaceStroke,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("mext_arena_input")
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        GradientPrimaryButton(
                            text = if (feedback == null) "Vérifier" else "Défi suivant",
                            testTag = "mext_arena_action_button",
                            onClick = {
                                if (feedback == null) {
                                    val res = DeterministicMathEngine.verifyAnswer(answer, drill.answer)
                                    if (res.isCorrect) score += 10
                                    feedback = res.isCorrect to "${res.feedbackFr} ${drill.tip}"
                                } else {
                                    drillIdx++
                                    answer = ""
                                    feedback = null
                                }
                            },
                            modifier = Modifier.weight(1f),
                            height = 48.dp
                        )
                    }

                    feedback?.let { (ok, msg) ->
                        val color = if (ok) StatusMastered else StatusRemediation
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodySmall,
                            color = color
                        )
                    }

                    Text(
                        text = "Exercices originaux inspirés du format officiel MEXT (sans calculatrice).",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        }

        // Core MEXT Modules 19 & 20
        items(mextModules, key = { it.id }) { mod ->
            val st = runCatching { MasteryStatus.valueOf(mod.masteryStatus) }
                .getOrDefault(MasteryStatus.LOCKED)
            ObsidianGlassCard(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                onClick = if (st != MasteryStatus.LOCKED) ({ onOpenModule(mod.id) }) else null,
                borderColor = VioletCore.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(mod.code, style = MaterialTheme.typography.labelSmall, color = ElectricBlue)
                        Text(mod.titleFr, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text(mod.subtitleFr, style = MaterialTheme.typography.bodySmall, color = TextMuted)
                    }
                    MasteryStatusPill(st)
                }
            }
        }

        // Academic Rank Ladder
        item {
            ObsidianGlassCard(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.School, contentDescription = null, tint = ElectricBlue)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Échelle des rangs académiques MEXT",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                    }
                    AcademicRanks.ALL.forEach { rank ->
                        val unlocked = masteredCount >= rank.minMasteredModules
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = if (unlocked) StatusMastered else TextMuted.copy(alpha = 0.4f),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "${rank.code} · ${rank.titleFr}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (unlocked) TextPrimary else TextMuted
                                )
                            }
                            Text(
                                text = "${rank.minMasteredModules}/23",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (unlocked) StatusMastered else TextMuted
                            )
                        }
                    }
                }
            }
        }
    }
}
