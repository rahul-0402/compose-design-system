package dev.rahulghag.designsystem.components

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import dev.rahulghag.designsystem.tokens.DsColors

enum class ButtonVariant {
    /** The one main action on a screen. */
    Primary,

    /** Supporting actions next to a primary one. */
    Secondary,

    /** Low-emphasis actions: "Cancel", "Learn more". No container. */
    Tertiary,

    /** Actions that delete or can't be undone. */
    Destructive,
}

@Immutable
internal data class ButtonColors(
    val container: Color,
    val content: Color,
    val disabledContainer: Color,
    val disabledContent: Color,
)

// Disabled alphas follow Material 3 so disabled buttons look the same next to Material components.
private const val DISABLED_CONTAINER_ALPHA = 0.12f
private const val DISABLED_CONTENT_ALPHA = 0.38f

internal fun DsColors.buttonColors(variant: ButtonVariant): ButtonColors {
    val (container, content) = when (variant) {
        ButtonVariant.Primary -> primary to onPrimary
        ButtonVariant.Secondary -> secondaryContainer to onSecondaryContainer
        ButtonVariant.Tertiary -> Color.Transparent to primary
        ButtonVariant.Destructive -> error to onError
    }
    return ButtonColors(
        container = container,
        content = content,
        disabledContainer = if (variant ==
            ButtonVariant.Tertiary
        ) {
            Color.Transparent
        } else {
            onSurface.copy(alpha = DISABLED_CONTAINER_ALPHA)
        },
        disabledContent = onSurface.copy(alpha = DISABLED_CONTENT_ALPHA),
    )
}
