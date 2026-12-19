package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun ElevationScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val levels = AppTheme.elevation.levels
    TokenList(contentPadding, modifier) {
        itemsIndexed(levels, key = { index, _ -> index }) { index, level ->
            Column {
                TokenLabel("level$index", "${level.value}dp")
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(AppTheme.spacing.xxxl),
                    shape = AppTheme.shapes.medium,
                    color = AppTheme.colors.surface,
                    shadowElevation = level,
                ) {}
            }
        }
    }
}
