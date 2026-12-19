package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Elevation levels. In dark theme, surfaces show elevation through a lighter tint rather than
 * shadow, so components should pick a level, not a raw dp value.
 */
@Immutable
data class DsElevation(
    val level0: Dp = 0.dp,
    val level1: Dp = 1.dp,
    val level2: Dp = 3.dp,
    val level3: Dp = 6.dp,
    val level4: Dp = 8.dp,
    val level5: Dp = 12.dp,
) {
    val levels: List<Dp> get() = listOf(level0, level1, level2, level3, level4, level5)
}
