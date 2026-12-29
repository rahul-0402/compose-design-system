package dev.rahulghag.designsystem.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import dev.rahulghag.designsystem.components.navigationBarContainer
import dev.rahulghag.designsystem.components.navigationItemColors
import dev.rahulghag.designsystem.components.topAppBarContainer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class ColorContrastTest {

    @TestFactory
    fun `every on-colour meets WCAG AA on its container`(): List<DynamicTest> =
        listOf(lightColors(), darkColors()).flatMap { colors ->
            val theme = if (colors.isDark) "dark" else "light"
            pairs(colors).map { (name, pair) ->
                DynamicTest.dynamicTest("$theme $name") {
                    val ratio = contrast(pair.first, pair.second)
                    assertTrue(ratio >= AA_NORMAL_TEXT, "$theme $name contrast is ${"%.2f".format(ratio)}")
                }
            }
        }

    // Pairs that aren't an on-colour and its container, but that components draw anyway: text in an
    // accent colour on a surface, and text on the container a component switches to when its state changes.
    @TestFactory
    fun `text colours meet WCAG AA where components draw them`(): List<DynamicTest> =
        listOf(lightColors(), darkColors()).flatMap { colors ->
            val theme = if (colors.isDark) "dark" else "light"
            componentTextPairs(colors).map { (name, pair) ->
                DynamicTest.dynamicTest("$theme $name") {
                    val ratio = contrast(pair.first, pair.second)
                    assertTrue(ratio >= AA_NORMAL_TEXT, "$theme $name contrast is ${"%.2f".format(ratio)}")
                }
            }
        }

    // WCAG 1.4.11: borders, indicators and icons that carry meaning need 3:1 against what's next to them.
    @TestFactory
    fun `meaningful non-text parts meet 3 to 1`(): List<DynamicTest> =
        listOf(lightColors(), darkColors()).flatMap { colors ->
            val theme = if (colors.isDark) "dark" else "light"
            componentNonTextPairs(colors).map { (name, pair) ->
                DynamicTest.dynamicTest("$theme $name") {
                    val ratio = contrast(pair.first, pair.second)
                    assertTrue(ratio >= AA_NON_TEXT, "$theme $name contrast is ${"%.2f".format(ratio)}")
                }
            }
        }

    @Test
    fun `outline is visible against surface in both themes`() {
        listOf(lightColors(), darkColors()).forEach { colors ->
            assertTrue(contrast(colors.outline, colors.surface) >= AA_NON_TEXT)
        }
    }

    @Test
    fun `contrast of black on white is 21`() {
        assertEquals(21.0, contrast(Color.Black, Color.White), 0.01)
    }

    private fun pairs(c: DsColors) = mapOf(
        "onPrimary/primary" to (c.onPrimary to c.primary),
        "onPrimaryContainer/primaryContainer" to (c.onPrimaryContainer to c.primaryContainer),
        "onSecondary/secondary" to (c.onSecondary to c.secondary),
        "onSecondaryContainer/secondaryContainer" to (c.onSecondaryContainer to c.secondaryContainer),
        "onBackground/background" to (c.onBackground to c.background),
        "onSurface/surface" to (c.onSurface to c.surface),
        "onSurfaceVariant/surfaceVariant" to (c.onSurfaceVariant to c.surfaceVariant),
        "onError/error" to (c.onError to c.error),
        "onSuccess/success" to (c.onSuccess to c.success),
        "onWarning/warning" to (c.onWarning to c.warning),
        "onInverseSurface/inverseSurface" to (c.onInverseSurface to c.inverseSurface),
        "inversePrimary/inverseSurface" to (c.inversePrimary to c.inverseSurface),
    )

    private fun componentTextPairs(c: DsColors) = mapOf(
        "text field error text on surface" to (c.error to c.surface),
        "text field focused label on surface" to (c.primary to c.surface),
        "helper text and chip label on surface" to (c.onSurfaceVariant to c.surface),
        "state message on background" to (c.onSurfaceVariant to c.background),
        "scrolled top app bar title" to (c.onSurface to c.topAppBarContainer(scrolled = true)),
        "selected navigation label" to (c.navigationItemColors(true).label to c.navigationBarContainer()),
        "unselected navigation label" to (c.navigationItemColors(false).label to c.navigationBarContainer()),
        "badge count" to (c.onError to c.error),
    )

    private fun componentNonTextPairs(c: DsColors) = mapOf(
        "text field and chip border on background" to (c.outline to c.background),
        "text field focused border on surface" to (c.primary to c.surface),
        "badge dot on navigation bar" to (c.error to c.navigationBarContainer()),
        "selected navigation icon on its indicator" to
            (c.navigationItemColors(true).icon to c.navigationItemColors(true).indicator),
        "unselected navigation icon on the bar" to (c.navigationItemColors(false).icon to c.navigationBarContainer()),
        "loading spinner on background" to (c.primary to c.background),
    )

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
