package dev.rahulghag.designsystem.components

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlin.coroutines.resume
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

enum class SnackbarDuration {
    /** About 4 seconds. The default for a plain message. */
    Short,

    /** About 10 seconds. The default when there's an action, so there's time to reach it. */
    Long,

    /** Stays until the user acts on it or dismisses it, or the caller is cancelled. */
    Indefinite,
}

enum class SnackbarResult { Dismissed, ActionPerformed }

/** One snackbar on screen. [DsSnackbarHost] renders it and resolves it. */
@Stable
class DsSnackbarData internal constructor(
    val message: String,
    val actionLabel: String?,
    val duration: SnackbarDuration,
    val withDismissAction: Boolean,
    private val continuation: CancellableContinuation<SnackbarResult>,
) {
    fun performAction() = resolve(SnackbarResult.ActionPerformed)

    fun dismiss() = resolve(SnackbarResult.Dismissed)

    // The timeout, the action and the dismiss button can race; the first one wins and the rest are no-ops.
    private fun resolve(result: SnackbarResult) {
        if (continuation.isActive) continuation.resume(result)
    }
}

/**
 * Queue of snackbars for one [DsSnackbarHost]. Hoist it to the screen and call [show] from a
 * coroutine.
 *
 * Messages are shown one at a time in the order they were requested. [show] suspends until its
 * snackbar is gone and returns how it went, so "Undo" handling reads top to bottom:
 *
 * ```
 * if (snackbars.show("Message archived", actionLabel = "Undo") == SnackbarResult.ActionPerformed) {
 *     viewModel.unarchive(id)
 * }
 * ```
 *
 * Cancelling the coroutine that called [show] removes its snackbar, whether it's showing or still
 * queued. Launch it in a scope that matches how long the message is relevant.
 */
@Stable
class DsSnackbarHostState {
    private val mutex = Mutex()

    var current: DsSnackbarData? by mutableStateOf(null)
        private set

    suspend fun show(
        message: String,
        actionLabel: String? = null,
        duration: SnackbarDuration = if (actionLabel == null) SnackbarDuration.Short else SnackbarDuration.Long,
        withDismissAction: Boolean = duration == SnackbarDuration.Indefinite,
    ): SnackbarResult {
        require(duration != SnackbarDuration.Indefinite || actionLabel != null || withDismissAction) {
            "An indefinite snackbar needs an action or a dismiss button, or nothing can close it"
        }
        return mutex.withLock { awaitResult(message, actionLabel, duration, withDismissAction) }
    }

    private suspend fun awaitResult(
        message: String,
        actionLabel: String?,
        duration: SnackbarDuration,
        withDismissAction: Boolean,
    ): SnackbarResult {
        try {
            return suspendCancellableCoroutine { continuation ->
                current = DsSnackbarData(message, actionLabel, duration, withDismissAction, continuation)
            }
        } finally {
            current = null
        }
    }
}

/**
 * How long a snackbar stays up, before accessibility adjustments. `null` means it stays until
 * resolved.
 */
internal fun SnackbarDuration.timeoutMillis(): Long? = when (this) {
    SnackbarDuration.Short -> 4_000L
    SnackbarDuration.Long -> 10_000L
    SnackbarDuration.Indefinite -> null
}
