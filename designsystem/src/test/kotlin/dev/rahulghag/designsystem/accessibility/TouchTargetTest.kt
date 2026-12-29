package dev.rahulghag.designsystem.accessibility

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsBackButton
import dev.rahulghag.designsystem.components.DsButton
import dev.rahulghag.designsystem.components.DsCard
import dev.rahulghag.designsystem.components.DsEmptyState
import dev.rahulghag.designsystem.components.DsErrorState
import dev.rahulghag.designsystem.components.DsFilterChip
import dev.rahulghag.designsystem.components.DsInputChip
import dev.rahulghag.designsystem.components.DsListItem
import dev.rahulghag.designsystem.components.DsNavigationBar
import dev.rahulghag.designsystem.components.DsNavigationBarItem
import dev.rahulghag.designsystem.components.DsSnackbarHost
import dev.rahulghag.designsystem.components.DsSnackbarHostState
import dev.rahulghag.designsystem.components.DsTextField
import dev.rahulghag.designsystem.components.SnackbarDuration
import dev.rahulghag.designsystem.screenshots.TestIcon
import dev.rahulghag.designsystem.theme.AppTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Every node a user can act on, in every component, must be at least 48dp in both directions and
 * have something for TalkBack to read. Checked on the merged tree, which is what accessibility
 * services see.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w360dp-h800dp-xhdpi")
class TouchTargetTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun buttons() = check {
        ButtonVariant.entries.forEach { DsButton(text = it.name, onClick = {}, variant = it) }
        DsButton(text = "Saving", onClick = {}, loading = true)
        DsButton(text = "Disabled", onClick = {}, enabled = false)
    }

    @Test
    fun chips() = check {
        DsFilterChip(label = "Unread", selected = true, onSelectedChange = {})
        DsFilterChip(label = "Starred", selected = false, onSelectedChange = {})
        DsInputChip(label = "Kotlin", onRemove = {})
    }

    @Test
    fun cardsAndListItems() = check {
        DsCard(onClick = {}) { Text("Weekly summary") }
        DsListItem(headline = "Inbox", supporting = "3 unread", onClick = {})
    }

    @Test
    fun textField() = check {
        DsTextField(state = rememberTextFieldState(), label = "Name", maxLength = 20)
    }

    @Test
    fun bars() = check {
        DsBackButton(onClick = {})
        val icon = rememberVectorPainter(TestIcon)
        DsNavigationBar {
            DsNavigationBarItem(selected = true, onClick = {}, icon = icon, label = "Home")
            DsNavigationBarItem(selected = false, onClick = {}, icon = icon, label = "Inbox")
        }
    }

    @Test
    fun snackbar() = check {
        val state = remember { DsSnackbarHostState() }
        LaunchedEffect(state) {
            state.show(
                "Message archived",
                actionLabel = "Undo",
                withDismissAction = true,
                duration = SnackbarDuration.Indefinite,
            )
        }
        DsSnackbarHost(state)
    }

    @Test
    fun states() = check {
        DsEmptyState(title = "No notes", actionLabel = "Create a note", onAction = {})
        DsErrorState(title = "Couldn't load", onRetry = {})
    }

    private fun check(content: @Composable ColumnScope.() -> Unit) {
        composeRule.setContent { AppTheme { Column(content = content) } }
        composeRule.waitForIdle()

        val nodes = composeRule
            .onAllNodes(hasClickAction() or isToggleable() or isSelectable())
            .fetchSemanticsNodes()
        assertTrue("no interactive nodes found", nodes.isNotEmpty())

        val density = Density(composeRule.density.density)
        val problems = nodes.flatMap { node -> problemsWith(node, density) }
        assertTrue(problems.joinToString(separator = "\n"), problems.isEmpty())
    }

    private fun problemsWith(node: SemanticsNode, density: Density): List<String> {
        val label = node.label()
        val name = label ?: "node ${node.id}"
        val bounds = node.touchBoundsInRoot
        val width = with(density) { bounds.width.toDp() }
        val height = with(density) { bounds.height.toDp() }
        return buildList {
            if (label.isNullOrBlank()) add("$name has no text or content description")
            if (width < MinTouchTarget || height < MinTouchTarget) add("$name touch target is $width x $height")
        }
    }

    private fun SemanticsNode.label(): String? {
        val parts = config.getOrNull(SemanticsProperties.ContentDescription).orEmpty() +
            config.getOrNull(SemanticsProperties.Text).orEmpty().map { it.text } +
            listOfNotNull(config.getOrNull(SemanticsProperties.EditableText)?.text)
        return parts.filter { it.isNotBlank() }.joinToString().ifEmpty { null }
    }

    private companion object {
        val MinTouchTarget = 48.dp
    }
}
