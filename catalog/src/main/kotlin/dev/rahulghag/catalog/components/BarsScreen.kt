package dev.rahulghag.catalog.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import dev.rahulghag.catalog.R
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.DsBackButton
import dev.rahulghag.designsystem.components.DsBadge
import dev.rahulghag.designsystem.components.DsNavigationBar
import dev.rahulghag.designsystem.components.DsNavigationBarItem
import dev.rahulghag.designsystem.components.DsTopAppBar
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun BarsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    TokenList(contentPadding, modifier) {
        item(key = "top-label") { TokenLabel("Top app bar", "at rest") }
        item(key = "top") { Framed { SampleTopAppBar(scrolled = false) } }
        item(key = "top-scrolled-label") { TokenLabel("Top app bar", "content scrolled under it") }
        item(key = "top-scrolled") { Framed { SampleTopAppBar(scrolled = true) } }
        item(key = "nav-label") { TokenLabel("Navigation bar", "tap to switch; badges merge into the label") }
        item(key = "nav") { Framed { SampleNavigationBar() } }
    }
}

// The samples sit inside a page that already handles insets, so they draw none of their own.
@Composable
private fun SampleTopAppBar(scrolled: Boolean) {
    DsTopAppBar(
        title = "Conversations",
        navigationIcon = { DsBackButton(onClick = {}) },
        actions = {
            IconButton(onClick = {}) { Icon(painterResource(R.drawable.ic_search), contentDescription = "Search") }
        },
        scrolled = scrolled,
        windowInsets = WindowInsets(0),
    )
}

private enum class Destination(val label: String, val icon: Int, val selectedIcon: Int) {
    Home("Home", R.drawable.ic_home, R.drawable.ic_home_filled),
    Search("Search", R.drawable.ic_search, R.drawable.ic_search),
    Inbox("Inbox", R.drawable.ic_inbox, R.drawable.ic_inbox_filled),
    Profile("Profile", R.drawable.ic_person, R.drawable.ic_person_filled),
}

@Composable
private fun SampleNavigationBar() {
    var current by remember { mutableStateOf(Destination.Home) }
    DsNavigationBar(windowInsets = WindowInsets(0)) {
        Destination.entries.forEach { destination ->
            DsNavigationBarItem(
                selected = destination == current,
                onClick = { current = destination },
                icon = painterResource(destination.icon),
                selectedIcon = painterResource(destination.selectedIcon),
                label = destination.label,
                badge = when (destination) {
                    Destination.Inbox -> ({ DsBadge(count = 3) })
                    Destination.Profile -> ({ DsBadge() })
                    else -> null
                },
            )
        }
    }
}

@Composable
private fun Framed(content: @Composable () -> Unit) {
    Surface(
        shape = AppTheme.shapes.medium,
        border = BorderStroke(1.dp, AppTheme.colors.outline),
        color = AppTheme.colors.background,
    ) {
        Column { content() }
    }
}
