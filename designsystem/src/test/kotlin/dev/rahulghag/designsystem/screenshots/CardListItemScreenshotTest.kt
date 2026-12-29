package dev.rahulghag.designsystem.screenshots

import androidx.compose.material3.Text
import dev.rahulghag.designsystem.components.CardStyle
import dev.rahulghag.designsystem.components.DsAvatar
import dev.rahulghag.designsystem.components.DsBadge
import dev.rahulghag.designsystem.components.DsCard
import dev.rahulghag.designsystem.components.DsListItem
import dev.rahulghag.designsystem.theme.AppTheme
import org.junit.Test

class CardListItemScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun cards() = snapshot("card_styles") {
        CardStyle.entries.forEach { style ->
            DsCard(style = style) {
                Text(style.name, style = AppTheme.typography.titleMedium)
                Text("Card body text that wraps onto a second line at larger font sizes.")
            }
        }
        DsCard(onClick = {}) { Text("Clickable card") }
    }

    @Test
    fun listItems() = snapshot("list_items") {
        DsListItem(headline = "Headline only")
        DsListItem(headline = "With supporting text", supporting = "Second line of detail")
        DsListItem(
            headline = "Asha Rao",
            supporting = "Leading avatar, trailing badge",
            leading = { DsAvatar(name = "Asha Rao", contentDescription = null) },
            trailing = { DsBadge(count = 4) },
            onClick = {},
        )
    }
}
