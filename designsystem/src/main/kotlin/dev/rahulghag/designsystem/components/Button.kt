package dev.rahulghag.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button as MaterialButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.R
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * A button in one of the four [ButtonVariant]s.
 *
 * While [loading] the label is replaced by a spinner, clicks are ignored and the button keeps its
 * size and colours, so the layout doesn't jump and it doesn't flash a disabled state mid-request.
 */
@Composable
fun DsButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Primary,
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    val tokens = AppTheme.colors
    val colors = remember(tokens, variant) { tokens.buttonColors(variant) }
    val horizontalPadding = if (variant == ButtonVariant.Tertiary) AppTheme.spacing.md else AppTheme.spacing.xl

    val loadingDescription = stringResource(R.string.designsystem_loading)

    MaterialButton(
        onClick = { if (!loading) onClick() },
        modifier = modifier.semantics { if (loading) stateDescription = loadingDescription },
        enabled = enabled,
        shape = AppTheme.shapes.full,
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.container,
            contentColor = colors.content,
            disabledContainerColor = colors.disabledContainer,
            disabledContentColor = colors.disabledContent,
        ),
        contentPadding = PaddingValues(horizontal = horizontalPadding, vertical = AppTheme.spacing.md),
    ) {
        Box(contentAlignment = Alignment.Center) {
            // The label stays in the layout while loading so the button keeps its width.
            Text(
                text = text,
                style = AppTheme.typography.labelLarge,
                modifier = Modifier.alpha(if (loading) 0f else 1f),
            )
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(SpinnerSize),
                    color = if (enabled) colors.content else colors.disabledContent,
                    strokeWidth = 2.dp,
                )
            }
        }
    }
}

private val SpinnerSize = 18.dp
