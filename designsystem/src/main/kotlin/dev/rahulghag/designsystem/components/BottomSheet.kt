package dev.rahulghag.designsystem.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A sheet that slides up over the screen for a short task or a set of choices, built on Material's
 * `ModalBottomSheet`.
 *
 * Driven by [visible] rather than by composing it conditionally: when [visible] turns false the
 * sheet animates out before it leaves composition, so callers never handle Material's sheet state.
 * Swiping down, tapping the scrim and pressing back call [onDismissRequest]; set [visible] to
 * false there.
 *
 * With [skipPartiallyExpanded] (the default) the sheet opens fully. Turn it off for long content
 * that should open half-way and expand on drag.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DsModalBottomSheet(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    skipPartiallyExpanded: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    val stops = if (skipPartiallyExpanded) {
        setOf(SheetValue.Hidden, SheetValue.Expanded)
    } else {
        setOf(SheetValue.Hidden, SheetValue.PartiallyExpanded, SheetValue.Expanded)
    }
    val sheetState = rememberBottomSheetState(SheetValue.Hidden, stops)
    var inComposition by remember { mutableStateOf(visible) }
    LaunchedEffect(visible) {
        if (visible) {
            inComposition = true
        } else if (inComposition) {
            sheetState.hide()
            inComposition = false
        }
    }
    if (!inComposition) return

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = AppTheme.shapes.extraLarge.copy(bottomStart = ZeroCorner, bottomEnd = ZeroCorner),
        containerColor = AppTheme.colors.surface,
        contentColor = AppTheme.colors.onSurface,
        tonalElevation = AppTheme.elevation.level0,
        dragHandle = { BottomSheetDefaults.DragHandle(color = AppTheme.colors.outline) },
    ) {
        Column(Modifier.padding(start = AppTheme.spacing.lg, end = AppTheme.spacing.lg, bottom = AppTheme.spacing.xl)) {
            if (title != null) {
                Text(
                    text = title,
                    style = AppTheme.typography.titleLarge,
                    modifier = Modifier
                        .padding(bottom = AppTheme.spacing.md)
                        .semantics { heading() },
                )
            }
            content()
        }
    }
}

private val ZeroCorner = CornerSize(0)
