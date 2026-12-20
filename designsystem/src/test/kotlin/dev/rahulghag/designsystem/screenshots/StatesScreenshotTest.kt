package dev.rahulghag.designsystem.screenshots

import dev.rahulghag.designsystem.components.DsEmptyState
import dev.rahulghag.designsystem.components.DsErrorState
import dev.rahulghag.designsystem.components.DsLoadingState
import org.junit.Test

class StatesScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun empty() = snapshot("state_empty") {
        DsEmptyState(
            title = "No messages",
            message = "New messages will show up here.",
            actionLabel = "Compose",
            onAction = {},
        )
    }

    @Test
    fun error() = snapshot("state_error") {
        DsErrorState(title = "Couldn't load messages", onRetry = {}, message = "Check your connection.")
    }

    @Test
    fun loading() = snapshot("state_loading") {
        DsLoadingState(message = "Loading messages", showAfterMillis = 0)
    }
}
