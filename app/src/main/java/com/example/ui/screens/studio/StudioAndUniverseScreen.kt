package com.example.ui.screens.studio

import android.annotation.SuppressLint
import android.net.Uri
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.curriculum.StudioCatalog
import com.example.data.local.AvatarProfileEntity
import com.example.domain.model.PerformanceTier
import com.example.ui.components.ObsidianGlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.StatusMastered
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore

@Composable
fun StudioAndUniverseScreen(
    avatars: List<AvatarProfileEntity>,
    performanceTier: PerformanceTier,
    voiceEnabled: Boolean,
    pendingSyncEvents: Int,
    onSelectAvatar: (String) -> Unit,
    onUpdateAvatar: (AvatarProfileEntity) -> Unit,
    onSelectPerformanceTier: (PerformanceTier) -> Unit,
    onToggleVoice: (Boolean) -> Unit
) {
    val activeAvatar = avatars.firstOrNull { it.isSelected } ?: avatars.firstOrNull()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 30.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                kicker = "MODULES SECONDAIRES · ARCHITECTURE EXTENSIBLE",
                title = "Avatar Studio & Univers",
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)
            )
        }

        // Offline WebGL2 / Babylon.js-ready 3D Viewport
        item {
            ObsidianGlassCard(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                borderColor = VioletCore.copy(alpha = 0.55f),
                contentPadding = PaddingValues(12.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "MOTEUR BABYLON.JS · PERSONNAGE 3D RÉEL",
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricBlue
                        )
                        Text(
                            text = activeAvatar?.displayName ?: "Professeur",
                            style = MaterialTheme.typography.labelSmall,
                            color = MagentaCore
                        )
                    }
                    BabylonPreviewWebView(
                        tier = performanceTier,
                        accentHex = activeAvatar?.accentColorHex ?: "#8B5CF6",
                        label = "${activeAvatar?.outfitName ?: "Modèle"} · Avatar 3D réel",
                        archetype = activeAvatar?.archetype ?: "Féminin",
                        hairStyle = activeAvatar?.hairStyle ?: "Cheveux longs",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Text(
                        text = "Le monde 3D n’est jamais requis pour accéder aux cours de mathématiques.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        }

        // Avatar Studio (ZEPETO-inspired profile persistence)
        item {
            ObsidianGlassCard(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Palette, contentDescription = null, tint = MagentaCore)
                        Spacer(Modifier.width(8.dp))
                        Text("Avatar Studio", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }

                    // Character Selector
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(avatars, key = { it.id }) { av ->
                            FilterChip(
                                selected = av.isSelected,
                                onClick = { onSelectAvatar(av.id) },
                                label = { Text("${av.displayName} (${av.archetype})") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MagentaCore.copy(alpha = 0.25f),
                                    selectedLabelColor = TextPrimary,
                                    containerColor = SurfaceCard,
                                    labelColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("avatar_chip_${av.id}")
                            )
                        }
                    }

                    activeAvatar?.let { current ->
                        Text("Couleur d’accent", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StudioCatalog.ACCENT_HEXES.forEach { hex ->
                                val parsedColor = runCatching { Color(android.graphics.Color.parseColor(hex)) }
                                    .getOrDefault(VioletCore)
                                val selected = current.accentColorHex.equals(hex, ignoreCase = true)
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(parsedColor)
                                        .border(
                                            width = if (selected) 3.dp else 1.dp,
                                            color = if (selected) TextPrimary else SurfaceStroke,
                                            shape = CircleShape
                                        )
                                        .clickable { onUpdateAvatar(current.copy(accentColorHex = hex)) }
                                )
                            }
                        }

                        OptionRow("Coiffure", StudioCatalog.HAIR_STYLES, current.hairStyle) {
                            onUpdateAvatar(current.copy(hairStyle = it))
                        }
                        OptionRow("Tenue", StudioCatalog.OUTFITS, current.outfitName) {
                            onUpdateAvatar(current.copy(outfitName = it))
                        }
                        OptionRow("Accessoire", StudioCatalog.ACCESSORIES, current.accessory) {
                            onUpdateAvatar(current.copy(accessory = it))
                        }
                        OptionRow("Pose", StudioCatalog.POSES, current.pose) {
                            onUpdateAvatar(current.copy(pose = it))
                        }
                        OptionRow("Expression", StudioCatalog.EXPRESSIONS, current.expression) {
                            onUpdateAvatar(current.copy(expression = it))
                        }
                    }
                }
            }
        }

        // Performance & Offline Mode
        item {
            ObsidianGlassCard(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                borderColor = ElectricBlue.copy(alpha = 0.4f)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Speed, contentDescription = null, tint = ElectricBlue)
                        Spacer(Modifier.width(8.dp))
                        Text("Performances & Hors ligne", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(PerformanceTier.entries) { tier ->
                            FilterChip(
                                selected = performanceTier == tier,
                                onClick = { onSelectPerformanceTier(tier) },
                                label = { Text(tier.labelFr) },
                                modifier = Modifier.testTag("perf_tier_${tier.name.lowercase()}")
                            )
                        }
                    }
                    Text(performanceTier.descriptionFr, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Synthèse vocale du Professeur", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                            Text("Voix Android native (non enregistrée par un humain).", style = MaterialTheme.typography.bodySmall, color = TextMuted)
                        }
                        Switch(checked = voiceEnabled, onCheckedChange = onToggleVoice)
                    }
                    Text(
                        text = "Base Room hors ligne active · $pendingSyncEvents événement(s) en attente de synchronisation future.",
                        style = MaterialTheme.typography.labelSmall,
                        color = StatusMastered
                    )
                }
            }
        }

        // 4 Hybrid Universe Environments
        item {
            ObsidianGlassCard(modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Public, contentDescription = null, tint = VioletCore)
                        Spacer(Modifier.width(8.dp))
                        Text("Univers Hybride (4 mondes)", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    StudioCatalog.ENVIRONMENTS.forEach { env ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(SurfaceCard)
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(env.name, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                                Text(env.statusFr, style = MaterialTheme.typography.labelSmall, color = ElectricBlue)
                            }
                            Text(env.subtitleFr, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Text("Modes : ${env.modes.joinToString(" · ")}", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                        }
                    }
                }
            }
        }

        // Secondary Learning Tracks
        item {
            ObsidianGlassCard(modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Code, contentDescription = null, tint = MagentaCore)
                        Spacer(Modifier.width(8.dp))
                        Text("Parcours secondaires", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    StudioCatalog.SECONDARY_TRACKS.forEach { track ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.nameFr, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                                Text(track.descriptionFr, style = MaterialTheme.typography.bodySmall, color = TextMuted)
                            }
                            Text(track.statusFr, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                    }
                }
            }
        }

        // Social & Messaging Architecture Status
        item {
            ObsidianGlassCard(modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Forum, contentDescription = null, tint = ElectricBlue)
                        Spacer(Modifier.width(8.dp))
                        Text("Social & Messagerie (Phase cloud)", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    Text(
                        text = "Architecture prévue : profils, amis, messagerie chiffrée, messages vocaux, groupes d’étude, blocage/signalement et mode réseau local. Aucune conversation fictive n’est affichée avant le raccordement Firestore/Auth.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun OptionRow(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = TextSecondary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(options) { opt ->
                FilterChip(
                    selected = opt == selected,
                    onClick = { onSelect(opt) },
                    label = { Text(opt, style = MaterialTheme.typography.bodySmall) }
                )
            }
        }
    }
}

/**
 * Correspondance entre les choix cosmétiques du Studio (libellés FR affichés
 * à l'écran) et les vraies clés de fichiers GLTF embarquées dans
 * app/src/main/assets/avatar3d/models/. Introduite le 29/12/2026 quand les
 * personnages réels (Superhero_Male/Female_FullBody + coiffures issues de la
 * bibliothèque d'assets BGS, trouvées sur Dropbox) ont remplacé l'ancien
 * placeholder Canvas2D — avant cette date, "hairStyle" n'était qu'un texte
 * cosmétique qui ne chargeait jamais rien de réel en 3D.
 *
 * Il n'existe pas de corps "Neutre" dans la bibliothèque d'assets (seulement
 * masculin/féminin) : l'archétype "Neutre" retombe sur le corps féminin par
 * défaut, faute d'un troisième modèle — c'est un choix technique assumé, pas
 * une tentative de faire croire qu'un 3e modèle existe.
 */
private fun archetypeToGenderKey(archetype: String): String =
    if (archetype.equals("Masculin", ignoreCase = true)) "male" else "female"

private fun archetypeToBrowKey(archetype: String): String =
    if (archetype.equals("Féminin", ignoreCase = true)) "eyebrows_female" else "eyebrows_regular"

private fun hairStyleToAssetKey(hairStyle: String): String = when (hairStyle) {
    "Rasé structuré" -> "hair_buzzed"
    "Rasé court (coupe féminine)" -> "hair_buzzed_female"
    "Cheveux longs" -> "hair_long"
    "Chignon haut" -> "hair_buns"
    else -> "hair_long" // libellé inconnu (ancien profil persisté avant ce changement) : repli raisonnable plutôt qu'un écran vide
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun BabylonPreviewWebView(
    tier: PerformanceTier,
    accentHex: String,
    label: String,
    archetype: String,
    hairStyle: String,
    modifier: Modifier = Modifier
) {
    val encodedAccent = Uri.encode(accentHex)
    val encodedLabel = Uri.encode(label)
    val genderKey = archetypeToGenderKey(archetype)
    val hairKey = hairStyleToAssetKey(hairStyle)
    val browKey = archetypeToBrowKey(archetype)
    val url = "file:///android_asset/babylon_preview.html" +
        "?tier=${tier.name}&accent=$encodedAccent&label=$encodedLabel" +
        "&gender=$genderKey&hair=$hairKey&brow=$browKey"

    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                // Fix du 29/12/2026 : depuis Android 11 (API 30), ces deux accès sont
                // désactivés par défaut. Babylon.js charge les modèles GLTF/BIN voisins
                // via des requêtes JS internes sur file:///android_asset/avatar3d/models/ —
                // sans ces deux lignes, Android bloque silencieusement ce chargement
                // (page visible, bouton actifs, mais aucun personnage 3D ne s'affiche).
                settings.allowFileAccessFromFileURLs = true
                settings.allowUniversalAccessFromFileURLs = true
                webViewClient = WebViewClient()
                setBackgroundColor(android.graphics.Color.parseColor("#070510"))
                loadUrl(url)
            }
        },
        update = { webView ->
            if (webView.url != url) {
                webView.loadUrl(url)
            }
        }
    )
}
