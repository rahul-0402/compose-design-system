package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsButton
import dev.rahulghag.designsystem.components.DsDialog
import dev.rahulghag.designsystem.components.DsFilterChip
import dev.rahulghag.designsystem.components.DsListItem
import dev.rahulghag.designsystem.components.DsModalBottomSheet
import dev.rahulghag.designsystem.theme.AppTheme

private enum class Demo { Confirm, Destructive, WithContent, Sheet, TallSheet }

@Composable
internal fun DialogsSheetsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    var open by remember { mutableStateOf<Demo?>(null) }
    var outcome by remember { mutableStateOf("Nothing yet") }
    val close: (String) -> Unit = { result ->
        outcome = result
        open = null
    }

    TokenList(contentPadding, modifier) {
        item(key = "dialogs") { TokenLabel("Dialogs", "the caller decides when they close") }
        item(key = "confirm") {
            DsButton(text = "Confirm dialog", onClick = { open = Demo.Confirm })
        }
        item(key = "destructive") {
            DsButton(text = "Destructive dialog", onClick = {
                open = Demo.Destructive
            }, variant = ButtonVariant.Secondary)
        }
        item(key = "content") {
            DsButton(text = "Dialog with content", onClick = {
                open = Demo.WithContent
            }, variant = ButtonVariant.Secondary)
        }
        item(key = "sheets") { TokenLabel("Bottom sheets", "animate out before leaving composition") }
        item(key = "sheet") {
            DsButton(text = "Bottom sheet", onClick = { open = Demo.Sheet })
        }
        item(key = "tall-sheet") {
            DsButton(text = "Tall sheet, opens half-way", onClick = {
                open = Demo.TallSheet
            }, variant = ButtonVariant.Secondary)
        }
        item(key = "outcome") {
            Text(
                text = "Last result: $outcome",
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.onSurfaceVariant,
            )
        }
    }

    when (open) {
        Demo.Confirm -> DsDialog(
            title = "Turn on sync?",
            text = "Your notes will be backed up and available on your other devices.",
            confirmLabel = "Turn on",
            onConfirm = { close("Sync turned on") },
            onDismissRequest = { close("Dismissed") },
        )

        Demo.Destructive -> DsDialog(
            title = "Delete 3 notes?",
            text = "They'll be removed from all your devices. This can't be undone.",
            confirmLabel = "Delete",
            onConfirm = { close("Deleted") },
            onDismissRequest = { close("Dismissed") },
            destructive = true,
        )

        Demo.WithContent -> LabelsDialog(onDone = { labels ->
            close("Labels: ${labels.ifEmpty { setOf("none") }.joinToString()}")
        })

        else -> Unit
    }

    DsModalBottomSheet(
        visible = open == Demo.Sheet,
        onDismissRequest = { close("Sheet dismissed") },
        title = "Share note",
    ) {
        listOf("Copy link", "Send as text", "Export as PDF").forEach { option ->
            DsListItem(headline = option, onClick = { close(option) })
        }
    }

    DsModalBottomSheet(
        visible = open == Demo.TallSheet,
        onDismissRequest = { close("Tall sheet dismissed") },
        title = "Move to folder",
        skipPartiallyExpanded = false,
    ) {
        (1..20).forEach { n -> DsListItem(headline = "Folder $n", onClick = { close("Moved to folder $n") }) }
    }
}

@Composable
private fun LabelsDialog(onDone: (Set<String>) -> Unit) {
    var selected by remember { mutableStateOf(setOf("Work")) }
    DsDialog(
        title = "Labels",
        confirmLabel = "Done",
        onConfirm = { onDone(selected) },
        onDismissRequest = { onDone(selected) },
        dismissLabel = null,
    ) {
        listOf("Work", "Personal", "Ideas").forEach { label ->
            DsFilterChip(
                label = label,
                selected = label in selected,
                onSelectedChange = { on -> selected = if (on) selected + label else selected - label },
            )
        }
    }
}
