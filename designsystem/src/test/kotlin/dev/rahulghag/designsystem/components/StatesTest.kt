package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class StatesTest {

    @Test
    fun `no label and no handler means no action`() {
        assertNull(stateAction(label = null, onAction = null))
    }

    @Test
    fun `label and handler together make an action`() {
        val onAction = {}

        assertEquals("Create note" to onAction, stateAction(label = "Create note", onAction = onAction))
    }

    @Test
    fun `a label without a handler or a handler without a label is rejected`() {
        assertThrows<IllegalArgumentException> { stateAction(label = "Create note", onAction = null) }
        assertThrows<IllegalArgumentException> { stateAction(label = null, onAction = {}) }
    }

    @Test
    fun `single skeleton line is full width`() {
        assertEquals(listOf(1f), skeletonLineWidths(1))
    }

    @Test
    fun `last of several skeleton lines is shorter`() {
        assertEquals(listOf(1f, 1f, 0.6f), skeletonLineWidths(3))
    }

    @Test
    fun `zero skeleton lines is a programming error`() {
        assertThrows<IllegalArgumentException> { skeletonLineWidths(0) }
    }
}
