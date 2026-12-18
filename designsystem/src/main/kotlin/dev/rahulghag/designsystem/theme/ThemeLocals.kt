package dev.rahulghag.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import dev.rahulghag.designsystem.tokens.DsColors
import dev.rahulghag.designsystem.tokens.DsElevation
import dev.rahulghag.designsystem.tokens.DsShapes
import dev.rahulghag.designsystem.tokens.DsSpacing
import dev.rahulghag.designsystem.tokens.DsTypography

// Static locals: the theme changes rarely (dark mode toggle), and when it does the whole tree
// should recompose anyway. Static avoids tracking every read site.
// Colours have no default on purpose: reading them outside AppTheme is a bug, not a fallback case.
internal val LocalDsColors = staticCompositionLocalOf<DsColors> {
    error("No colours provided. Wrap the content in AppTheme { }.")
}
internal val LocalDsTypography = staticCompositionLocalOf<DsTypography> {
    error("No typography provided. Wrap the content in AppTheme { }.")
}
internal val LocalDsSpacing = staticCompositionLocalOf { DsSpacing() }
internal val LocalDsShapes = staticCompositionLocalOf { DsShapes() }
internal val LocalDsElevation = staticCompositionLocalOf { DsElevation() }
