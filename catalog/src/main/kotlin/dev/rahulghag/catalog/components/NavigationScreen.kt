package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.R
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.DsBackButton
import dev.rahulghag.designsystem.components.DsBottomNavigation
import dev.rahulghag.designsystem.components.DsCard
import dev.rahulghag.designsystem.components.DsTopAppBar
import dev.rahulghag.designsystem.components.NavBadge
import dev.rahulghag.designsystem.components.NavDestination
import dev.rahulghag.designsystem.theme.AppTheme

private val destinations = listOf(
    NavDestination("home", "Home", R.drawable.ic_home),
    NavDestination("search", "Search", R.drawable.ic_search),
    NavDestination("inbox", "Inbox", R.drawable.ic_inbox, badge = NavBadge.Count(3)),
    NavDestination("profile", "Profile", R.drawable.ic_person, badge = NavBadge.Dot),
)

@Composable
internal fun NavigationScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    TokenList(contentPadding, modifier) {
        item(key = "app-bar") {
            Column {
                TokenLabel("Top app bar", "title, back button, actions")
                DsCard {
                    DsTopAppBar(title = "Order #4821", navigationIcon = { DsBackButton(onClick = {}) })
                }
            }
        }
        item(key = "bottom-nav") { BottomNavigationDemo() }
    }
}

@Composable
private fun BottomNavigationDemo() {
    var selected by rememberSaveable { mutableStateOf(destinations.first().key) }
    Column {
        TokenLabel("Bottom navigation", "selection is owned by the caller")
        DsCard {
            Text(
                text = "Selected: $selected",
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.onSurfaceVariant,
            )
            DsBottomNavigation(destinations = destinations, selectedKey = selected, onSelect = { selected = it.key })
        }
    }
}
