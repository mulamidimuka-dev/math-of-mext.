package com.example.ui.screens.onboarding

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.BundledArtworkImage
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MagentaCore
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletCore
import kotlinx.coroutines.launch

private data class OnboardingPageData(
    val kickerRes: Int,
    val titleRes: Int,
    val bodyRes: Int,
    val badgeText: String,
    @DrawableRes val imageRes: Int
)

private val ONBOARDING_PAGES = listOf(
    OnboardingPageData(
        kickerRes = R.string.onboarding_1_kicker,
        titleRes = R.string.onboarding_1_title,
        bodyRes = R.string.onboarding_1_body,
        badgeText = "24 MODULES · NIVEAU 0 → MEXT",
        imageRes = R.drawable.img_onboarding_pathway
    ),
    OnboardingPageData(
        kickerRes = R.string.onboarding_2_kicker,
        titleRes = R.string.onboarding_2_title,
        bodyRes = R.string.onboarding_2_body,
        badgeText = "5 CRITÈRES DE MAÎTRISE",
        imageRes = R.drawable.img_onboarding_visual
    ),
    OnboardingPageData(
        kickerRes = R.string.onboarding_3_kicker,
        titleRes = R.string.onboarding_3_title,
        bodyRes = R.string.onboarding_3_body,
        badgeText = "IA + VÉRIFICATION DÉTERMINISTE",
        imageRes = R.drawable.img_onboarding_ai
    )
)

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { ONBOARDING_PAGES.size })
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianVoid)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { pageIndex ->
            val page = ONBOARDING_PAGES[pageIndex]
            Box(modifier = Modifier.fillMaxSize()) {
                // Full-bleed 3D artwork
                BundledArtworkImage(
                    resId = page.imageRes,
                    contentDescription = stringResource(R.string.cd_onboarding_visual),
                    modifier = Modifier.fillMaxSize()
                )
                // Atmospheric bottom gradient scrim
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.0f to ObsidianVoid.copy(alpha = 0.45f),
                                0.45f to Color.Transparent,
                                0.62f to ObsidianVoid.copy(alpha = 0.78f),
                                1.0f to ObsidianVoid
                            )
                        )
                )
                // Copy block anchored cleanly above bottom controls
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .widthIn(max = 560.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(bottom = 148.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(VioletCore.copy(alpha = 0.25f))
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = page.badgeText,
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                            color = ElectricBlue
                        )
                    }
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = stringResource(page.kickerRes),
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 2.4.sp),
                        color = MagentaCore,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = stringResource(page.titleRes),
                        style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(page.bodyRes),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Top Skip Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "MATHEMATICS INFINITE",
                style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.5.sp),
                color = TextPrimary.copy(alpha = 0.85f)
            )
            TextButton(
                onClick = onFinished,
                modifier = Modifier.testTag("onboarding_skip_button")
            ) {
                Text(
                    text = stringResource(R.string.action_skip),
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary
                )
            }
        }

        // Bottom Controls & Progress Indicators
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = 560.dp)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(ONBOARDING_PAGES.size) { idx ->
                    val selected = pagerState.currentPage == idx
                    val width by animateDpAsState(if (selected) 28.dp else 8.dp, label = "dot_w")
                    val color by animateColorAsState(
                        if (selected) MagentaCore else SurfaceStroke,
                        label = "dot_c"
                    )
                    Box(
                        modifier = Modifier
                            .height(8.dp)
                            .width(width)
                            .clip(CircleShape)
                            .background(color)
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (pagerState.currentPage > 0) {
                    OutlinedButton(
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage - 1)
                            }
                        },
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .height(54.dp)
                            .testTag("onboarding_prev_button")
                    ) {
                        Text(
                            text = stringResource(R.string.action_previous),
                            color = TextPrimary,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
                val isLast = pagerState.currentPage == ONBOARDING_PAGES.lastIndex
                GradientPrimaryButton(
                    text = if (isLast) stringResource(R.string.action_start) else stringResource(R.string.action_next),
                    onClick = {
                        if (isLast) {
                            onFinished()
                        } else {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        }
                    },
                    testTag = if (isLast) "onboarding_start_button" else "onboarding_next_button",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
