package dev.rahulghag.catalog

import androidx.compose.runtime.saveable.SaverScope
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class CatalogStateTest {

    @Test
    fun `opening screens builds a back stack and back pops it`() {
        val opened = CatalogState()
            .let { reduce(it, CatalogIntent.Open(CatalogScreen.Colors)) }
            .let { reduce(it, CatalogIntent.Open(CatalogScreen.Typography)) }

        assertEquals(listOf(CatalogScreen.Colors, CatalogScreen.Typography), opened.backStack)

        val back = reduce(opened, CatalogIntent.Back)
        assertEquals(CatalogScreen.Colors, back.current)
    }

    @Test
    fun `opening the current screen again does not stack a duplicate`() {
        val state = CatalogState(backStack = listOf(CatalogScreen.Shapes))

        assertEquals(state, reduce(state, CatalogIntent.Open(CatalogScreen.Shapes)))
    }

    @Test
    fun `back on the home screen stays on home`() {
        val state = reduce(CatalogState(), CatalogIntent.Back)

        assertNull(state.current)
    }

    @Test
    fun `theme cycles system, light, dark and wraps around`() {
        val modes = generateSequence(CatalogState()) { reduce(it, CatalogIntent.CycleTheme) }
            .take(4)
            .map { it.themeMode }
            .toList()

        assertEquals(listOf(ThemeMode.System, ThemeMode.Light, ThemeMode.Dark, ThemeMode.System), modes)
    }

    @Test
    fun `state survives a save and restore round trip`() {
        val state = CatalogState(
            backStack = listOf(CatalogScreen.Colors, CatalogScreen.Elevation),
            themeMode = ThemeMode.Dark,
        )
        val scope = SaverScope { true }

        val saved = with(CatalogState.Saver) { scope.save(state) }!!
        val restored = CatalogState.Saver.restore(saved)

        assertEquals(state, restored)
    }
}
