package dev.rahulghag.catalog

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver

enum class ThemeMode { System, Light, Dark }

/** An empty [backStack] is the home screen. */
@Immutable
data class CatalogState(
    val backStack: List<CatalogScreen> = emptyList(),
    val themeMode: ThemeMode = ThemeMode.System,
) {
    val current: CatalogScreen? get() = backStack.lastOrNull()

    companion object {
        // Saved as enum names so the state survives process death without being Parcelable.
        val Saver: Saver<CatalogState, Any> = listSaver(
            save = { state -> listOf(state.themeMode.name) + state.backStack.map { it.name } },
            restore = { saved ->
                CatalogState(
                    themeMode = ThemeMode.valueOf(saved.first()),
                    backStack = saved.drop(1).map(CatalogScreen::valueOf),
                )
            },
        )
    }
}

sealed interface CatalogIntent {
    data class Open(val screen: CatalogScreen) : CatalogIntent
    data object Back : CatalogIntent
    data object CycleTheme : CatalogIntent
}

fun reduce(state: CatalogState, intent: CatalogIntent): CatalogState = when (intent) {
    is CatalogIntent.Open ->
        if (state.current == intent.screen) state else state.copy(backStack = state.backStack + intent.screen)

    CatalogIntent.Back -> state.copy(backStack = state.backStack.dropLast(1))

    CatalogIntent.CycleTheme -> state.copy(themeMode = state.themeMode.next())
}

private fun ThemeMode.next(): ThemeMode = ThemeMode.entries[(ordinal + 1) % ThemeMode.entries.size]
