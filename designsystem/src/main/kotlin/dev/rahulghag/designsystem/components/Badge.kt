package dev.rahulghag.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A small indicator for new or unread items. With [count] it shows the number (capped at 99+);
 * without, a dot. When there's nothing new, don't render a badge at all: a badge with zero
 * still reads as "look here", so a count of zero or less is rejected.
 */
@Composable
fun DsBadge(modifier: Modifier = Modifier, count: Int? = null) {
    require(count == null || count > 0) { "Hide the badge instead of showing a count of $count" }
    val colors = AppTheme.colors
    val text = badgeText(count)
    // The full number, so TalkBack says "120 new" and not "99 plus".
    val description = if (count == null) {
        stringResource(R.string.designsystem_badge_new)
    } else {
        pluralStringResource(R.plurals.designsystem_badge_count, count, count)
    }
    val semantics = Modifier.semantics { contentDescription = description }
    if (text == null) {
        Box(
            modifier
                .then(semantics)
                .size(DotSize)
                .background(colors.error, AppTheme.shapes.full),
        )
    } else {
        Box(
            modifier = modifier
                .then(semantics)
                .defaultMinSize(minWidth = CountHeight, minHeight = CountHeight)
                .background(colors.error, AppTheme.shapes.full)
                .padding(horizontal = AppTheme.spacing.xs),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = text, style = AppTheme.typography.labelSmall, color = colors.onError)
        }
    }
}

private val DotSize = 6.dp
private val CountHeight = 16.dp
