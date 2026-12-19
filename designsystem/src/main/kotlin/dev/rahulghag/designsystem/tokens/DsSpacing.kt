package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Spacing on a 4dp grid, with 2dp only for hairline gaps such as icon-to-badge. */
@Immutable
data class DsSpacing(
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp,
    val xxxl: Dp = 48.dp,
) {
    /** Smallest to largest, for tests and the catalog. */
    val scale: List<Dp> get() = listOf(xxs, xs, sm, md, lg, xl, xxl, xxxl)
}
