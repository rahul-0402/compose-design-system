package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Spacing on a 4dp grid, with 2dp only for hairline gaps such as icon-to-badge.
 *
 * Not a data class, so tokens can be added without breaking binary compatibility: docs/adr/0002-token-classes.md.
 */
@Immutable
class DsSpacing(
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

    /** Returns a copy with the given tokens replaced. */
    fun copy(
        xxs: Dp = this.xxs,
        xs: Dp = this.xs,
        sm: Dp = this.sm,
        md: Dp = this.md,
        lg: Dp = this.lg,
        xl: Dp = this.xl,
        xxl: Dp = this.xxl,
        xxxl: Dp = this.xxxl,
    ): DsSpacing = DsSpacing(
        xxs = xxs,
        xs = xs,
        sm = sm,
        md = md,
        lg = lg,
        xl = xl,
        xxl = xxl,
        xxxl = xxxl,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DsSpacing) return false
        return xxs == other.xxs &&
            xs == other.xs &&
            sm == other.sm &&
            md == other.md &&
            lg == other.lg &&
            xl == other.xl &&
            xxl == other.xxl &&
            xxxl == other.xxxl
    }

    override fun hashCode(): Int {
        var result = xxs.hashCode()
        result = 31 * result + xs.hashCode()
        result = 31 * result + sm.hashCode()
        result = 31 * result + md.hashCode()
        result = 31 * result + lg.hashCode()
        result = 31 * result + xl.hashCode()
        result = 31 * result + xxl.hashCode()
        result = 31 * result + xxxl.hashCode()
        return result
    }

    override fun toString(): String = "DsSpacing(" +
        "xxs=$xxs, xs=$xs, sm=$sm, md=$md, lg=$lg, xl=$xl, xxl=$xxl, xxxl=$xxxl)"
}
