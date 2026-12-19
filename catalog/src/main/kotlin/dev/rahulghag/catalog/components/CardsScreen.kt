package dev.rahulghag.catalog.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.CardStyle
import dev.rahulghag.designsystem.components.DsCard
import dev.rahulghag.designsystem.components.DsListItem
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun CardsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    TokenList(contentPadding, modifier) {
        item(key = "outlined") {
            DsCard {
                Text("Outlined", style = AppTheme.typography.titleMedium)
                Text("The default. Flat, for lists of cards.", style = AppTheme.typography.bodyMedium)
            }
        }
        item(key = "elevated") {
            DsCard(style = CardStyle.Elevated) {
                Text("Elevated", style = AppTheme.typography.titleMedium)
                Text("For the one card that should stand out.", style = AppTheme.typography.bodyMedium)
            }
        }
        item(key = "clickable") { ClickableCard() }
        item(key = "list-label") { TokenLabel("List items", "one line, two lines, leading, trailing") }
        item(key = "list") { ListItemsCard() }
    }
}

@Composable
private fun ClickableCard() {
    var taps by remember { mutableIntStateOf(0) }
    DsCard(onClick = { taps++ }) {
        Text("Clickable", style = AppTheme.typography.titleMedium)
        Text("Tapped $taps times", style = AppTheme.typography.bodyMedium)
    }
}

@Composable
private fun ListItemsCard() {
    var notifications by remember { mutableStateOf(true) }
    DsCard {
        DsListItem(headline = "One line")
        HorizontalDivider(color = AppTheme.colors.surfaceVariant)
        DsListItem(
            headline = "Two lines",
            supporting = "Supporting text wraps to at most two lines and then ellipsizes",
        )
        HorizontalDivider(color = AppTheme.colors.surfaceVariant)
        DsListItem(
            headline = "Rahul Ghag",
            supporting = "Leading content",
            leading = { Initials("RG") },
            onClick = {},
        )
        HorizontalDivider(color = AppTheme.colors.surfaceVariant)
        DsListItem(
            headline = "Notifications",
            supporting = "Trailing switch keeps its own focus",
            trailing = { Switch(checked = notifications, onCheckedChange = { notifications = it }) },
        )
    }
}

// Placeholder until the avatar component lands.
@Composable
private fun Initials(text: String) {
    Box(
        modifier = Modifier
            .size(AppTheme.spacing.xxl + AppTheme.spacing.sm)
            .background(AppTheme.colors.primaryContainer, AppTheme.shapes.full),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = AppTheme.typography.labelLarge, color = AppTheme.colors.onPrimaryContainer)
    }
}
