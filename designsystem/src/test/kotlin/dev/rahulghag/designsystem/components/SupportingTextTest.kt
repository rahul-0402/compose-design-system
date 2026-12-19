package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class SupportingTextTest {

    @Test
    fun `helper text shows when there is no error`() {
        val text = supportingText(helper = "We'll never share it", error = null, length = 3, maxLength = null)

        assertEquals(SupportingText(message = "We'll never share it", counter = null, isError = false), text)
    }

    @Test
    fun `error replaces helper text`() {
        val text =
            supportingText(helper = "We'll never share it", error = "Enter a valid email", length = 3, maxLength = null)

        assertEquals("Enter a valid email", text.message)
        assertTrue(text.isError)
    }

    @Test
    fun `counter shows length against the limit`() {
        assertEquals("12/50", supportingText(helper = null, error = null, length = 12, maxLength = 50).counter)
    }

    @Test
    fun `exactly at the limit is fine, one over is an error`() {
        assertFalse(supportingText(helper = null, error = null, length = 50, maxLength = 50).isError)
        assertTrue(supportingText(helper = null, error = null, length = 51, maxLength = 50).isError)
    }

    @Test
    fun `over the limit keeps the helper text as the message`() {
        val text = supportingText(helper = "Shown on your profile", error = null, length = 51, maxLength = 50)

        assertEquals("Shown on your profile", text.message)
        assertEquals("51/50", text.counter)
    }

    @Test
    fun `nothing to show gives no message and no counter`() {
        val text = supportingText(helper = null, error = null, length = 0, maxLength = null)

        assertNull(text.message)
        assertNull(text.counter)
    }

    @Test
    fun `a non-positive limit is a programming error`() {
        assertThrows<IllegalArgumentException> {
            supportingText(helper = null, error = null, length = 0, maxLength = 0)
        }
    }
}
