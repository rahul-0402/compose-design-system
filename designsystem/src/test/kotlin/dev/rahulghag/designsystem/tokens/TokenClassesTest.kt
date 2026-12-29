package dev.rahulghag.designsystem.tokens

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.lang.reflect.Field
import java.lang.reflect.Modifier
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.TestFactory

/**
 * The token classes write equals, hashCode, copy and toString by hand (see ADR 0002), so a token added to
 * the constructor and forgotten in one of them would compile. These tests change one backing field at a
 * time and check that each of the four notices.
 */
class TokenClassesTest {

    @TestFactory
    fun colors() = everyField(lightColors()) { it.copy() }

    @TestFactory
    fun typography() = everyField(defaultTypography()) { it.copy() }

    @TestFactory
    fun spacing() = everyField(DsSpacing()) { it.copy() }

    @TestFactory
    fun shapes() = everyField(DsShapes()) { it.copy() }

    @TestFactory
    fun elevation() = everyField(DsElevation()) { it.copy() }

    private fun <T : Any> everyField(base: T, copy: (T) -> T): List<DynamicTest> {
        val fields = base.javaClass.declaredFields.filterNot { Modifier.isStatic(it.modifiers) || it.isSynthetic }
        check(fields.isNotEmpty()) { "${base.javaClass.simpleName} has no fields" }

        return fields.map { field ->
            dynamicTest(field.name) {
                val changed = copy(base).also { field.setChanged(it) }

                assertNotEquals(base, changed, "equals ignores ${field.name}")
                assertNotEquals(base.hashCode(), changed.hashCode(), "hashCode ignores ${field.name}")
                assertEquals(changed, copy(changed), "copy() drops ${field.name}")
                // Word boundary, so xxs= doesn't count as xs=.
                val named = Regex("\\b${field.name}=").containsMatchIn(changed.toString())
                assertTrue(named, "toString leaves out ${field.name}")
            }
        }
    }

    // Value classes are stored unboxed: Color as a packed long, Dp as a float. Flipping bit 32 of an sRGB
    // colour changes the lowest bit of its blue channel.
    private fun Field.setChanged(target: Any) {
        isAccessible = true
        val new: Any = when (val old = get(target)) {
            is Long -> old xor (1L shl 32)
            is Float -> old + 1f
            is Boolean -> !old
            is TextStyle -> old.copy(fontSize = 99.sp)
            is CornerBasedShape -> RoundedCornerShape(99.dp)
            else -> error("No test value for $name of type ${type.name}; add one here")
        }
        set(target, new)
    }
}
