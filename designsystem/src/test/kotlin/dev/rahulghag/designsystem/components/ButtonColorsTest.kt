package dev.rahulghag.designsystem.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.luminance
import dev.rahulghag.designsystem.tokens.darkColors
import dev.rahulghag.designsystem.tokens.lightColors
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class ButtonColorsTest {

    @TestFactory
    fun `every variant's label meets WCAG AA in both themes`(): List<DynamicTest> =
        listOf(lightColors(), darkColors()).flatMap { colors ->
            val theme = if (colors.isDark) "dark" else "light"
            ButtonVariant.entries.map { variant ->
                DynamicTest.dynamicTest("$theme $variant") {
                    val button = colors.buttonColors(variant)
                    // Tertiary has no container; its label sits on whatever is behind it.
                    val background = button.container.compositeOver(colors.background)
                    val ratio = contrast(button.content, background)
                    assertTrue(ratio >= 4.5, "$theme $variant contrast is ${"%.2f".format(ratio)}")
                }
            }
        }

    @Test
    fun `destructive uses the error role`() {
        val colors = lightColors()
        val destructive = colors.buttonColors(ButtonVariant.Destructive)

        assertEquals(colors.error, destructive.container)
        assertEquals(colors.onError, destructive.content)
    }

    @Test
    fun `disabled looks the same for every filled variant`() {
        val colors = lightColors()
        val disabled = listOf(ButtonVariant.Primary, ButtonVariant.Secondary, ButtonVariant.Destructive)
            .map { colors.buttonColors(it).let { c -> c.disabledContainer to c.disabledContent } }
            .toSet()

        assertEquals(1, disabled.size)
    }

    @Test
    fun `tertiary stays transparent when disabled`() {
        assertEquals(Color.Transparent, lightColors().buttonColors(ButtonVariant.Tertiary).disabledContainer)
    }

    private fun contrast(a: Color, b: Color): Double {
        val la = a.luminance() + 0.05
        val lb = b.luminance() + 0.05
        return maxOf(la, lb) / minOf(la, lb)
    }
}
