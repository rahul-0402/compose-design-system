package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun SpacingScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val spacing = AppTheme.spacing
    TokenList(contentPadding, modifier) {
        items(spacing.named(), key = { it.first }) { (name, size) ->
            Column {
                TokenLabel(name, "${size.value.toInt()}dp")
                SpacingBar(size)
            }
        }
    }
}

@Composable
private fun SpacingBar(size: Dp) {
    Box(
        Modifier
            .width(size)
            .height(AppTheme.spacing.lg)
            .background(AppTheme.colors.primary),
    )
}
