package com.hexscroll.app.designsystem.theme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val ValorDarkScheme = darkColorScheme(
    primary                = ValorCrimson,
    onPrimary              = ValorWhite,
    primaryContainer       = DeepCrimson,
    onPrimaryContainer     = ValorWhite,
    secondary              = ValorSuccess,
    onSecondary            = ValorBlack,
    secondaryContainer     = EmeraldContainer,
    onSecondaryContainer   = ValorSuccess,
    tertiary               = AmberWarn,
    onTertiary             = ValorBlack,
    background             = ValorBlack,
    onBackground           = ValorWhite,
    surface                = ValorSurface,
    onSurface              = ValorWhite,
    surfaceVariant         = ValorSurfaceVariant,
    onSurfaceVariant       = ValorMuted,
    surfaceContainer       = ValorSurface,
    surfaceContainerHigh   = ValorSurfaceVariant,
    surfaceContainerHighest= ValorSurfaceVariant,
    outline                = ValorOutline,
    outlineVariant         = ValorOutline,
    error                  = ValorCrimson,
    onError                = ValorWhite,
)

private val ValorLightScheme = lightColorScheme(
    primary                = CrimsonAccentLight,
    onPrimary              = BackgroundLight,
    background             = BackgroundLight,
    onBackground           = OnBackgroundLight,
    surface                = SurfaceLight,
    onSurface              = OnSurfaceLight,
    surfaceVariant         = SurfaceContainerHighLight,
    onSurfaceVariant       = OnSurfaceVariantLight,
    outline                = OutlineLight,
    error                  = CrimsonAccentLight,
    onError                = BackgroundLight,
)

@Composable
fun HexScrollTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    hauntColors: HauntColors = HauntColors(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) ValorDarkScheme else ValorLightScheme
    CompositionLocalProvider(LocalHauntColors provides hauntColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography  = HexScrollTypography,
            shapes      = HexScrollShapes,
            content     = content,
        )
    }
}

object HexScrollThemeTokens {
    val hauntColors: HauntColors
        @Composable get() = LocalHauntColors.current
}
