package dev.rahulghag.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import dev.rahulghag.designsystem.tokens.DsColors
import dev.rahulghag.designsystem.tokens.DsElevation
import dev.rahulghag.designsystem.tokens.DsShapes
import dev.rahulghag.designsystem.tokens.DsSpacing
import dev.rahulghag.designsystem.tokens.DsTypography
import dev.rahulghag.designsystem.tokens.darkColors
import dev.rahulghag.designsystem.tokens.defaultTypography
import dev.rahulghag.designsystem.tokens.lightColors

/**
 * Root of the design system. Provides the tokens to everything inside [content] and sets up
 * [MaterialTheme] from the same tokens, so Material 3 components used inside it match ours.
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colors: DsColors = if (darkTheme) darkColors() else lightColors(),
    typography: DsTypography = defaultTypography(),
    spacing: DsSpacing = DsSpacing(),
    shapes: DsShapes = DsShapes(),
    elevation: DsElevation = DsElevation(),
    content: @Composable () -> Unit,
) {
    val materialColors = remember(colors) { colors.toMaterialColorScheme() }
    val materialTypography = remember(typography) { typography.toMaterialTypography() }
    val materialShapes = remember(shapes) { shapes.toMaterialShapes() }

    CompositionLocalProvider(
        LocalDsColors provides colors,
        LocalDsTypography provides typography,
        LocalDsSpacing provides spacing,
        LocalDsShapes provides shapes,
        LocalDsElevation provides elevation,
    ) {
        MaterialTheme(
            colorScheme = materialColors,
            typography = materialTypography,
            shapes = materialShapes,
            content = content,
        )
    }
}

/** Reads the current tokens: `AppTheme.colors.primary`, `AppTheme.spacing.lg`. */
object AppTheme {
    val colors: DsColors
        @Composable @ReadOnlyComposable
        get() = LocalDsColors.current

    val typography: DsTypography
        @Composable @ReadOnlyComposable
        get() = LocalDsTypography.current

    val spacing: DsSpacing
        @Composable @ReadOnlyComposable
        get() = LocalDsSpacing.current

    val shapes: DsShapes
        @Composable @ReadOnlyComposable
        get() = LocalDsShapes.current

    val elevation: DsElevation
        @Composable @ReadOnlyComposable
        get() = LocalDsElevation.current
}
