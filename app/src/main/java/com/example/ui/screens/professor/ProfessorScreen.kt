package com.example.ui.screens.professor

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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ChatMessageEntity
import com.example.domain.model.ProfessorMood
import com.example.ui.components.AvatarRingBadge
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.StatusMastered
import com.example.ui.theme.StatusRemediation
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore
import com.example.ui.viewmodel.ProfessorUiState

private val QUICK_PROMPTS = listOf(
    "Explique-moi le discriminant Δ",
    "Comment réussir la trigonométrie MEXT ?",
    "Donne-moi un exercice de fractions",
    "Astuce pour intégrer x² rapidement"
)

@Composable
fun ProfessorScreen(
    messages: List<ChatMessageEntity>,
    aiState: ProfessorUiState,
    mood: ProfessorMood,
    voiceEnabled: Boolean,
    prefillPrompt: String?,
    onPrefillConsumed: () -> Unit,
    onSendQuestion: (String, Boolean) -> Unit,
    onSpeakMessage: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onClearHistory: () -> Unit,
    onDismissError: () -> Unit
) {
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(prefillPrompt) {
        if (!prefillPrompt.isNullOrBlank()) {
            input = prefillPrompt
            onPrefillConsumed()
        }
    }

    LaunchedEffect(messages.size, aiState) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem((messages.size - 1).coerceAtLeast(0))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .padding(horizontal = 16.dp)
    ) {
        // Header
        ObsidianGlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            borderColor = VioletCore.copy(alpha = 0.55f),
            contentPadding = PaddingValues(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AvatarRingBadge(
                    resId = R.drawable.img_professor_avatar,
                    contentDescription = stringResource(R.string.cd_professor_avatar),
                    size = 52.dp
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Professeur IA · MEXT",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "État : ${mood.labelFr} · Voix par synthèse vocale",
                        style = MaterialTheme.typography.bodySmall,
                        color = ElectricBlue
                    )
                }
                IconButton(
                    onClick = onStopSpeaking,
                    modifier = Modifier.testTag("prof_stop_voice_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Stop,
                        contentDescription = "Arrêter la synthèse vocale",
                        tint = TextSecondary
                    )
                }
                IconButton(
                    onClick = onClearHistory,
                    modifier = Modifier.testTag("prof_clear_chat_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Effacer l’historique",
                        tint = TextMuted
                    )
                }
            }
        }

        // Chat Stream
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (messages.isEmpty() && aiState is ProfessorUiState.Idle) {
                item {
                    ObsidianGlassCard(contentPadding = PaddingValues(18.dp)) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Bienvenue dans votre espace de mentorat",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "Posez n’importe quelle question sur les modules 00 à 20 ou la préparation MEXT. Chaque égalité numérique simple est auditée par le moteur déterministe.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            items(messages, key = { it.id }) { msg ->
                val isUser = msg.role == "user"
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    ObsidianGlassCard(
                        modifier = Modifier.widthIn(max = 310.dp),
                        borderColor = if (isUser) MagentaCore.copy(alpha = 0.55f) else SurfaceStroke,
                        containerColor = if (isUser) VioletCore.copy(alpha = 0.25f) else SurfaceCard,
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = msg.contentFr,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                            if (!isUser) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    msg.verifiedBadge?.let { badge ->
                                        val isWarn = badge.startsWith("Alerte")
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Rounded.Verified,
                                                contentDescription = null,
                                                tint = if (isWarn) StatusRemediation else StatusMastered,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(
                                                text = badge,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (isWarn) StatusRemediation else StatusMastered
                                            )
                                        }
                                    } ?: Spacer(Modifier.width(1.dp))

                                    IconButton(
                                        onClick = { onSpeakMessage(msg.contentFr) },
                                        modifier = Modifier.testTag("prof_speak_msg_${msg.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.RecordVoiceOver,
                                            contentDescription = "Lire par synthèse vocale",
                                            tint = ElectricBlue,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            when (aiState) {
                ProfessorUiState.Loading -> item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = MagentaCore,
                            strokeWidth = 2.dp
                        )
                        Text(
                            text = "Le Professeur réfléchit avec rigueur…",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }

                is ProfessorUiState.Streaming -> item {
                    ObsidianGlassCard(
                        borderColor = ElectricBlue.copy(alpha = 0.5f),
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Text(
                            text = aiState.partialText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                    }
                }

                is ProfessorUiState.Error -> item {
                    ObsidianGlassCard(
                        borderColor = StatusRemediation.copy(alpha = 0.7f),
                        onClick = onDismissError,
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Erreur Professeur IA",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = StatusRemediation
                            )
                            Text(
                                text = aiState.messageFr,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary
                            )
                        }
                    }
                }

                ProfessorUiState.Idle -> Unit
            }
        }

        // Quick Math Prompts
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            items(QUICK_PROMPTS) { prompt ->
                AssistChip(
                    onClick = { onSendQuestion(prompt, voiceEnabled) },
                    label = { Text(prompt, maxLines = 1, style = MaterialTheme.typography.bodySmall) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = SurfaceElevated,
                        labelColor = TextSecondary
                    )
                )
            }
        }

        Spacer(Modifier.height(6.dp))

        // Composer
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                placeholder = { Text("Posez votre question de maths…", color = TextMuted) },
                maxLines = 3,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MagentaCore,
                    unfocusedBorderColor = SurfaceStroke,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    focusedContainerColor = SurfaceCard,
                    unfocusedContainerColor = SurfaceCard
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("prof_input_field")
            )
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(VioletCore),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    enabled = input.isNotBlank() && aiState !is ProfessorUiState.Loading && aiState !is ProfessorUiState.Streaming,
                    onClick = {
                        val toSend = input
                        input = ""
                        onSendQuestion(toSend, voiceEnabled)
                    },
                    modifier = Modifier.testTag("prof_send_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = stringResource(R.string.action_send),
                        tint = TextPrimary
                    )
                }
            }
        }
    }
}
