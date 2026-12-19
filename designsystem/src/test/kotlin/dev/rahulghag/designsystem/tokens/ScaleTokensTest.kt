package dev.rahulghag.designsystem.tokens

import androidx.compose.ui.unit.dp
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ScaleTokensTest {

    @Test
    fun `spacing grows and sits on the 4dp grid above xxs`() {
        val scale = DsSpacing().scale
        assertEquals(scale.sorted(), scale)
        assertEquals(scale.size, scale.toSet().size)
        scale.drop(1).forEach { assertEquals(0f, it.value % 4f, "$it is off the 4dp grid") }
    }

    @Test
    fun `elevation levels grow from zero`() {
        val levels = DsElevation().levels
        assertEquals(0.dp, levels.first())
        assertEquals(levels.sorted(), levels)
        assertEquals(levels.size, levels.toSet().size)
    }

    @Test
    fun `every text style has a line height of at least its font size`() {
        val t = defaultTypography()
        listOf(
            t.displayLarge, t.displaySmall, t.headlineLarge, t.headlineSmall, t.titleLarge, t.titleMedium,
            t.bodyLarge, t.bodyMedium, t.bodySmall, t.labelLarge, t.labelSmall,
        ).forEach { style ->
            assertTrue(style.lineHeight.value >= style.fontSize.value, "$style")
        }
    }

    @Test
    fun `type sizes shrink from display to label`() {
        val t = defaultTypography()
        val sizes = listOf(t.displayLarge, t.headlineLarge, t.titleLarge, t.bodyLarge, t.bodySmall, t.labelSmall)
            .map { it.fontSize.value }
        assertEquals(sizes.sortedDescending(), sizes)
    }

    @Test
    fun `shapes have distinct corners`() {
        val s = DsShapes()
        val all = listOf(s.extraSmall, s.small, s.medium, s.large, s.extraLarge, s.full)
        assertEquals(all.size, all.toSet().size)
    }
}
