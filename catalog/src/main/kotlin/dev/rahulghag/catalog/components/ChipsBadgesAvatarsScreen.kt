package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.AvatarSize
import dev.rahulghag.designsystem.components.DsAvatar
import dev.rahulghag.designsystem.components.DsBadge
import dev.rahulghag.designsystem.components.DsFilterChip
import dev.rahulghag.designsystem.components.DsInputChip
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun ChipsBadgesAvatarsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    TokenList(contentPadding, modifier) {
        item(key = "filter") { FilterChips() }
        item(key = "input") { InputChips() }
        item(key = "badges") { Badges() }
        item(key = "avatars") { Avatars() }
    }
}

@Composable
private fun FilterChips() {
    val selected = remember { mutableStateListOf("Open") }
    Column {
        TokenLabel("Filter chips", "toggle, announced as checkboxes")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            listOf("Open", "Assigned to me", "High priority").forEach { label ->
                DsFilterChip(
                    label = label,
                    selected = label in selected,
                    onSelectedChange = { on -> if (on) selected += label else selected -= label },
                )
            }
            DsFilterChip(label = "Archived", selected = false, onSelectedChange = {}, enabled = false)
        }
    }
}

@Composable
private fun InputChips() {
    val people = remember { mutableStateListOf("Asha", "Vikram", "Meera") }
    Column {
        TokenLabel("Input chips", "remove button is its own touch target")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            people.forEach { name -> DsInputChip(label = name, onRemove = { people -= name }) }
        }
    }
}

@Composable
private fun Badges() {
    Column {
        TokenLabel("Badges", "dot, count, capped at 99+")
        Row(
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xl),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            DsBadge()
            DsBadge(count = 3)
            DsBadge(count = 120)
            Box {
                DsAvatar(name = "Asha Rao")
                DsBadge(count = 2, modifier = Modifier.align(Alignment.TopEnd))
            }
        }
    }
}

@Composable
private fun Avatars() {
    Column {
        TokenLabel("Avatars", "initials with a colour stable per name")
        Row(
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AvatarSize.entries.forEach { size -> DsAvatar(name = "Rahul Ghag", size = size) }
            DsAvatar(name = "Meera")
            DsAvatar(name = "Vikram Singh")
            DsAvatar(name = "राहुल घाग")
        }
    }
}
