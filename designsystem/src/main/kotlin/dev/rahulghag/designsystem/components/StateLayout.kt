package dev.rahulghag.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme
import kotlinx.coroutines.delay

/**
 * Shown when a screen has nothing to display yet, e.g. an empty inbox. Give it an action when the
 * user can fix the emptiness ("Create your first note"); leave it out when they can't.
 */
@Composable
fun DsEmptyState(
    title: String,
    modifier: Modifier = Modifier,
    message: String? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    val action = stateAction(actionLabel, onAction)
    StateLayout(modifier) {
        StateText(title, message)
        action?.let { (label, onClick) -> DsButton(text = label, onClick = onClick, variant = ButtonVariant.Secondary) }
    }
}

/**
 * Shown when loading failed. Pass [onRetry] when trying again can help (network, timeout); leave it
 * out for errors a retry won't fix. Announced politely to accessibility services when it appears.
 */
@Composable
fun DsErrorState(
    title: String,
    onRetry: (() -> Unit)?,
    modifier: Modifier = Modifier,
    message: String? = null,
    retryLabel: String = stringResource(R.string.designsystem_try_again),
) {
    StateLayout(modifier.semantics { liveRegion = LiveRegionMode.Polite }) {
        StateText(title, message)
        if (onRetry != null) DsButton(text = retryLabel, onClick = onRetry)
    }
}

/**
 * Full-area loading indicator. Stays invisible for [showAfterMillis] so fast loads don't flash a
 * spinner; prefer skeletons ([DsSkeleton]) when the layout of the content is known.
 */
@Composable
fun DsLoadingState(
    modifier: Modifier = Modifier,
    message: String? = null,
    showAfterMillis: Long = DEFAULT_LOADING_DELAY_MILLIS,
) {
    require(showAfterMillis >= 0) { "showAfterMillis must not be negative, was $showAfterMillis" }
    var visible by rememberSaveable { mutableStateOf(showAfterMillis == 0L) }
    LaunchedEffect(showAfterMillis) {
        delay(showAfterMillis)
        visible = true
    }
    if (!visible) return
    StateLayout(modifier.semantics { liveRegion = LiveRegionMode.Polite }) {
        CircularProgressIndicator(modifier = Modifier.size(SpinnerSize), color = AppTheme.colors.primary)
        if (message != null) {
            Text(
                message,
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

/** An action needs both a label and a handler; one without the other is a caller bug. */
internal fun stateAction(label: String?, onAction: (() -> Unit)?): Pair<String, () -> Unit>? {
    require((label == null) == (onAction == null)) { "actionLabel and onAction must be passed together" }
    return if (label != null && onAction != null) label to onAction else null
}

@Composable
private fun StateLayout(modifier: Modifier, content: @Composable () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppTheme.spacing.xl),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) { content() }
}

@Composable
private fun StateText(title: String, message: String?) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
    ) {
        Text(
            text = title,
            style = AppTheme.typography.titleLarge,
            color = AppTheme.colors.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { heading() },
        )
        if (message != null) {
            Text(
                message,
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

// Long enough that most cached or local loads finish first, short enough that a slow load still
// shows feedback well within a second.
private const val DEFAULT_LOADING_DELAY_MILLIS = 300L
private val SpinnerSize = 40.dp
