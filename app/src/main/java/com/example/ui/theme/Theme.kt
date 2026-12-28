package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val MathOfMextDarkScheme = darkColorScheme(
    primary = VioletCore,
    onPrimary = TextPrimary,
    primaryContainer = VioletDeep,
    onPrimaryContainer = VioletBright,
    secondary = MagentaCore,
    onSecondary = TextPrimary,
    secondaryContainer = MagentaDeep,
    onSecondaryContainer = MagentaBright,
    tertiary = ElectricBlue,
    onTertiary = ObsidianVoid,
    tertiaryContainer = BlueDeep,
    onTertiaryContainer = SapphireBlue,
    background = ObsidianVoid,
    onBackground = TextPrimary,
    surface = MidnightSurface,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = ObsidianVoid,
    surfaceContainerLow = MidnightSurface,
    surfaceContainer = SurfaceCard,
    surfaceContainerHigh = SurfaceElevated,
    surfaceContainerHighest = SurfaceHighest,
    outline = SurfaceStroke,
    outlineVariant = SurfaceElevated,
    error = StatusRemediation,
    onError = TextPrimary
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun MathOfMextTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MathOfMextDarkScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
