package dev.rahulghag.designsystem.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.luminance
import dev.rahulghag.designsystem.tokens.DsColors
import dev.rahulghag.designsystem.tokens.darkColors
import dev.rahulghag.designsystem.tokens.lightColors
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class BarColorsTest {

    private val themes = listOf(lightColors(), darkColors())

    @TestFactory
    fun `navigation labels meet WCAG AA on the bar in both states`(): List<DynamicTest> = everyThemeAndState {
            colors,
            selected,
        ->
        val ratio = contrast(colors.navigationItemColors(selected).label, colors.navigationBarContainer())
        assertTrue(ratio >= AA_NORMAL_TEXT, "label contrast is ${"%.2f".format(ratio)}")
    }

    @TestFactory
    fun `navigation icons meet the non-text contrast minimum on what they're drawn on`(): List<DynamicTest> =
        everyThemeAndState { colors, selected ->
            val item = colors.navigationItemColors(selected)
            val background = item.indicator.compositeOver(colors.navigationBarContainer())
            val ratio = contrast(item.icon, background)
            assertTrue(ratio >= AA_NON_TEXT, "icon contrast is ${"%.2f".format(ratio)}")
        }

    @Test
    fun `selection changes more than the icon colour`() {
        themes.forEach { colors ->
            val selected = colors.navigationItemColors(selected = true)
            val unselected = colors.navigationItemColors(selected = false)

            assertEquals(Color.Transparent, unselected.indicator)
            assertNotEquals(Color.Transparent, selected.indicator)
            assertNotEquals(unselected.label, selected.label)
        }
    }

    @Test
    fun `top app bar separates from content only once scrolled`() {
        themes.forEach { colors ->
            assertEquals(colors.surface, colors.topAppBarContainer(scrolled = false))
            assertNotEquals(colors.topAppBarContainer(scrolled = false), colors.topAppBarContainer(scrolled = true))
        }
    }

    @TestFactory
    fun `top app bar title stays readable when scrolled`(): List<DynamicTest> = themes.map { colors ->
        DynamicTest.dynamicTest(themeName(colors)) {
            val ratio = contrast(colors.onSurface, colors.topAppBarContainer(scrolled = true))
            assertTrue(ratio >= AA_NORMAL_TEXT, "title contrast is ${"%.2f".format(ratio)}")
        }
    }

    private fun everyThemeAndState(check: (DsColors, Boolean) -> Unit): List<DynamicTest> = themes.flatMap { colors ->
        listOf(true, false).map { selected ->
            val state = if (selected) "selected" else "unselected"
            DynamicTest.dynamicTest("${themeName(colors)} $state") { check(colors, selected) }
        }
    }

    private fun themeName(colors: DsColors) = if (colors.isDark) "dark" else "light"

    private fun contrast(a: Color, b: Color): Double {
        val la = a.luminance() + 0.05
        val lb = b.luminance() + 0.05
        return maxOf(la, lb) / minOf(la, lb)
    }

    private companion object {
        const val AA_NORMAL_TEXT = 4.5
        const val AA_NON_TEXT = 3.0
    }
}
