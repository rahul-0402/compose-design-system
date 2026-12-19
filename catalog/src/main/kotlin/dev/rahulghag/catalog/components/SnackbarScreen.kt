package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsButton
import dev.rahulghag.designsystem.components.DsSnackbarHost
import dev.rahulghag.designsystem.components.DsSnackbarHostState
import dev.rahulghag.designsystem.components.SnackbarDuration
import dev.rahulghag.designsystem.components.SnackbarResult
import dev.rahulghag.designsystem.theme.AppTheme
import kotlinx.coroutines.launch

@Composable
internal fun SnackbarScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val snackbars = remember { DsSnackbarHostState() }
    val scope = rememberCoroutineScope()
    var lastResult by remember { mutableStateOf("Nothing yet") }

    Box(modifier.fillMaxSize()) {
        TokenList(contentPadding) {
            item(key = "label") { TokenLabel("Snackbar", "one at a time, in order") }
            item(key = "plain") {
                DsButton(text = "Show a message", onClick = { scope.launch { snackbars.show("Draft saved") } })
            }
            item(key = "action") {
                DsButton(
                    text = "Show with Undo",
                    variant = ButtonVariant.Secondary,
                    onClick = {
                        scope.launch {
                            val result = snackbars.show("Conversation archived", actionLabel = "Undo")
                            lastResult = if (result == SnackbarResult.ActionPerformed) "Undone" else "Kept archived"
                        }
                    },
                )
            }
            item(key = "indefinite") {
                DsButton(
                    text = "Show until dismissed",
                    variant = ButtonVariant.Secondary,
                    onClick = {
                        scope.launch {
                            snackbars.show(
                                "You're offline. Changes will sync later.",
                                duration = SnackbarDuration.Indefinite,
                            )
                        }
                    },
                )
            }
            item(key = "queue") {
                DsButton(
                    text = "Queue three",
                    variant = ButtonVariant.Tertiary,
                    onClick = { (1..3).forEach { n -> scope.launch { snackbars.show("Message $n of 3") } } },
                )
            }
            item(key = "result") {
                Text(
                    text = "Last Undo result: $lastResult",
                    style = AppTheme.typography.bodyMedium,
                    color = AppTheme.colors.onSurfaceVariant,
                )
            }
        }
        DsSnackbarHost(
            state = snackbars,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = contentPadding.calculateBottomPadding()),
        )
    }
}
