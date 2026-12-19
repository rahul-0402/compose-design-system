package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Semantic colour roles. Every `onX` colour is meant to be drawn on top of `x`, and each pair
 * meets WCAG AA contrast (4.5:1) in both themes. ColorContrastTest enforces this.
 *
 * The inverse roles are for the rare element that should stand out against the rest of the screen,
 * like a snackbar: a dark surface in light theme and a light one in dark theme.
 */
@Immutable
data class DsColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val inverseSurface: Color,
    val onInverseSurface: Color,
    val inversePrimary: Color,
    val error: Color,
    val onError: Color,
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,
    val isDark: Boolean,
)

fun lightColors(): DsColors = DsColors(
    primary = Palette.Teal40,
    onPrimary = Palette.White,
    primaryContainer = Palette.Teal90,
    onPrimaryContainer = Palette.Teal10,
    secondary = Palette.Slate40,
    onSecondary = Palette.White,
    secondaryContainer = Palette.Slate90,
    onSecondaryContainer = Palette.Slate10,
    background = Palette.Neutral98,
    onBackground = Palette.Neutral10,
    surface = Palette.White,
    onSurface = Palette.Neutral10,
    surfaceVariant = Palette.Neutral95,
    onSurfaceVariant = Palette.NeutralVariant30,
    outline = Palette.NeutralVariant50,
    inverseSurface = Palette.Neutral17,
    onInverseSurface = Palette.Neutral95,
    inversePrimary = Palette.Teal80,
    error = Palette.Red40,
    onError = Palette.White,
    success = Palette.Green40,
    onSuccess = Palette.White,
    warning = Palette.Amber40,
    onWarning = Palette.White,
    isDark = false,
)

fun darkColors(): DsColors = DsColors(
    primary = Palette.Teal80,
    onPrimary = Palette.Teal20,
    primaryContainer = Palette.Teal30,
    onPrimaryContainer = Palette.Teal90,
    secondary = Palette.Slate80,
    onSecondary = Palette.Slate20,
    secondaryContainer = Palette.Slate30,
    onSecondaryContainer = Palette.Slate90,
    background = Palette.Neutral6,
    onBackground = Palette.Neutral90,
    surface = Palette.Neutral10,
    onSurface = Palette.Neutral90,
    surfaceVariant = Palette.Neutral17,
    onSurfaceVariant = Palette.NeutralVariant80,
    outline = Palette.NeutralVariant60,
    inverseSurface = Palette.Neutral90,
    onInverseSurface = Palette.Neutral17,
    inversePrimary = Palette.Teal40,
    error = Palette.Red80,
    onError = Palette.Red20,
    success = Palette.Green80,
    onSuccess = Palette.Green20,
    warning = Palette.Amber80,
    onWarning = Palette.Amber20,
    isDark = true,
)
