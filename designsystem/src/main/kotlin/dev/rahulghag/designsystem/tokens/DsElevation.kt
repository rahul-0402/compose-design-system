package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Elevation levels. In dark theme, surfaces show elevation through a lighter tint rather than
 * shadow, so components should pick a level, not a raw dp value.
 *
 * Not a data class, so tokens can be added without breaking binary compatibility: docs/adr/0002-token-classes.md.
 */
@Immutable
class DsElevation(
    val level0: Dp = 0.dp,
    val level1: Dp = 1.dp,
    val level2: Dp = 3.dp,
    val level3: Dp = 6.dp,
    val level4: Dp = 8.dp,
    val level5: Dp = 12.dp,
) {
    val levels: List<Dp> get() = listOf(level0, level1, level2, level3, level4, level5)

    /** Returns a copy with the given tokens replaced. */
    fun copy(
        level0: Dp = this.level0,
        level1: Dp = this.level1,
        level2: Dp = this.level2,
        level3: Dp = this.level3,
        level4: Dp = this.level4,
        level5: Dp = this.level5,
    ): DsElevation = DsElevation(
        level0 = level0,
        level1 = level1,
        level2 = level2,
        level3 = level3,
        level4 = level4,
        level5 = level5,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DsElevation) return false
        return level0 == other.level0 &&
            level1 == other.level1 &&
            level2 == other.level2 &&
            level3 == other.level3 &&
            level4 == other.level4 &&
            level5 == other.level5
    }

    override fun hashCode(): Int {
        var result = level0.hashCode()
        result = 31 * result + level1.hashCode()
        result = 31 * result + level2.hashCode()
        result = 31 * result + level3.hashCode()
        result = 31 * result + level4.hashCode()
        result = 31 * result + level5.hashCode()
        return result
    }

    override fun toString(): String = "DsElevation(" +
        "level0=$level0, level1=$level1, level2=$level2, level3=$level3, level4=$level4, " +
        "level5=$level5)"
}
