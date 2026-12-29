package dev.rahulghag.designsystem.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme
import kotlinx.coroutines.delay

/**
 * Shows the snackbars queued on [state], one at a time, and dismisses each when its time is up.
 * Put it in the scaffold's snackbar slot, or at the bottom of a `Box` above the content.
 *
 * Timeouts go through the system's accessibility timeout setting, so users who asked for more
 * time to read or act get it.
 */
@Composable
fun DsSnackbarHost(state: DsSnackbarHostState, modifier: Modifier = Modifier) {
    val current = state.current
    val accessibilityManager = LocalAccessibilityManager.current
    LaunchedEffect(current) {
        val data = current ?: return@LaunchedEffect
        val timeout = data.duration.timeoutMillis() ?: return@LaunchedEffect
        val adjusted = accessibilityManager?.calculateRecommendedTimeoutMillis(
            originalTimeoutMillis = timeout,
            containsIcons = data.withDismissAction,
            containsText = true,
            containsControls = data.actionLabel != null || data.withDismissAction,
        ) ?: timeout
        delay(adjusted)
        data.dismiss()
    }
    AnimatedContent(
        targetState = current,
        modifier = modifier,
        transitionSpec = { (fadeIn() + slideInVertically { it / 2 }) togetherWith fadeOut() },
        label = "snackbar",
    ) { data ->
        if (data != null) DsSnackbar(data)
    }
}

/**
 * A single snackbar. Usually rendered by [DsSnackbarHost]; use it directly only for previews and
 * screenshot tests.
 *
 * It's a polite live region, so TalkBack reads the message when it appears without interrupting
 * what it was already saying.
 */
@Composable
fun DsSnackbar(data: DsSnackbarData, modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
    Box(modifier.padding(AppTheme.spacing.md)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { liveRegion = LiveRegionMode.Polite },
            shape = AppTheme.shapes.small,
            color = colors.inverseSurface,
            contentColor = colors.onInverseSurface,
            shadowElevation = AppTheme.elevation.level3,
        ) {
            Row(
                modifier = Modifier
                    .heightIn(min = MinHeight)
                    .padding(start = AppTheme.spacing.lg, end = AppTheme.spacing.xs),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = data.message,
                    style = AppTheme.typography.bodyMedium,
                    maxLines = snackbarMessageMaxLines(LocalDensity.current.fontScale),
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = AppTheme.spacing.md),
                )
                if (data.actionLabel != null) {
                    TextButton(
                        onClick = data::performAction,
                        colors = ButtonDefaults.textButtonColors(contentColor = colors.inversePrimary),
                    ) {
                        Text(data.actionLabel, style = AppTheme.typography.labelLarge)
                    }
                }
                if (data.withDismissAction) {
                    IconButton(onClick = data::dismiss) {
                        Icon(
                            painter = painterResource(R.drawable.designsystem_ic_close),
                            contentDescription = stringResource(R.string.designsystem_dismiss),
                            modifier = Modifier.size(DismissIconSize),
                        )
                    }
                }
            }
        }
    }
}

private val MinHeight = 48.dp
private val DismissIconSize = 18.dp
