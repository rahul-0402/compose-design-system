package dev.rahulghag.designsystem.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A single-line or multi-line text field with a label, optional helper text, error message and
 * character counter.
 *
 * [maxLength] is a soft limit: input past it is kept and the field shows an error, rather than
 * silently cutting off a pasted value the user can't see the end of.
 */
@Composable
fun DsTextField(
    state: TextFieldState,
    label: String,
    modifier: Modifier = Modifier,
    helperText: String? = null,
    errorText: String? = null,
    maxLength: Int? = null,
    enabled: Boolean = true,
    singleLine: Boolean = true,
) {
    val supporting = supportingText(helperText, errorText, state.text.length, maxLength)
    val colors = AppTheme.colors
    val overLimit = if (supporting.isError && maxLength != null) {
        pluralStringResource(R.plurals.designsystem_over_character_limit, maxLength, maxLength)
    } else {
        null
    }
    val errorDescription = errorText ?: overLimit

    OutlinedTextField(
        state = state,
        modifier = modifier
            .fillMaxWidth()
            .semantics { if (errorDescription != null) error(errorDescription) },
        enabled = enabled,
        textStyle = AppTheme.typography.bodyLarge,
        label = { Text(label) },
        supportingText = if (supporting.message != null || supporting.counter != null) {
            { SupportingRow(supporting) }
        } else {
            null
        },
        isError = supporting.isError,
        lineLimits = if (singleLine) TextFieldLineLimits.SingleLine else TextFieldLineLimits.Default,
        shape = AppTheme.shapes.small,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.primary,
            unfocusedBorderColor = colors.outline,
            focusedLabelColor = colors.primary,
            unfocusedLabelColor = colors.onSurfaceVariant,
            cursorColor = colors.primary,
            errorBorderColor = colors.error,
            errorLabelColor = colors.error,
            errorCursorColor = colors.error,
            errorSupportingTextColor = colors.error,
            focusedSupportingTextColor = colors.onSurfaceVariant,
            unfocusedSupportingTextColor = colors.onSurfaceVariant,
        ),
    )
}

@Composable
private fun SupportingRow(supporting: SupportingText) {
    Row {
        Text(
            text = supporting.message.orEmpty(),
            style = AppTheme.typography.bodySmall,
            modifier = Modifier.weight(1f),
        )
        if (supporting.counter != null) {
            Spacer(Modifier.width(AppTheme.spacing.lg))
            Text(text = supporting.counter, style = AppTheme.typography.bodySmall)
        }
    }
}
