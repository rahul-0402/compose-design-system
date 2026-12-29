package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SnackbarMessageTest {

    @Test
    fun `message is capped at two lines at default and slightly larger text`() {
        assertEquals(2, snackbarMessageMaxLines(1f))
        assertEquals(2, snackbarMessageMaxLines(1.15f))
    }

    @Test
    fun `message is never cut off at large text sizes`() {
        assertEquals(Int.MAX_VALUE, snackbarMessageMaxLines(1.3f))
        assertEquals(Int.MAX_VALUE, snackbarMessageMaxLines(2f))
    }
}
