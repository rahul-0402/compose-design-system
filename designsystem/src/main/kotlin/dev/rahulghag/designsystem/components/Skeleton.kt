package dev.rahulghag.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A pulsing placeholder block. Hidden from accessibility services: wrap a group of skeletons in
 * [DsSkeletonGroup] so screen readers hear "Loading" once instead of nothing.
 */
@Composable
fun DsSkeleton(modifier: Modifier = Modifier, shape: Shape = AppTheme.shapes.small) {
    // Animating alpha inside graphicsLayer only redraws; the skeleton isn't recomposed or laid out
    // again on each frame. With animations off in system settings the block stays solid.
    val alpha = rememberInfiniteTransition(label = "skeleton").animateFloat(
        initialValue = MIN_ALPHA,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(PULSE_MILLIS, easing = LinearEasing), RepeatMode.Reverse),
        label = "skeletonAlpha",
    )
    Box(
        modifier
            .clearAndSetSemantics {}
            .graphicsLayer { this.alpha = alpha.value }
            .background(AppTheme.colors.surfaceVariant, shape),
    )
}

/** Placeholder for a paragraph: full-width lines with a shorter last line, like real text. */
@Composable
fun DsSkeletonText(lines: Int, modifier: Modifier = Modifier, lineHeight: Dp = AppTheme.spacing.md) {
    val widths = skeletonLineWidths(lines)
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
        widths.forEach { fraction ->
            DsSkeleton(
                Modifier
                    .fillMaxWidth(fraction)
                    .height(lineHeight),
                shape = AppTheme.shapes.extraSmall,
            )
        }
    }
}

/** Groups skeletons into one accessibility node that reads [description]. */
@Composable
fun DsSkeletonGroup(
    modifier: Modifier = Modifier,
    description: String = stringResource(R.string.designsystem_loading),
    content: @Composable () -> Unit,
) {
    Box(modifier.semantics(mergeDescendants = true) { contentDescription = description }) { content() }
}

internal fun skeletonLineWidths(lines: Int): List<Float> {
    require(lines > 0) { "lines must be positive, was $lines" }
    return List(lines) { index -> if (index == lines - 1 && lines > 1) LAST_LINE_FRACTION else 1f }
}

private const val LAST_LINE_FRACTION = 0.6f
private const val MIN_ALPHA = 0.4f
private const val PULSE_MILLIS = 900
