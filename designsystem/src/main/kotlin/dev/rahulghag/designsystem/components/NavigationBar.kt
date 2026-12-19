package dev.rahulghag.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * Bottom navigation between three to five top-level destinations. Put one [DsNavigationBarItem]
 * per destination in [content].
 *
 * The row is a selectable group, so TalkBack announces "Tab, 2 of 4" for each item.
 */
@Composable
fun DsNavigationBar(
    modifier: Modifier = Modifier,
    windowInsets: WindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal),
    content: @Composable RowScope.() -> Unit,
) {
    Surface(modifier = modifier.fillMaxWidth(), color = AppTheme.colors.navigationBarContainer()) {
        Row(
            modifier = Modifier
                .windowInsetsPadding(windowInsets)
                .height(NavigationBarHeight)
                .selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
    }
}

/**
 * One destination in a [DsNavigationBar].
 *
 * The icon is a [Painter], not a slot, so it is always drawn as decoration: the [label] is what
 * gets announced, and a caller can't accidentally make TalkBack say "Inbox, Inbox". Pass a filled
 * [selectedIcon] where the icon set has one, so selection doesn't rely on colour alone.
 *
 * [badge] is drawn on the icon's top corner, on the end side, usually a [DsBadge]. Its description is merged
 * into the item, so the item reads as "Inbox, 3 new, selected".
 */
@Composable
fun RowScope.DsNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: Painter,
    label: String,
    modifier: Modifier = Modifier,
    selectedIcon: Painter = icon,
    badge: (@Composable () -> Unit)? = null,
) {
    val colors = AppTheme.colors.navigationItemColors(selected)
    val indicator by animateColorAsState(colors.indicator, label = "navigationIndicator")
    Column(
        modifier = modifier
            .weight(1f)
            .fillMaxHeight()
            .selectable(selected = selected, onClick = onClick, role = Role.Tab),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier
                .size(width = IndicatorWidth, height = IndicatorHeight)
                .background(indicator, AppTheme.shapes.full),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = if (selected) selectedIcon else icon,
                contentDescription = null,
                tint = colors.icon,
                modifier = Modifier.size(IconSize),
            )
            if (badge != null) {
                // Anchored by its start edge just inside the icon's corner, so a wider count grows away from the icon.
                Box(Modifier.align(Alignment.TopStart).offset(x = BadgeStart, y = BadgeTop)) { badge() }
            }
        }
        Text(
            text = label,
            style = AppTheme.typography.labelSmall,
            color = colors.label,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = AppTheme.spacing.xs),
        )
    }
}

private val NavigationBarHeight = 80.dp
private val IndicatorWidth = 64.dp
private val IndicatorHeight = 32.dp
private val IconSize = 24.dp
private val BadgeStart = (IndicatorWidth + IconSize) / 2 - 6.dp
private val BadgeTop = 2.dp
