package dev.rahulghag.catalog

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import dev.rahulghag.catalog.components.BarsScreen
import dev.rahulghag.catalog.components.ButtonsScreen
import dev.rahulghag.catalog.components.CardsScreen
import dev.rahulghag.catalog.components.ChipsBadgesAvatarsScreen
import dev.rahulghag.catalog.components.DialogsSheetsScreen
import dev.rahulghag.catalog.components.SkeletonsScreen
import dev.rahulghag.catalog.components.SnackbarScreen
import dev.rahulghag.catalog.components.StatesScreen
import dev.rahulghag.catalog.components.TextFieldsScreen
import dev.rahulghag.catalog.foundations.ColorsScreen
import dev.rahulghag.catalog.foundations.ElevationScreen
import dev.rahulghag.catalog.foundations.ShapesScreen
import dev.rahulghag.catalog.foundations.SpacingScreen
import dev.rahulghag.catalog.foundations.TypographyScreen
import dev.rahulghag.catalog.home.HomeScreen
import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsBackButton
import dev.rahulghag.designsystem.components.DsButton
import dev.rahulghag.designsystem.components.DsTopAppBar
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
fun CatalogApp() {
    var state by rememberSaveable(stateSaver = CatalogState.Saver) { mutableStateOf(CatalogState()) }
    val dispatch: (CatalogIntent) -> Unit = { state = reduce(state, it) }

    BackHandler(enabled = state.current != null) { dispatch(CatalogIntent.Back) }

    val darkTheme = when (state.themeMode) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
    }
    AppTheme(darkTheme = darkTheme) {
        CatalogScaffold(state = state, onIntent = dispatch)
    }
}

@Composable
private fun CatalogScaffold(state: CatalogState, onIntent: (CatalogIntent) -> Unit) {
    Scaffold(
        containerColor = AppTheme.colors.background,
        topBar = {
            DsTopAppBar(
                title = state.current?.title ?: "Design system",
                navigationIcon = if (state.current != null) {
                    { DsBackButton(onClick = { onIntent(CatalogIntent.Back) }) }
                } else {
                    null
                },
                actions = {
                    DsButton(
                        text = "Theme: ${state.themeMode.name}",
                        onClick = { onIntent(CatalogIntent.CycleTheme) },
                        variant = ButtonVariant.Tertiary,
                    )
                },
            )
        },
    ) { padding ->
        CatalogContent(
            screen = state.current,
            contentPadding = padding,
            onOpen = { onIntent(CatalogIntent.Open(it)) },
        )
    }
}

@Composable
private fun CatalogContent(screen: CatalogScreen?, contentPadding: PaddingValues, onOpen: (CatalogScreen) -> Unit) {
    when (screen) {
        null -> HomeScreen(onOpen = onOpen, contentPadding = contentPadding)
        CatalogScreen.Colors -> ColorsScreen(contentPadding)
        CatalogScreen.Typography -> TypographyScreen(contentPadding)
        CatalogScreen.Spacing -> SpacingScreen(contentPadding)
        CatalogScreen.Shapes -> ShapesScreen(contentPadding)
        CatalogScreen.Elevation -> ElevationScreen(contentPadding)
        CatalogScreen.Buttons -> ButtonsScreen(contentPadding)
        CatalogScreen.TextFields -> TextFieldsScreen(contentPadding)
        CatalogScreen.Cards -> CardsScreen(contentPadding)
        CatalogScreen.ChipsBadgesAvatars -> ChipsBadgesAvatarsScreen(contentPadding)
        CatalogScreen.Bars -> BarsScreen(contentPadding)
        CatalogScreen.Snackbar -> SnackbarScreen(contentPadding)
        CatalogScreen.DialogsSheets -> DialogsSheetsScreen(contentPadding)
        CatalogScreen.States -> StatesScreen(contentPadding)
        CatalogScreen.Skeletons -> SkeletonsScreen(contentPadding)
    }
}
