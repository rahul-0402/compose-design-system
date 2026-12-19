package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import dev.rahulghag.designsystem.theme.AppTheme

/** Shared list layout for the token pages: scaffold padding plus the standard page gutter. */
@Composable
internal fun TokenList(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    content: LazyListScope.() -> Unit,
) {
    val gutter = AppTheme.spacing.lg
    val direction = LocalLayoutDirection.current
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = contentPadding.calculateStartPadding(direction) + gutter,
            end = contentPadding.calculateEndPadding(direction) + gutter,
            top = contentPadding.calculateTopPadding() + gutter,
            bottom = contentPadding.calculateBottomPadding() + gutter,
        ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        content = content,
    )
}

@Composable
internal fun TokenLabel(name: String, detail: String, modifier: Modifier = Modifier) {
    Text(
        text = "$name · $detail",
        style = AppTheme.typography.labelSmall,
        color = AppTheme.colors.onSurfaceVariant,
        modifier = modifier,
    )
}
