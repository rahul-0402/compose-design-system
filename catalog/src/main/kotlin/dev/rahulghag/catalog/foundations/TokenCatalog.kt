package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import dev.rahulghag.designsystem.tokens.DsColors
import dev.rahulghag.designsystem.tokens.DsShapes
import dev.rahulghag.designsystem.tokens.DsSpacing
import dev.rahulghag.designsystem.tokens.DsTypography

// The token classes don't expose names, so the catalog lists them here.
// TokenCatalogTest fails when a token is added to the design system but not to these lists.

/** [onColor] is null for roles that are never drawn on, such as `outline` and `inversePrimary`. */
internal data class ColorRole(val name: String, val color: Color, val onColor: Color?)

internal fun DsColors.roles(): List<ColorRole> = listOf(
    ColorRole("primary", primary, onPrimary),
    ColorRole("primaryContainer", primaryContainer, onPrimaryContainer),
    ColorRole("secondary", secondary, onSecondary),
    ColorRole("secondaryContainer", secondaryContainer, onSecondaryContainer),
    ColorRole("background", background, onBackground),
    ColorRole("surface", surface, onSurface),
    ColorRole("surfaceVariant", surfaceVariant, onSurfaceVariant),
    ColorRole("outline", outline, onColor = null),
    ColorRole("inverseSurface", inverseSurface, onInverseSurface),
    ColorRole("inversePrimary", inversePrimary, onColor = null),
    ColorRole("error", error, onError),
    ColorRole("success", success, onSuccess),
    ColorRole("warning", warning, onWarning),
)

internal fun DsTypography.named(): List<Pair<String, TextStyle>> = listOf(
    "displayLarge" to displayLarge,
    "displaySmall" to displaySmall,
    "headlineLarge" to headlineLarge,
    "headlineSmall" to headlineSmall,
    "titleLarge" to titleLarge,
    "titleMedium" to titleMedium,
    "bodyLarge" to bodyLarge,
    "bodyMedium" to bodyMedium,
    "bodySmall" to bodySmall,
    "labelLarge" to labelLarge,
    "labelSmall" to labelSmall,
)

internal fun DsSpacing.named(): List<Pair<String, Dp>> = listOf(
    "xxs" to xxs,
    "xs" to xs,
    "sm" to sm,
    "md" to md,
    "lg" to lg,
    "xl" to xl,
    "xxl" to xxl,
    "xxxl" to xxxl,
)

internal fun DsShapes.named(): List<Pair<String, CornerBasedShape>> = listOf(
    "extraSmall" to extraSmall,
    "small" to small,
    "medium" to medium,
    "large" to large,
    "extraLarge" to extraLarge,
    "full" to full,
)

internal fun Color.hex(): String = "#%06X".format(toArgb() and 0xFFFFFF)
