package dev.rahulghag.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.theme.AppTheme

enum class CardStyle {
    /** Flat with a 1dp outline. The default: lists of cards stay calm. */
    Outlined,

    /** Raised. For the one card that should stand out, such as a summary at the top of a screen. */
    Elevated,
}

/**
 * A container for one piece of content. Pass [onClick] to make the whole card one tap target;
 * it then gets the button role, a ripple and keyboard focus.
 *
 * A clickable card reads its text as its label. Don't put a [DsListItem] in one: the list item
 * merges its own text into a separate node, so TalkBack stops on a card with no label and then on
 * the row. Use plain text, or make the list item itself clickable instead of the card.
 */
@Composable
fun DsCard(
    modifier: Modifier = Modifier,
    style: CardStyle = CardStyle.Outlined,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AppTheme.colors
    val shape = AppTheme.shapes.medium
    val border = if (style == CardStyle.Outlined) BorderStroke(OutlineWidth, colors.outline) else null
    val elevation = if (style == CardStyle.Elevated) AppTheme.elevation.level2 else AppTheme.elevation.level0
    val body: @Composable () -> Unit = {
        Column(modifier = Modifier.padding(AppTheme.spacing.lg), content = content)
    }

    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            color = colors.surface,
            contentColor = colors.onSurface,
            shadowElevation = elevation,
            border = border,
            content = body,
        )
    } else {
        Surface(
            modifier = modifier,
            shape = shape,
            color = colors.surface,
            contentColor = colors.onSurface,
            shadowElevation = elevation,
            border = border,
            content = body,
        )
    }
}

private val OutlineWidth = 1.dp
