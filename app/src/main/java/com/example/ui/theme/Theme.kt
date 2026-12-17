package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val WeddingDarkColorScheme = darkColorScheme(
    primary = LightBotanicalSage,
    onPrimary = DeepCypressInk,
    primaryContainer = DarkSageContainer,
    onPrimaryContainer = SoftEucalyptus,
    secondary = CandleGold,
    onSecondary = DarkAmberInk,
    secondaryContainer = DarkGoldContainer,
    onSecondaryContainer = ChampagneTint,
    tertiary = SoftBlushDark,
    onTertiary = RoseInk,
    tertiaryContainer = DarkRoseContainer,
    onTertiaryContainer = SoftBlush,
    background = CypressNight,
    onBackground = CreamOnDark,
    surface = CypressNight,
    onSurface = CreamOnDark,
    surfaceVariant = CypressSurface,
    onSurfaceVariant = SageMutedOnDark,
    surfaceContainerLowest = Color(0xFF0C110E),
    surfaceContainerLow = CypressSurface,
    surfaceContainer = CypressContainer,
    surfaceContainerHigh = Color(0xFF2B3630),
    outline = DarkOutline,
    outlineVariant = DarkDivider
)

private val WeddingLightColorScheme = lightColorScheme(
    primary = DeepSage,
    onPrimary = Color.White,
    primaryContainer = SoftEucalyptus,
    onPrimaryContainer = ForestInk,
    secondary = BurnishedChampagne,
    onSecondary = Color.White,
    secondaryContainer = ChampagneTint,
    onSecondaryContainer = DeepAmberInk,
    tertiary = DustyTerracotta,
    onTertiary = Color.White,
    tertiaryContainer = SoftBlush,
    onTertiaryContainer = RoseInk,
    background = IvoryPaper,
    onBackground = CharcoalEspresso,
    surface = IvoryPaper,
    onSurface = CharcoalEspresso,
    surfaceVariant = SoftParchment,
    onSurfaceVariant = MutedOliveSlate,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = SoftParchment,
    surfaceContainer = WarmSand,
    surfaceContainerHigh = Color(0xFFE3D8C8),
    outline = WarmOutline,
    outlineVariant = SoftDivider
)

val WeddingShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun EverAfterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> WeddingDarkColorScheme
        else -> WeddingLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = WeddingTypography,
        shapes = WeddingShapes,
        content = content
    )
}
