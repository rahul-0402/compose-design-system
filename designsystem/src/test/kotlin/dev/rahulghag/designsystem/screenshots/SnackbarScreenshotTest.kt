package dev.rahulghag.designsystem.screenshots

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import dev.rahulghag.designsystem.components.DsSnackbarHost
import dev.rahulghag.designsystem.components.DsSnackbarHostState
import dev.rahulghag.designsystem.components.SnackbarDuration
import org.junit.Test

class SnackbarScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun dismiss() = snapshotWith("snackbar_dismiss", message = "Message archived", withDismissAction = true)

    @Test
    fun action() = snapshotWith("snackbar_action", message = "Message archived", actionLabel = "Undo")

    @Test
    fun dismissAndLongText() = snapshotWith(
        "snackbar_dismiss_long",
        message = "Couldn't send the message. Check your connection and try again.",
        actionLabel = "Retry",
        withDismissAction = true,
    )

    // Indefinite, so the host's timeout can't hide it while the test clock advances. That's also why every
    // case has an action or a dismiss button: an indefinite snackbar requires one.
    private fun snapshotWith(
        name: String,
        message: String,
        actionLabel: String? = null,
        withDismissAction: Boolean = false,
    ) = snapshot(name) {
        val state = remember { DsSnackbarHostState() }
        LaunchedEffect(state) {
            state.show(
                message,
                actionLabel = actionLabel,
                withDismissAction = withDismissAction,
                duration = SnackbarDuration.Indefinite,
            )
        }
        DsSnackbarHost(state)
    }
}
