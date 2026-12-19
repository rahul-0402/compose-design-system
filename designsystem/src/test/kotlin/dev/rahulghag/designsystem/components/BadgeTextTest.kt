package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BadgeTextTest {

    @Test
    fun `no count is a dot`() {
        assertNull(badgeText(null))
        assertEquals("New", badgeDescription(null))
    }

    @Test
    fun `counts up to the cap show as is`() {
        assertEquals("1", badgeText(1))
        assertEquals("99", badgeText(99))
    }

    @Test
    fun `counts over the cap are capped but still spoken in full`() {
        assertEquals("99+", badgeText(120))
        assertEquals("120 new", badgeDescription(120))
    }

    @Test
    fun `custom cap`() {
        assertEquals("9+", badgeText(10, max = 9))
    }

    @Test
    fun `non-positive cap is a programming error`() {
        assertThrows<IllegalArgumentException> { badgeText(5, max = 0) }
    }
}
