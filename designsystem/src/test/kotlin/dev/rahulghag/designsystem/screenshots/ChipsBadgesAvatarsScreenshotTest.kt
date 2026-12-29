package dev.rahulghag.designsystem.screenshots

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import dev.rahulghag.designsystem.components.AvatarSize
import dev.rahulghag.designsystem.components.DsAvatar
import dev.rahulghag.designsystem.components.DsBadge
import dev.rahulghag.designsystem.components.DsFilterChip
import dev.rahulghag.designsystem.components.DsInputChip
import dev.rahulghag.designsystem.theme.AppTheme
import org.junit.Test

class ChipsBadgesAvatarsScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun chips() = snapshot("chips") {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            DsFilterChip(label = "Selected", selected = true, onSelectedChange = {})
            DsFilterChip(label = "Unselected", selected = false, onSelectedChange = {})
        }
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            DsInputChip(label = "Kotlin", onRemove = {})
            DsInputChip(label = "Disabled", onRemove = {}, enabled = false)
        }
    }

    @Test
    fun badges() = snapshot("badges") {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg)) {
            DsBadge()
            DsBadge(count = 7)
            DsBadge(count = 42)
            DsBadge(count = 1_000)
        }
    }

    @Test
    fun avatars() = snapshot("avatars") {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.md)) {
            AvatarSize.entries.forEach { DsAvatar(name = "Rahul Ghag", size = it) }
            DsAvatar(name = "Asha Rao")
            DsAvatar(name = "Zed")
        }
    }
}
