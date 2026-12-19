package dev.rahulghag.designsystem.theme

import androidx.compose.material3.darkColorScheme
import dev.rahulghag.designsystem.tokens.DsShapes
import dev.rahulghag.designsystem.tokens.darkColors
import dev.rahulghag.designsystem.tokens.defaultTypography
import dev.rahulghag.designsystem.tokens.lightColors
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaterialInteropTest {

    @Test
    fun `light tokens map onto the material colour scheme`() {
        val tokens = lightColors()
        val scheme = tokens.toMaterialColorScheme()

        assertEquals(tokens.primary, scheme.primary)
        assertEquals(tokens.onPrimaryContainer, scheme.onPrimaryContainer)
        assertEquals(tokens.secondaryContainer, scheme.secondaryContainer)
        assertEquals(tokens.surfaceVariant, scheme.surfaceVariant)
        assertEquals(tokens.outline, scheme.outline)
        assertEquals(tokens.error, scheme.error)
        assertEquals(tokens.inverseSurface, scheme.inverseSurface)
        assertEquals(tokens.inversePrimary, scheme.inversePrimary)
    }

    @Test
    fun `dark tokens start from the dark material scheme`() {
        val tokens = darkColors()
        val scheme = tokens.toMaterialColorScheme()

        assertEquals(tokens.background, scheme.background)
        assertEquals(tokens.onSurface, scheme.onSurface)
        // A role we don't override should come from Material's dark defaults, not the light ones.
        assertEquals(darkColorScheme().tertiary, scheme.tertiary)
    }

    @Test
    fun `typography fills every material style from our scale`() {
        val tokens = defaultTypography()
        val material = tokens.toMaterialTypography()

        assertEquals(tokens.displayLarge, material.displayLarge)
        assertEquals(tokens.displaySmall, material.displayMedium)
        assertEquals(tokens.headlineSmall, material.headlineMedium)
        assertEquals(tokens.labelLarge, material.titleSmall)
        assertEquals(tokens.bodyMedium, material.bodyMedium)
        assertEquals(tokens.labelSmall, material.labelMedium)
    }

    @Test
    fun `shapes map one to one`() {
        val tokens = DsShapes()
        val material = tokens.toMaterialShapes()

        assertEquals(tokens.extraSmall, material.extraSmall)
        assertEquals(tokens.medium, material.medium)
        assertEquals(tokens.extraLarge, material.extraLarge)
    }
}
