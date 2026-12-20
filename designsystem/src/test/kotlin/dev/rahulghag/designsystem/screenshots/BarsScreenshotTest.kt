package dev.rahulghag.designsystem.screenshots

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import dev.rahulghag.designsystem.components.DsBackButton
import dev.rahulghag.designsystem.components.DsBadge
import dev.rahulghag.designsystem.components.DsNavigationBar
import dev.rahulghag.designsystem.components.DsNavigationBarItem
import dev.rahulghag.designsystem.components.DsTopAppBar
import org.junit.Test

class BarsScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun topAppBar() = snapshot("top_app_bar") {
        DsTopAppBar(title = "Inbox", windowInsets = NoInsets)
        DsTopAppBar(
            title = "Message details with a long title",
            navigationIcon = { DsBackButton(onClick = {}) },
            actions = {
                IconButton(onClick = {}) { Icon(rememberVectorPainter(TestIcon), contentDescription = "Search") }
            },
            scrolled = true,
            windowInsets = NoInsets,
        )
    }

    @Test
    fun navigationBar() = snapshot("navigation_bar") {
        val icon = rememberVectorPainter(TestIcon)
        DsNavigationBar(windowInsets = NoInsets) {
            DsNavigationBarItem(selected = true, onClick = {}, icon = icon, label = "Home")
            DsNavigationBarItem(selected = false, onClick = {
            }, icon = icon, label = "Inbox", badge = { DsBadge(count = 3) })
            DsNavigationBarItem(selected = false, onClick = {}, icon = icon, label = "Profile", badge = { DsBadge() })
        }
    }

    private companion object {
        val NoInsets = WindowInsets(0)
    }
}
