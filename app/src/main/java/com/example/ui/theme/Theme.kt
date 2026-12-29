package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ProCardDarkColorScheme = darkColorScheme(
    primary = PitchVolt,
    onPrimary = ObsidianPitch,
    primaryContainer = PitchVoltContainer,
    onPrimaryContainer = PitchVolt,
    secondary = TrophyGold,
    onSecondary = ObsidianPitch,
    secondaryContainer = TrophyGoldContainer,
    onSecondaryContainer = TrophyGold,
    tertiary = BroadcastCyan,
    onTertiary = ObsidianPitch,
    tertiaryContainer = BroadcastCyanContainer,
    onTertiaryContainer = BroadcastCyan,
    error = MatchCoral,
    onError = ObsidianPitch,
    errorContainer = MatchCoralContainer,
    onErrorContainer = MatchCoral,
    background = ObsidianPitch,
    onBackground = ChalkWhite,
    surface = MidnightTunnel,
    onSurface = ChalkWhite,
    surfaceVariant = SlateDugout,
    onSurfaceVariant = MistGrey,
    surfaceContainerLowest = ObsidianPitch,
    surfaceContainerLow = MidnightTunnel,
    surfaceContainer = SlateDugout,
    surfaceContainerHigh = SteelRim,
    surfaceContainerHighest = BorderGlass,
    outline = BorderGlass,
    outlineVariant = SteelRim
)

val ProCardShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ProCardTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ProCardDarkColorScheme,
        typography = AppTypography,
        shapes = ProCardShapes,
        content = content
    )
}
