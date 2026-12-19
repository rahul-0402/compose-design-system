package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun TypographyScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val typography = AppTheme.typography
    TokenList(contentPadding, modifier) {
        items(typography.named(), key = { it.first }) { (name, style) ->
            Column {
                TokenLabel(name, "${style.fontSize.value.toInt()}/${style.lineHeight.value.toInt()}sp")
                Text("Pack my box with five dozen jugs", style = style, color = AppTheme.colors.onBackground)
            }
        }
    }
}
