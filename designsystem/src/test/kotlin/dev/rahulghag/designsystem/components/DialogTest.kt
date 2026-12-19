package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class DialogTest {

    @Test
    fun `a destructive dialog's confirm button uses the destructive variant`() {
        assertEquals(ButtonVariant.Destructive, dialogConfirmVariant(destructive = true))
    }

    @Test
    fun `an ordinary dialog's confirm button is the primary action`() {
        assertEquals(ButtonVariant.Primary, dialogConfirmVariant(destructive = false))
    }
}
