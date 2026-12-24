package dev.rahulghag.designsystem.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

/**
 * Type scale. Sizes are in sp so they follow the user's font-size setting.
 *
 * Not a data class, so tokens can be added without breaking binary compatibility: docs/adr/0002-token-classes.md.
 */
@Immutable
class DsTypography(
    val displayLarge: TextStyle,
    val displaySmall: TextStyle,
    val headlineLarge: TextStyle,
    val headlineSmall: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val bodyLarge: TextStyle,
    val bodyMedium: TextStyle,
    val bodySmall: TextStyle,
    val labelLarge: TextStyle,
    val labelSmall: TextStyle,
) {
    /** Returns a copy with the given tokens replaced. */
    fun copy(
        displayLarge: TextStyle = this.displayLarge,
        displaySmall: TextStyle = this.displaySmall,
        headlineLarge: TextStyle = this.headlineLarge,
        headlineSmall: TextStyle = this.headlineSmall,
        titleLarge: TextStyle = this.titleLarge,
        titleMedium: TextStyle = this.titleMedium,
        bodyLarge: TextStyle = this.bodyLarge,
        bodyMedium: TextStyle = this.bodyMedium,
        bodySmall: TextStyle = this.bodySmall,
        labelLarge: TextStyle = this.labelLarge,
        labelSmall: TextStyle = this.labelSmall,
    ): DsTypography = DsTypography(
        displayLarge = displayLarge,
        displaySmall = displaySmall,
        headlineLarge = headlineLarge,
        headlineSmall = headlineSmall,
        titleLarge = titleLarge,
        titleMedium = titleMedium,
        bodyLarge = bodyLarge,
        bodyMedium = bodyMedium,
        bodySmall = bodySmall,
        labelLarge = labelLarge,
        labelSmall = labelSmall,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DsTypography) return false
        return displayLarge == other.displayLarge &&
            displaySmall == other.displaySmall &&
            headlineLarge == other.headlineLarge &&
            headlineSmall == other.headlineSmall &&
            titleLarge == other.titleLarge &&
            titleMedium == other.titleMedium &&
            bodyLarge == other.bodyLarge &&
            bodyMedium == other.bodyMedium &&
            bodySmall == other.bodySmall &&
            labelLarge == other.labelLarge &&
            labelSmall == other.labelSmall
    }

    override fun hashCode(): Int {
        var result = displayLarge.hashCode()
        result = 31 * result + displaySmall.hashCode()
        result = 31 * result + headlineLarge.hashCode()
        result = 31 * result + headlineSmall.hashCode()
        result = 31 * result + titleLarge.hashCode()
        result = 31 * result + titleMedium.hashCode()
        result = 31 * result + bodyLarge.hashCode()
        result = 31 * result + bodyMedium.hashCode()
        result = 31 * result + bodySmall.hashCode()
        result = 31 * result + labelLarge.hashCode()
        result = 31 * result + labelSmall.hashCode()
        return result
    }

    override fun toString(): String = "DsTypography(" +
        "displayLarge=$displayLarge, displaySmall=$displaySmall, headlineLarge=$headlineLarge, " +
        "headlineSmall=$headlineSmall, titleLarge=$titleLarge, titleMedium=$titleMedium, " +
        "bodyLarge=$bodyLarge, bodyMedium=$bodyMedium, bodySmall=$bodySmall, labelLarge=$labelLarge, " +
        "labelSmall=$labelSmall)"
}

fun defaultTypography(fontFamily: FontFamily = FontFamily.Default): DsTypography {
    fun style(size: TextUnit, lineHeight: TextUnit, weight: FontWeight, letterSpacing: TextUnit = 0.sp) = TextStyle(
        fontFamily = fontFamily,
        fontSize = size,
        lineHeight = lineHeight,
        fontWeight = weight,
        letterSpacing = letterSpacing,
    )

    return DsTypography(
        displayLarge = style(48.sp, 56.sp, FontWeight.SemiBold, (-0.5).sp),
        displaySmall = style(36.sp, 44.sp, FontWeight.SemiBold),
        headlineLarge = style(30.sp, 38.sp, FontWeight.SemiBold),
        headlineSmall = style(24.sp, 32.sp, FontWeight.SemiBold),
        titleLarge = style(20.sp, 28.sp, FontWeight.Medium),
        titleMedium = style(16.sp, 24.sp, FontWeight.Medium, 0.1.sp),
        bodyLarge = style(16.sp, 24.sp, FontWeight.Normal),
        bodyMedium = style(14.sp, 20.sp, FontWeight.Normal),
        bodySmall = style(12.sp, 16.sp, FontWeight.Normal, 0.2.sp),
        labelLarge = style(14.sp, 20.sp, FontWeight.Medium, 0.1.sp),
        labelSmall = style(11.sp, 16.sp, FontWeight.Medium, 0.4.sp),
    )
}
