package dev.rahulghag.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * The bar at the top of a screen: optional navigation button, a single-line title and trailing
 * actions.
 *
 * [scrolled] is a plain boolean rather than a scroll-behaviour object: the screen already knows
 * whether its list is scrolled (`listState.canScrollBackward`), and passing that in keeps the bar
 * stateless and trivially previewable. When true the container shifts to `surfaceVariant` so the bar
 * separates from the content under it.
 *
 * The title is marked as a heading, so TalkBack users can jump to it with heading navigation.
 */
@Composable
fun DsTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    scrolled: Boolean = false,
    windowInsets: WindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
) {
    val container by animateColorAsState(AppTheme.colors.topAppBarContainer(scrolled), label = "topAppBarContainer")
    Surface(modifier = modifier.fillMaxWidth(), color = container, contentColor = AppTheme.colors.onSurface) {
        Row(
            modifier = Modifier
                .windowInsetsPadding(windowInsets)
                .height(TopAppBarHeight)
                .padding(horizontal = AppTheme.spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (navigationIcon != null) {
                Box(contentAlignment = Alignment.Center) { navigationIcon() }
            }
            Text(
                text = title,
                style = AppTheme.typography.titleLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = AppTheme.spacing.md)
                    .semantics { heading() },
            )
            actions()
        }
    }
}

/**
 * The standard "up" button for [DsTopAppBar.navigationIcon]. The arrow mirrors in right-to-left
 * layouts, and the label says where it goes rather than what it looks like.
 */
@Composable
fun DsBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String = stringResource(R.string.designsystem_navigate_up),
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(painter = painterResource(R.drawable.designsystem_ic_arrow_back), contentDescription = contentDescription)
    }
}

private val TopAppBarHeight = 64.dp
