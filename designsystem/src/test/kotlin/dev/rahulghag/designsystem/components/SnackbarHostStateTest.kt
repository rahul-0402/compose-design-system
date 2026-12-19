package dev.rahulghag.designsystem.components

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

@OptIn(ExperimentalCoroutinesApi::class)
class SnackbarHostStateTest {

    private val state = DsSnackbarHostState()

    @Test
    fun `show suspends until the snackbar is resolved and reports how`() = runTest {
        val result = async { state.show("Message archived", actionLabel = "Undo") }
        runCurrent()

        assertEquals("Message archived", state.current?.message)
        assertTrue(result.isActive)

        state.current!!.performAction()

        assertEquals(SnackbarResult.ActionPerformed, result.await())
        assertNull(state.current)
    }

    @Test
    fun `snackbars are shown one at a time in request order`() = runTest {
        val first = async { state.show("First") }
        val second = async { state.show("Second") }
        runCurrent()

        assertEquals("First", state.current?.message)

        state.current!!.dismiss()
        runCurrent()

        assertEquals(SnackbarResult.Dismissed, first.await())
        assertEquals("Second", state.current?.message)

        state.current!!.dismiss()
        assertEquals(SnackbarResult.Dismissed, second.await())
    }

    @Test
    fun `cancelling the caller removes a showing snackbar and the next one appears`() = runTest {
        val showing = backgroundScope.launch { state.show("Uploading") }
        backgroundScope.launch { state.show("Next") }
        runCurrent()

        showing.cancel()
        runCurrent()

        assertEquals("Next", state.current?.message)
    }

    @Test
    fun `cancelling a queued caller means its snackbar never shows`() = runTest {
        backgroundScope.launch { state.show("First") }
        val queued = backgroundScope.launch { state.show("Stale") }
        backgroundScope.launch { state.show("Third") }
        runCurrent()

        queued.cancel()
        state.current!!.dismiss()
        runCurrent()

        assertEquals("Third", state.current?.message)
    }

    @Test
    fun `the first resolution wins`() = runTest {
        val result = async { state.show("Saved", actionLabel = "View") }
        runCurrent()
        val data = state.current!!

        data.dismiss()
        data.performAction()

        assertEquals(SnackbarResult.Dismissed, result.await())
    }

    @Test
    fun `an action gives the user longer by default`() = runTest {
        assertEquals(SnackbarDuration.Short, showAndCapture { state.show("Saved") }.duration)
        assertEquals(SnackbarDuration.Long, showAndCapture { state.show("Deleted", actionLabel = "Undo") }.duration)
    }

    @Test
    fun `an indefinite snackbar gets a dismiss button unless told otherwise`() = runTest {
        val data = showAndCapture { state.show("Offline", duration = SnackbarDuration.Indefinite) }

        assertTrue(data.withDismissAction)
    }

    @Test
    fun `an indefinite snackbar with no way to close it is rejected`() = runTest {
        assertThrows<IllegalArgumentException> {
            state.show("Stuck", duration = SnackbarDuration.Indefinite, withDismissAction = false)
        }
        assertNull(state.current)
    }

    @Test
    fun `timeouts grow with duration and indefinite has none`() {
        assertTrue(SnackbarDuration.Short.timeoutMillis()!! < SnackbarDuration.Long.timeoutMillis()!!)
        assertNull(SnackbarDuration.Indefinite.timeoutMillis())
    }

    private fun TestScope.showAndCapture(show: suspend () -> SnackbarResult): DsSnackbarData {
        val job = async { show() }
        runCurrent()
        val data = state.current!!
        data.dismiss()
        runCurrent()
        assertTrue(job.isCompleted)
        return data
    }
}
