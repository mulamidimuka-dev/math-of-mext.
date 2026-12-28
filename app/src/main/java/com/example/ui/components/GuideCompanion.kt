package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.model.GuideCompanionState
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.StatusMastered
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore

/**
 * The persistent, Brilliant-style "Guide" companion: one card that always tells the user where they
 * are in the Zéro Absolu → Plus Ultra path and where to go next. Mounted once at the app-shell level
 * (MainActivity) so it stays visible across every tab, not just the Home screen.
 */
@Composable
fun GuideCompanionCard(
    guide: GuideCompanionState?,
    onContinue: () -> Unit,
    onConfirmReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (guide == null) return
    var showResetDialog by remember { mutableStateOf(false) }

    ObsidianGlassCard(
        modifier = modifier.fillMaxWidth(),
        borderColor = if (guide.isEverythingMastered) StatusMastered.copy(alpha = 0.6f) else ElectricBlue.copy(alpha = 0.5f),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onContinue),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(VioletCore, ElectricBlue, MagentaCore))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = "Guide",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "GUIDE · ${guide.phase.code} · ${guide.phase.titleFr}",
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricBlue,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = guide.headlineFr,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = guide.detailFr,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(8.dp))
                if (!guide.isEverythingMastered) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = "Continuer",
                        tint = ElectricBlue
                    )
                }
            }

            if (!guide.isFreshStart && !guide.isEverythingMastered) {
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { guide.progressInPhase },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(50)),
                    color = ElectricBlue,
                    trackColor = SurfaceElevated
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = { showResetDialog = true }) {
                    Text(
                        text = "↺ Recommencer à zéro",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Tout remettre à zéro ?") },
            text = {
                Text(
                    "Toute ta progression académique ET ton niveau RPG seront réinitialisés. " +
                        "Tu repartiras du tout premier module (M00), exactement comme un pré-débutant. " +
                        "Cette action est irréversible."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showResetDialog = false
                    onConfirmReset()
                }) {
                    Text("Oui, recommencer à zéro")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Annuler")
                }
            }
        )
    }
}
