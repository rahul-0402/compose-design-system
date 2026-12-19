package dev.rahulghag.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A modal dialog that asks the user to confirm or decide something before going on.
 *
 * Compose it only while it should be visible (`if (showDialog) DsDialog(...)`). Tapping outside,
 * pressing back or the dismiss button all call [onDismissRequest]; [onConfirm] is only the confirm
 * button. Neither closes the dialog by itself: the caller decides, so a failed action can keep it
 * open.
 *
 * Use [destructive] when confirming deletes something or can't be undone: the confirm button
 * then uses the error colour. Label it with the action ("Delete"), not "OK".
 *
 * [content] goes between the text and the buttons, for a short form or a list of choices.
 */
@Composable
fun DsDialog(
    title: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    text: String? = null,
    dismissLabel: String? = "Cancel",
    destructive: Boolean = false,
    content: (@Composable ColumnScope.() -> Unit)? = null,
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Surface(
            // The pane title is what TalkBack announces when the dialog window appears.
            modifier = modifier
                .widthIn(min = MinWidth, max = MaxWidth)
                .semantics { paneTitle = title },
            shape = AppTheme.shapes.extraLarge,
            color = AppTheme.colors.surface,
            contentColor = AppTheme.colors.onSurface,
            shadowElevation = AppTheme.elevation.level3,
        ) {
            Column(Modifier.padding(AppTheme.spacing.xl)) {
                Text(
                    text = title,
                    style = AppTheme.typography.headlineSmall,
                    modifier = Modifier.semantics { heading() },
                )
                if (text != null) {
                    Text(
                        text = text,
                        style = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onSurfaceVariant,
                        modifier = Modifier.padding(top = AppTheme.spacing.lg),
                    )
                }
                if (content != null) {
                    Column(Modifier.padding(top = AppTheme.spacing.lg), content = content)
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppTheme.spacing.xl),
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm, Alignment.End),
                ) {
                    if (dismissLabel != null) {
                        DsButton(text = dismissLabel, onClick = onDismissRequest, variant = ButtonVariant.Tertiary)
                    }
                    DsButton(text = confirmLabel, onClick = onConfirm, variant = dialogConfirmVariant(destructive))
                }
            }
        }
    }
}

internal fun dialogConfirmVariant(destructive: Boolean): ButtonVariant =
    if (destructive) ButtonVariant.Destructive else ButtonVariant.Primary

private val MinWidth = 280.dp
private val MaxWidth = 560.dp
