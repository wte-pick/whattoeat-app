package com.rubp.whattoeat.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.rubp.whattoeat.core.theme.language.Language
import com.rubp.whattoeat.core.theme.language.WteChineseStrings
import com.rubp.whattoeat.core.theme.language.WteEnglishStrings
import com.rubp.whattoeat.core.theme.language.WteStrings

private val LightColorScheme = lightColorScheme(
    primary = WteOrange,
    onPrimary = WteCocoa,
    primaryContainer = WtePeach,
    onPrimaryContainer = WteCocoa,
    inversePrimary = WteOrangeSoft,
    secondary = WteCaramel,
    onSecondary = WteCream,
    secondaryContainer = WteLightSurfaceVariant,
    onSecondaryContainer = WteCaramel,
    tertiary = WteApricot,
    onTertiary = WteCocoa,
    tertiaryContainer = WteApricot,
    onTertiaryContainer = WteCocoa,
    background = WteLightBackground,
    onBackground = WteCocoa,
    surface = WteCream,
    onSurface = WteCocoa,
    surfaceVariant = WteLightSurfaceVariant,
    onSurfaceVariant = WteCaramel,
    surfaceTint = WteOrange,
    inverseSurface = WteCocoa,
    inverseOnSurface = WteCream,
    outline = WteCaramel,
    outlineVariant = WteMutedPeach,
    scrim = Color.Black,
    surfaceBright = WteCream,
    surfaceDim = WteMutedPeach,
    surfaceContainerLowest = WteLightSurfaceLowest,
    surfaceContainerLow = WteCream,
    surfaceContainer = WteLightBackground,
    surfaceContainerHigh = WteLightSurfaceHigh,
    surfaceContainerHighest = WtePeach,
    primaryFixed = WtePeach,
    primaryFixedDim = WteOrangeSoft,
    onPrimaryFixed = WteCocoa,
    onPrimaryFixedVariant = WteCaramel,
    secondaryFixed = WteLightSurfaceVariant,
    secondaryFixedDim = WteMutedPeach,
    onSecondaryFixed = WteCocoa,
    onSecondaryFixedVariant = WteCaramel,
    tertiaryFixed = WteApricot,
    tertiaryFixedDim = WteApricot,
    onTertiaryFixed = WteCocoa,
    onTertiaryFixedVariant = WteCaramel
)

private val DarkColorScheme = darkColorScheme(
    primary = WteOrangeSoft,
    onPrimary = WteCocoa,
    primaryContainer = WteDarkPrimaryContainer,
    onPrimaryContainer = WteCream,
    inversePrimary = WteOrange,
    secondary = WteDarkTextMuted,
    onSecondary = WteCocoa,
    secondaryContainer = WteDarkSurfaceHigh,
    onSecondaryContainer = WteDarkTextMuted,
    tertiary = WteApricot,
    onTertiary = WteCocoa,
    tertiaryContainer = WteCaramel,
    onTertiaryContainer = WteCream,
    background = WteDarkBackground,
    onBackground = WteDarkText,
    surface = WteDarkSurface,
    onSurface = WteDarkText,
    surfaceVariant = WteDarkSurfaceHigh,
    onSurfaceVariant = WteDarkTextMuted,
    surfaceTint = WteOrangeSoft,
    inverseSurface = WteCream,
    inverseOnSurface = WteCocoa,
    outline = WteDarkOutline,
    outlineVariant = WteCaramel,
    scrim = Color.Black,
    surfaceBright = WteDarkSurfaceHigh,
    surfaceDim = WteDarkBackground,
    surfaceContainerLowest = WteDarkBackground,
    surfaceContainerLow = WteDarkSurface,
    surfaceContainer = WteDarkSurface,
    surfaceContainerHigh = WteDarkSurfaceHigh,
    surfaceContainerHighest = WteDarkSurfaceHigh,
    primaryFixed = WtePeach,
    primaryFixedDim = WteOrangeSoft,
    onPrimaryFixed = WteCocoa,
    onPrimaryFixedVariant = WteCaramel,
    secondaryFixed = WteLightSurfaceVariant,
    secondaryFixedDim = WteMutedPeach,
    onSecondaryFixed = WteCocoa,
    onSecondaryFixedVariant = WteCaramel,
    tertiaryFixed = WteApricot,
    tertiaryFixedDim = WteApricot,
    onTertiaryFixed = WteCocoa,
    onTertiaryFixedVariant = WteCaramel
)

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK;

    fun isDark(systemInDarkTheme: Boolean): Boolean = when (this) {
        SYSTEM -> systemInDarkTheme
        LIGHT -> false
        DARK -> true
    }

    companion object {
        val DEFAULT = SYSTEM
    }
}

@Immutable
data class WteExtendedColors(
    val brandBackdrop: Color,
    val paper: Color,
    val paperBorder: Color,
    val paperInnerLine: Color,
    val placeholderBackground: Color,
    val placeholderSwapLine: Color,
    val snackbarBackground: Color,
    val snackbarContent: Color,
    val patternLine: Color,
    val offsetShadow: Color,
    val decorativeCoral: Color
)

private val LightExtendedColors = WteExtendedColors(
    brandBackdrop = WtePeach,
    paper = WteCream,
    paperBorder = WteCaramel.copy(alpha = 0.55f),
    paperInnerLine = WteMutedPeach,
    placeholderBackground = WteLightSurfaceHigh,
    placeholderSwapLine = WteCream,
    snackbarBackground = WtePeach.copy(alpha = 0.8f),
    snackbarContent = WteCocoa,
    patternLine = WteMutedPeach,
    offsetShadow = WteMutedPeach.copy(alpha = 0.55f),
    decorativeCoral = WteCoral
)

private val DarkExtendedColors = WteExtendedColors(
    brandBackdrop = WteDarkSurfaceHigh,
    paper = WteDarkSurface,
    paperBorder = WteDarkOutline.copy(alpha = 0.55f),
    paperInnerLine = WteCaramel,
    placeholderBackground = WteDarkSurfaceHigh,
    placeholderSwapLine = WteDarkSurface,
    snackbarBackground = WteCaramel.copy(alpha = 0.8f),
    snackbarContent = WteDarkText,
    patternLine = WteCaramel,
    offsetShadow = WteDarkShadow,
    decorativeCoral = WteOrangeSoft
)

private val LocalWteExtendedColors = staticCompositionLocalOf { LightExtendedColors }
private val LocalWteStrings = staticCompositionLocalOf { Language.DEFAULT.toWteStrings() }

object WteTheme {
    val extendedColors: WteExtendedColors
        @Composable get() = LocalWteExtendedColors.current
    val strings: WteStrings
        @Composable get() = LocalWteStrings.current
}

@Composable
fun WhatToEatTheme(
    themeMode: ThemeMode = ThemeMode.DEFAULT,
    language: Language = Language.DEFAULT,
    systemInDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val isDarkTheme = themeMode.isDark(systemInDarkTheme)
    val colorScheme: ColorScheme = if (isDarkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (isDarkTheme) DarkExtendedColors else LightExtendedColors
    val strings: WteStrings = when (language) {
        Language.CHINESE -> WteChineseStrings
        Language.ENGLISH -> WteEnglishStrings
    }

    CompositionLocalProvider(
        LocalWteExtendedColors provides extendedColors,
        LocalWteStrings provides strings
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

/**
 * 为 Compose 预览提供应用主题，支持切换浅色与深色模式
 *
 * @param darkTheme 是否参与深色主题
 * @param language 语言，默认的 Language.DEFAULT = Language.CHINESE
 * @param content 预览的内容
 */
@Composable
fun WhatToEatPreviewTheme(
    darkTheme: Boolean = false,
    language: Language = Language.DEFAULT,
    content: @Composable () -> Unit
) {
    WhatToEatTheme(
        themeMode = if(darkTheme) ThemeMode.DARK else ThemeMode.LIGHT,
        language = language,
        systemInDarkTheme = false,
        content = content
    )
}
