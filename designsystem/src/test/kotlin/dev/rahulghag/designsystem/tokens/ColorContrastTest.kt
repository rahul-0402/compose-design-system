package dev.rahulghag.designsystem.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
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
