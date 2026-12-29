package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Semantic colour roles. Every `onX` colour is meant to be drawn on top of `x`, and each pair
 * meets WCAG AA contrast (4.5:1) in both themes. ColorContrastTest enforces this.
 *
 * The inverse roles are for the rare element that should stand out against the rest of the screen,
 * like a snackbar: a dark surface in light theme and a light one in dark theme.
 *
 * Not a data class, so tokens can be added without breaking binary compatibility: docs/adr/0002-token-classes.md.
 */
@Immutable
class DsColors(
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
) {
    /** Returns a copy with the given tokens replaced. */
    fun copy(
        primary: Color = this.primary,
        onPrimary: Color = this.onPrimary,
        primaryContainer: Color = this.primaryContainer,
        onPrimaryContainer: Color = this.onPrimaryContainer,
        secondary: Color = this.secondary,
        onSecondary: Color = this.onSecondary,
        secondaryContainer: Color = this.secondaryContainer,
        onSecondaryContainer: Color = this.onSecondaryContainer,
        background: Color = this.background,
        onBackground: Color = this.onBackground,
        surface: Color = this.surface,
        onSurface: Color = this.onSurface,
        surfaceVariant: Color = this.surfaceVariant,
        onSurfaceVariant: Color = this.onSurfaceVariant,
        outline: Color = this.outline,
        inverseSurface: Color = this.inverseSurface,
        onInverseSurface: Color = this.onInverseSurface,
        inversePrimary: Color = this.inversePrimary,
        error: Color = this.error,
        onError: Color = this.onError,
        success: Color = this.success,
        onSuccess: Color = this.onSuccess,
        warning: Color = this.warning,
        onWarning: Color = this.onWarning,
        isDark: Boolean = this.isDark,
    ): DsColors = DsColors(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = onSecondaryContainer,
        background = background,
        onBackground = onBackground,
        surface = surface,
        onSurface = onSurface,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        outline = outline,
        inverseSurface = inverseSurface,
        onInverseSurface = onInverseSurface,
        inversePrimary = inversePrimary,
        error = error,
        onError = onError,
        success = success,
        onSuccess = onSuccess,
        warning = warning,
        onWarning = onWarning,
        isDark = isDark,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DsColors) return false
        return primary == other.primary &&
            onPrimary == other.onPrimary &&
            primaryContainer == other.primaryContainer &&
            onPrimaryContainer == other.onPrimaryContainer &&
            secondary == other.secondary &&
            onSecondary == other.onSecondary &&
            secondaryContainer == other.secondaryContainer &&
            onSecondaryContainer == other.onSecondaryContainer &&
            background == other.background &&
            onBackground == other.onBackground &&
            surface == other.surface &&
            onSurface == other.onSurface &&
            surfaceVariant == other.surfaceVariant &&
            onSurfaceVariant == other.onSurfaceVariant &&
            outline == other.outline &&
            inverseSurface == other.inverseSurface &&
            onInverseSurface == other.onInverseSurface &&
            inversePrimary == other.inversePrimary &&
            error == other.error &&
            onError == other.onError &&
            success == other.success &&
            onSuccess == other.onSuccess &&
            warning == other.warning &&
            onWarning == other.onWarning &&
            isDark == other.isDark
    }

    override fun hashCode(): Int {
        var result = primary.hashCode()
        result = 31 * result + onPrimary.hashCode()
        result = 31 * result + primaryContainer.hashCode()
        result = 31 * result + onPrimaryContainer.hashCode()
        result = 31 * result + secondary.hashCode()
        result = 31 * result + onSecondary.hashCode()
        result = 31 * result + secondaryContainer.hashCode()
        result = 31 * result + onSecondaryContainer.hashCode()
        result = 31 * result + background.hashCode()
        result = 31 * result + onBackground.hashCode()
        result = 31 * result + surface.hashCode()
        result = 31 * result + onSurface.hashCode()
        result = 31 * result + surfaceVariant.hashCode()
        result = 31 * result + onSurfaceVariant.hashCode()
        result = 31 * result + outline.hashCode()
        result = 31 * result + inverseSurface.hashCode()
        result = 31 * result + onInverseSurface.hashCode()
        result = 31 * result + inversePrimary.hashCode()
        result = 31 * result + error.hashCode()
        result = 31 * result + onError.hashCode()
        result = 31 * result + success.hashCode()
        result = 31 * result + onSuccess.hashCode()
        result = 31 * result + warning.hashCode()
        result = 31 * result + onWarning.hashCode()
        result = 31 * result + isDark.hashCode()
        return result
    }

    override fun toString(): String = "DsColors(" +
        "primary=$primary, onPrimary=$onPrimary, primaryContainer=$primaryContainer, " +
        "onPrimaryContainer=$onPrimaryContainer, secondary=$secondary, onSecondary=$onSecondary, " +
        "secondaryContainer=$secondaryContainer, onSecondaryContainer=$onSecondaryContainer, " +
        "background=$background, onBackground=$onBackground, surface=$surface, onSurface=$onSurface, " +
        "surfaceVariant=$surfaceVariant, onSurfaceVariant=$onSurfaceVariant, outline=$outline, " +
        "inverseSurface=$inverseSurface, onInverseSurface=$onInverseSurface, " +
        "inversePrimary=$inversePrimary, error=$error, onError=$onError, success=$success, " +
        "onSuccess=$onSuccess, warning=$warning, onWarning=$onWarning, isDark=$isDark)"
}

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
