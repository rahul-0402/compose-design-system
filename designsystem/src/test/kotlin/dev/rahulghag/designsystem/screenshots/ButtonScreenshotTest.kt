package dev.rahulghag.designsystem.screenshots

import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsButton
import org.junit.Test

class ButtonScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun variants() = snapshot("button_variants") {
        ButtonVariant.entries.forEach { DsButton(text = it.name, onClick = {}, variant = it) }
    }

    @Test
    fun states() = snapshot("button_states") {
        DsButton(text = "Disabled", onClick = {}, enabled = false)
        DsButton(text = "Disabled", onClick = {}, variant = ButtonVariant.Secondary, enabled = false)
        DsButton(text = "Saving", onClick = {}, loading = true)
        DsButton(text = "Deleting", onClick = {}, variant = ButtonVariant.Destructive, loading = true)
    }
}
