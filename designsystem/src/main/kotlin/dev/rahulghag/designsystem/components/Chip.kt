package dev.rahulghag.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A chip the user turns on and off, typically one of several filters. Exposed to accessibility
 * services as a checkbox, so TalkBack says "checked" / "not checked".
 */
@Composable
fun DsFilterChip(
    label: String,
    selected: Boolean,
    onSelectedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val colors = AppTheme.colors
    val container = if (selected) colors.secondaryContainer else colors.surface
    val content = if (selected) colors.onSecondaryContainer else colors.onSurfaceVariant
    Surface(
        checked = selected,
        onCheckedChange = onSelectedChange,
        modifier = modifier
            .defaultMinSize(minHeight = ChipHeight)
            .semantics { role = Role.Checkbox },
        enabled = enabled,
        shape = AppTheme.shapes.small,
        color = container,
        contentColor = content,
        border = if (selected) null else BorderStroke(1.dp, colors.outline),
    ) {
        ChipLabel(label, enabled, Modifier.padding(horizontal = AppTheme.spacing.lg))
    }
}

/**
 * A chip that represents something the user entered or picked, such as a recipient or a tag,
 * with a remove button. The remove button is its own 48dp touch target and is labelled
 * "Remove [label]" for screen readers.
 */
@Composable
fun DsInputChip(label: String, onRemove: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    val colors = AppTheme.colors
    Surface(
        modifier = modifier.defaultMinSize(minHeight = ChipHeight),
        shape = AppTheme.shapes.small,
        color = colors.surface,
        contentColor = colors.onSurfaceVariant,
        border = BorderStroke(1.dp, colors.outline),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start) {
            ChipLabel(label, enabled, Modifier.padding(start = AppTheme.spacing.md))
            IconButton(onClick = onRemove, enabled = enabled) {
                Icon(
                    painter = painterResource(R.drawable.designsystem_ic_close),
                    contentDescription = stringResource(R.string.designsystem_remove_chip, label),
                    modifier = Modifier.size(RemoveIconSize),
                )
            }
        }
    }
}

@Composable
private fun ChipLabel(text: String, enabled: Boolean, modifier: Modifier) {
    Box(modifier = modifier.defaultMinSize(minHeight = ChipHeight), contentAlignment = Alignment.CenterStart) {
        Text(
            text = text,
            style = AppTheme.typography.labelLarge,
            color = if (enabled) Color.Unspecified else AppTheme.colors.onSurface.copy(alpha = DISABLED_ALPHA),
        )
    }
}

// Visually 32dp like Material chips; the toggleable Surface and IconButton keep a 48dp touch target.
private val ChipHeight = 32.dp
private val RemoveIconSize = 18.dp
private const val DISABLED_ALPHA = 0.38f
