package dev.rahulghag.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import dev.rahulghag.designsystem.tokens.DsColors
import dev.rahulghag.designsystem.tokens.DsShapes
import dev.rahulghag.designsystem.tokens.DsTypography

// Material 3 has no success / warning roles; those stay ours only.
internal fun DsColors.toMaterialColorScheme(): ColorScheme {
    val base = if (isDark) darkColorScheme() else lightColorScheme()
    return base.copy(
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
        inverseOnSurface = onInverseSurface,
        inversePrimary = inversePrimary,
        error = error,
        onError = onError,
    )
}

// Our scale has fewer steps than Material's; the in-between Material styles reuse the nearest one.
internal fun DsTypography.toMaterialTypography(): Typography = Typography(
    displayLarge = displayLarge,
    displayMedium = displaySmall,
    displaySmall = displaySmall,
    headlineLarge = headlineLarge,
    headlineMedium = headlineSmall,
    headlineSmall = headlineSmall,
    titleLarge = titleLarge,
    titleMedium = titleMedium,
    titleSmall = labelLarge,
    bodyLarge = bodyLarge,
    bodyMedium = bodyMedium,
    bodySmall = bodySmall,
    labelLarge = labelLarge,
    labelMedium = labelSmall,
    labelSmall = labelSmall,
)

internal fun DsShapes.toMaterialShapes(): Shapes = Shapes(
    extraSmall = extraSmall,
    small = small,
    medium = medium,
    large = large,
    extraLarge = extraLarge,
)
