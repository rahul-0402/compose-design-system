package dev.rahulghag.catalog.foundations

import androidx.compose.ui.graphics.Color
import dev.rahulghag.designsystem.tokens.DsColors
import dev.rahulghag.designsystem.tokens.DsElevation
import dev.rahulghag.designsystem.tokens.DsShapes
import dev.rahulghag.designsystem.tokens.DsSpacing
import dev.rahulghag.designsystem.tokens.DsTypography
import dev.rahulghag.designsystem.tokens.defaultTypography
import dev.rahulghag.designsystem.tokens.lightColors
import java.lang.reflect.Modifier
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

/**
 * The catalog names tokens by hand. These tests compare those lists with the token classes'
 * properties, so adding a token without showing it in the catalog fails the build.
 */
class TokenCatalogTest {

    @Test
    fun `every colour role is shown with its on-colour`() {
        val shown = lightColors().roles().flatMap { role ->
            listOfNotNull(role.name, role.onColor?.let { "on" + role.name.replaceFirstChar(Char::uppercase) })
        }

        assertEquals(propertyNames<DsColors>() - "isDark", shown.toSet())
    }

    @Test
    fun `every type style is shown`() {
        assertEquals(propertyNames<DsTypography>(), defaultTypography().named().map { it.first }.toSet())
    }

    @Test
    fun `every spacing step is shown, smallest first`() {
        val spacing = DsSpacing()

        assertEquals(propertyNames<DsSpacing>(), spacing.named().map { it.first }.toSet())
        assertEquals(spacing.scale, spacing.named().map { it.second })
    }

    @Test
    fun `every shape is shown`() {
        assertEquals(propertyNames<DsShapes>(), DsShapes().named().map { it.first }.toSet())
    }

    @Test
    fun `elevation page covers every level`() {
        // The elevation page iterates DsElevation.levels directly; this guards that list.
        assertEquals(propertyNames<DsElevation>().size, DsElevation().levels.size)
    }

    @Test
    fun `hex drops alpha and pads to six digits`() {
        assertEquals("#00696D", Color(0xFF00696D).hex())
        assertEquals("#000000", Color(0x80000000).hex())
    }

    private inline fun <reified T> propertyNames(): Set<String> = T::class.java.declaredFields
        .filterNot { Modifier.isStatic(it.modifiers) }
        .map { it.name }
        .toSet()
}
