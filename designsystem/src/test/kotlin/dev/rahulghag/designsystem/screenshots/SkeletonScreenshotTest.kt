package dev.rahulghag.designsystem.screenshots

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Modifier
import dev.rahulghag.designsystem.components.DsSkeleton
import dev.rahulghag.designsystem.components.DsSkeletonGroup
import dev.rahulghag.designsystem.components.DsSkeletonText
import dev.rahulghag.designsystem.theme.AppTheme
import org.junit.Test

class SkeletonScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    // The pulse is an infinite animation; the test clock captures it at its first frame every run.
    @Test
    fun listItemPlaceholder() = snapshot("skeleton") {
        DsSkeletonGroup {
            Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.md)) {
                DsSkeleton(Modifier.size(AppTheme.spacing.xxxl), shape = CircleShape)
                DsSkeletonText(lines = 3)
            }
        }
    }
}
