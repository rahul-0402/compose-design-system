package dev.rahulghag.designsystem.components

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import dev.rahulghag.designsystem.tokens.DsColors

internal fun DsColors.topAppBarContainer(scrolled: Boolean): Color = if (scrolled) surfaceVariant else surface

@Immutable
internal data class NavigationItemColors(
    /** The pill behind the icon. Transparent when the item isn't selected. */
    val indicator: Color,
    /** Icon colour; drawn on [indicator] when selected, on the bar container otherwise. */
    val icon: Color,
    /** Label colour; always drawn on the bar container. */
    val label: Color,
)

internal fun DsColors.navigationBarContainer(): Color = surface

// Selection is carried by three cues, not colour alone: the indicator pill, the filled icon
// (when the caller provides one) and the bolder label colour.
internal fun DsColors.navigationItemColors(selected: Boolean): NavigationItemColors = if (selected) {
    NavigationItemColors(indicator = secondaryContainer, icon = onSecondaryContainer, label = onSurface)
} else {
    NavigationItemColors(indicator = Color.Transparent, icon = onSurfaceVariant, label = onSurfaceVariant)
}
