package dev.rahulghag.designsystem.screenshots

import androidx.compose.material3.Text
import dev.rahulghag.designsystem.components.DsDialog
import dev.rahulghag.designsystem.components.DsModalBottomSheet
import org.junit.Test

class DialogSheetScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun dialog() = screenSnapshot("dialog") {
        DsDialog(
            title = "Discard draft?",
            text = "Your changes to this message will be lost.",
            confirmLabel = "Discard",
            onConfirm = {},
            onDismissRequest = {},
            destructive = true,
        )
    }

    @Test
    fun bottomSheet() = screenSnapshot("bottom_sheet") {
        DsModalBottomSheet(visible = true, onDismissRequest = {}, title = "Share") {
            Text("Copy link")
            Text("Send to a contact")
        }
    }
}
