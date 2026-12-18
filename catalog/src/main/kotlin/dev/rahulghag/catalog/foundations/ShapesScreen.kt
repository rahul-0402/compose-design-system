package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun ShapesScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val shapes = AppTheme.shapes
    TokenList(contentPadding, modifier) {
        items(shapes.named(), key = { it.first }) { (name, shape) ->
            Column {
                TokenLabel(name, "corner radius")
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(AppTheme.spacing.xxxl)
                        .background(AppTheme.colors.primaryContainer, shape),
                )
            }
        }
    }
}
