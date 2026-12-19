package dev.rahulghag.catalog.foundations

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun ColorsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
    TokenList(contentPadding, modifier) {
        items(colors.roles(), key = { it.name }) { role -> RoleSwatch(role) }
    }
}

// Each swatch draws its on-colour on top of the role, the same pairing ColorContrastTest checks.
// A role without an on-colour (outline) is shown as a border on the surface, which is how it's used.
@Composable
private fun RoleSwatch(role: ColorRole) {
    val onColor = role.onColor
    val background = if (onColor != null) role.color else AppTheme.colors.surface
    val border = if (onColor != null) AppTheme.colors.outline else role.color
    val textColor = onColor ?: AppTheme.colors.onSurface
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(background, AppTheme.shapes.medium)
            .border(AppTheme.spacing.xxs, border, AppTheme.shapes.medium)
            .padding(AppTheme.spacing.lg),
    ) {
        Text(role.name, style = AppTheme.typography.titleMedium, color = textColor)
        Text(
            text = if (onColor != null) "${role.color.hex()} on ${onColor.hex()}" else role.color.hex(),
            style = AppTheme.typography.bodySmall,
            color = textColor,
        )
    }
}
