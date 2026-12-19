package dev.rahulghag.designsystem.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class NavDestinationTest {

    private fun destinations(vararg keys: String) = keys.map { NavDestination(key = it, label = it, icon = 0) }

    @Test
    fun `three to five unique destinations with a valid selection pass`() {
        // Throwing fails the test.
        validateDestinations(destinations("home", "search", "inbox"), "home")
        validateDestinations(destinations("a", "b", "c", "d", "e"), "e")
    }

    @Test
    fun `fewer than three or more than five destinations are rejected`() {
        assertThrows<IllegalArgumentException> { validateDestinations(destinations("a", "b"), "a") }
        assertThrows<IllegalArgumentException> { validateDestinations(destinations("a", "b", "c", "d", "e", "f"), "a") }
    }

    @Test
    fun `duplicate keys are rejected and named`() {
        val error =
            assertThrows<IllegalArgumentException> {
                validateDestinations(destinations("home", "inbox", "home"), "home")
            }

        assertEquals("Duplicate destination keys: [home]", error.message)
    }

    @Test
    fun `selected key must exist`() {
        assertThrows<IllegalArgumentException> { validateDestinations(destinations("a", "b", "c"), "missing") }
    }

    @Test
    fun `description includes the badge`() {
        val inbox = NavDestination("inbox", "Inbox", icon = 0)

        assertEquals("Inbox", navItemDescription(inbox))
        assertEquals("Inbox, new", navItemDescription(inbox.copy(badge = NavBadge.Dot)))
        assertEquals("Inbox, 120 new", navItemDescription(inbox.copy(badge = NavBadge.Count(120))))
    }

    @Test
    fun `badge count must be positive`() {
        assertThrows<IllegalArgumentException> { NavBadge.Count(0) }
    }
}
