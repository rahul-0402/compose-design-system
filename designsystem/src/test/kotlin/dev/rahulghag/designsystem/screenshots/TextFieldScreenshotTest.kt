package dev.rahulghag.designsystem.screenshots

import androidx.compose.foundation.text.input.rememberTextFieldState
import dev.rahulghag.designsystem.components.DsTextField
import org.junit.Test

class TextFieldScreenshotTest(variant: ScreenshotVariant) : ScreenshotTest(variant) {
    @Test
    fun states() = snapshot("textfield_states") {
        DsTextField(state = rememberTextFieldState(), label = "Email", helperText = "We never share it")
        DsTextField(state = rememberTextFieldState("rahul@"), label = "Email", errorText = "Enter a full address")
        DsTextField(state = rememberTextFieldState("Bengaluru"), label = "City", maxLength = 20)
        DsTextField(state = rememberTextFieldState("Read only"), label = "Disabled", enabled = false)
    }
}
