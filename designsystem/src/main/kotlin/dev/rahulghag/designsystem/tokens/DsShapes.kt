package dev.rahulghag.designsystem.tokens

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.dp

/**
 * Corner shapes, smallest to largest. `full` is a pill / circle.
 *
 * Not a data class, so tokens can be added without breaking binary compatibility: docs/adr/0002-token-classes.md.
 */
@Immutable
class DsShapes(
    val extraSmall: CornerBasedShape = RoundedCornerShape(4.dp),
    val small: CornerBasedShape = RoundedCornerShape(8.dp),
    val medium: CornerBasedShape = RoundedCornerShape(12.dp),
    val large: CornerBasedShape = RoundedCornerShape(16.dp),
    val extraLarge: CornerBasedShape = RoundedCornerShape(28.dp),
    val full: CornerBasedShape = RoundedCornerShape(percent = 50),
) {
    /** Returns a copy with the given tokens replaced. */
    fun copy(
        extraSmall: CornerBasedShape = this.extraSmall,
        small: CornerBasedShape = this.small,
        medium: CornerBasedShape = this.medium,
        large: CornerBasedShape = this.large,
        extraLarge: CornerBasedShape = this.extraLarge,
        full: CornerBasedShape = this.full,
    ): DsShapes = DsShapes(
        extraSmall = extraSmall,
        small = small,
        medium = medium,
        large = large,
        extraLarge = extraLarge,
        full = full,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DsShapes) return false
        return extraSmall == other.extraSmall &&
            small == other.small &&
            medium == other.medium &&
            large == other.large &&
            extraLarge == other.extraLarge &&
            full == other.full
    }

    override fun hashCode(): Int {
        var result = extraSmall.hashCode()
        result = 31 * result + small.hashCode()
        result = 31 * result + medium.hashCode()
        result = 31 * result + large.hashCode()
        result = 31 * result + extraLarge.hashCode()
        result = 31 * result + full.hashCode()
        return result
    }

    override fun toString(): String = "DsShapes(" +
        "extraSmall=$extraSmall, small=$small, medium=$medium, large=$large, extraLarge=$extraLarge, " +
        "full=$full)"
}
