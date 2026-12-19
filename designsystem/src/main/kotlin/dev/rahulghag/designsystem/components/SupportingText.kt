package dev.rahulghag.designsystem.components

import androidx.compose.runtime.Immutable

/** What a text field shows under the input, worked out from its inputs in one place. */
@Immutable
internal data class SupportingText(val message: String?, val counter: String?, val isError: Boolean)

/**
 * An [error] replaces the [helper] text. Going over [maxLength] is an error too, even without a
 * message: the counter turns red and the field is marked invalid for accessibility services.
 */
internal fun supportingText(helper: String?, error: String?, length: Int, maxLength: Int?): SupportingText {
    require(maxLength == null || maxLength > 0) { "maxLength must be positive, was $maxLength" }
    val overLimit = maxLength != null && length > maxLength
    return SupportingText(
        message = error ?: helper,
        counter = maxLength?.let { "$length/$it" },
        isError = error != null || overLimit,
    )
}
