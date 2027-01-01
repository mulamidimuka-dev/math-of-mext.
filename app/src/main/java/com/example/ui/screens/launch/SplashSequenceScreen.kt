package com.example.ui.screens.launch

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.BundledArtworkImage
import com.example.ui.components.CosmicObsidianBackground
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore
import kotlinx.coroutines.delay

/**
 * Exact 5-step launch sequence executed once (no infinite repeating intro animation):
 * 1. Animated emblem
 * 2. BLIZZARD GAME STUDIO + ALL MIGHT ACADEMY presentation
 * 3. MATHEMATICS INFINITE title
 * 4. BY MULAMI signature
 * 5. CONTINUER button
 */
@Composable
fun SplashSequenceScreen(
    onContinue: () -> Unit
) {
    var stage by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        delay(220)
        stage = 1 // 1. Emblem logo
        delay(550)
        stage = 2 // 2. BLIZZARD GAME STUDIO
        delay(500)
        stage = 3 // 3. MATHEMATICS INFINITE
        delay(420)
        stage = 4 // 4. BY MULAMI
        delay(380)
        stage = 5 // 5. CONTINUER
    }

    val logoScale by animateFloatAsState(
        targetValue = if (stage >= 1) 1f else 0.72f,
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "logo_scale"
    )

    CosmicObsidianBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 28.dp, vertical = 32.dp)
                .widthIn(max = 520.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(Modifier.weight(1f))

            // 1. Animated Emblem
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(196.dp)
                    .scale(logoScale)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val radius = size.minDimension / 2f
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                VioletCore.copy(alpha = 0.42f),
                                MagentaCore.copy(alpha = 0.14f),
                                Color.Transparent
                            )
                        ),
                        radius = radius
                    )
                    drawCircle(
                        brush = Brush.linearGradient(
                            colors = listOf(ElectricBlue, VioletCore, MagentaCore),
                            start = Offset(0f, 0f),
                            end = Offset(size.width, size.height)
                        ),
                        radius = radius * 0.84f,
                        style = Stroke(width = 2.5f)
                    )
                    drawCircle(
                        color = VioletCore.copy(alpha = 0.35f),
                        radius = radius * 0.72f,
                        style = Stroke(width = 1.2f)
                    )
                }
                BundledArtworkImage(
                    resId = R.drawable.img_app_icon_fg,
                    contentDescription = stringResource(R.string.cd_brand_emblem),
                    modifier = Modifier
                        .size(124.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(Modifier.height(34.dp))

            // 2. Studio + Academy (31/12/2026 : ajout de "ALL MIGHT ACADEMY" — la plateforme
            // pédagogique au-dessus du produit "MATHEMATICS INFINITE" — sans renuméroter les
            // étapes de la séquence, juste empilé sous BLIZZARD GAME STUDIO)
            AnimatedVisibility(
                visible = stage >= 2,
                enter = fadeIn(tween(380)) + slideInVertically(tween(380)) { 18 }
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.brand_studio),
                        style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 3.2.sp),
                        color = ElectricBlue,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.brand_academy),
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 2.4.sp),
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // 3. MATHEMATICS INFINITE
            AnimatedVisibility(
                visible = stage >= 3,
                enter = fadeIn(tween(420)) + slideInVertically(tween(420)) { 22 }
            ) {
                Text(
                    text = stringResource(R.string.brand_title),
                    style = MaterialTheme.typography.displayLarge.copy(
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(10.dp))

            // 4. BY MULAMI + Slogan
            AnimatedVisibility(
                visible = stage >= 4,
                enter = fadeIn(tween(380))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.brand_author),
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 4.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MagentaCore,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.brand_slogan),
                        style = MaterialTheme.typography.bodySmall.copy(letterSpacing = 1.4.sp),
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.weight(1.2f))

            // 5. CONTINUER button
            AnimatedVisibility(
                visible = stage >= 5,
                enter = fadeIn(tween(350)) + slideInVertically(tween(350)) { 28 }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GradientPrimaryButton(
                        text = stringResource(R.string.action_continue),
                        onClick = onContinue,
                        testTag = "splash_continue_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Mathématiques · MEXT · Professeur IA",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        }
    }
}
