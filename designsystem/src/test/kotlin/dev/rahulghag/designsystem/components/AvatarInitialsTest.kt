package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class AvatarInitialsTest {

    @Test
    fun `first and last word`() {
        assertEquals("RG", initials("Rahul Ghag"))
        assertEquals("RG", initials("Rahul Vijay Ghag"))
    }

    @Test
    fun `single word gives one letter`() {
        assertEquals("R", initials("rahul"))
    }

    @Test
    fun `extra whitespace is ignored`() {
        assertEquals("AB", initials("  ada \t  byron  "))
    }

    @Test
    fun `blank name gives no initials`() {
        assertEquals("", initials("   "))
    }

    @Test
    fun `non-Latin names keep their first character`() {
        assertEquals("रघ", initials("राहुल घाग"))
    }

    @Test
    fun `characters outside the BMP are not split`() {
        // U+1D400 MATHEMATICAL BOLD CAPITAL A is a surrogate pair in UTF-16.
        assertEquals("\uD835\uDC00", initials("\uD835\uDC00lpha"))
    }

    @Test
    fun `same name always gets the same colour, ignoring case and padding`() {
        assertEquals(avatarColorIndex("Rahul Ghag", 3), avatarColorIndex(" rahul ghag ", 3))
    }

    @Test
    fun `colour index stays in range for negative hash codes`() {
        val names = listOf("Rahul Ghag", "Ada Lovelace", "polygenelubricants", "", "zz")
        names.forEach { assertEquals(true, avatarColorIndex(it, 3) in 0..2, it) }
    }
}
