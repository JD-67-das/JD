package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val CosmicDarkColorScheme = darkColorScheme(
    primary = ElectricIndigoBright,
    onPrimary = CosmicMidnight,
    primaryContainer = ElectricIndigoContainerDark,
    onPrimaryContainer = Color(0xFFE0E7FF),
    secondary = PharmaTealBright,
    onSecondary = Color(0xFF042F2E),
    secondaryContainer = PharmaTealContainerDark,
    onSecondaryContainer = Color(0xFFCCFBF1),
    tertiary = StarlightGoldBright,
    onTertiary = Color(0xFF2B1803),
    tertiaryContainer = StarlightGoldContainerDark,
    onTertiaryContainer = Color(0xFFFEF3C7),
    background = NebulaBackground,
    onBackground = NebulaTextPrimary,
    surface = NebulaSurface,
    onSurface = NebulaTextPrimary,
    surfaceVariant = NebulaSurfaceVariant,
    onSurfaceVariant = NebulaTextSecondary,
    outline = NebulaOutline,
    outlineVariant = Color(0xFF222D5C),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A)
)

private val CosmicLightColorScheme = lightColorScheme(
    primary = ElectricIndigo,
    onPrimary = Color.White,
    primaryContainer = ElectricIndigoContainer,
    onPrimaryContainer = Color(0xFF1E1B4B),
    secondary = PharmaTeal,
    onSecondary = Color.White,
    secondaryContainer = PharmaTealContainer,
    onSecondaryContainer = Color(0xFF042F2E),
    tertiary = StarlightGold,
    onTertiary = Color(0xFF1F1202),
    tertiaryContainer = StarlightGoldContainer,
    onTertiaryContainer = Color(0xFF451A03),
    background = AstralBackground,
    onBackground = AstralTextPrimary,
    surface = AstralSurface,
    onSurface = AstralTextPrimary,
    surfaceVariant = AstralSurfaceVariant,
    onSurfaceVariant = AstralTextSecondary,
    outline = AstralOutline,
    outlineVariant = Color(0xFFE2E8F8),
    error = Color(0xFFDC2626),
    onError = Color.White
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PharmaPwTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CosmicDarkColorScheme else CosmicLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
