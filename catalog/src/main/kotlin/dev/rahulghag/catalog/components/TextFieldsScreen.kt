package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.DsTextField

@Composable
internal fun TextFieldsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    TokenList(contentPadding, modifier) {
        item(key = "plain") {
            DsTextField(state = rememberTextFieldState(), label = "Name")
        }
        item(key = "helper") {
            DsTextField(
                state = rememberTextFieldState(),
                label = "Phone",
                helperText = "Used for delivery updates only",
            )
        }
        item(key = "validated") { EmailField() }
        item(key = "counter") {
            DsTextField(
                state = rememberTextFieldState("Android engineer in Bengaluru"),
                label = "Bio",
                helperText = "Shown on your profile",
                maxLength = 40,
                singleLine = false,
            )
        }
        item(key = "disabled") {
            DsTextField(state = rememberTextFieldState("rahul"), label = "Username", enabled = false)
        }
    }
}

// Validates as you type once there's input, so the error state can be tried out.
@Composable
private fun EmailField() {
    val state = rememberTextFieldState("rahul@")
    val error by remember {
        derivedStateOf {
            val text = state.text
            if (text.isNotEmpty() && !EMAIL.matches(text)) "Enter a valid email" else null
        }
    }
    DsTextField(state = state, label = "Email", errorText = error, helperText = "We'll send the receipt here")
}

private val EMAIL = Regex("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")
