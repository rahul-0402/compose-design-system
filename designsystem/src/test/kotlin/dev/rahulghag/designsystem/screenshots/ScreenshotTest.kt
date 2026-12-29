package dev.rahulghag.designsystem.screenshots

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Density
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureRoboImage
import com.github.takahirom.roborazzi.captureScreenRoboImage
import dev.rahulghag.designsystem.theme.AppTheme
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.ParameterizedRobolectricTestRunner
import org.robolectric.annotation.Config

/** Every screenshot is taken in each of these: light and dark, default and the largest common font scale. */
enum class ScreenshotVariant(val darkTheme: Boolean, val fontScale: Float) {
    Light(darkTheme = false, fontScale = 1f),
    Dark(darkTheme = true, fontScale = 1f),
    LightLargeFont(darkTheme = false, fontScale = 1.5f),
    DarkLargeFont(darkTheme = true, fontScale = 1.5f),
    ;

    val fileSuffix: String
        get() = (if (darkTheme) "dark" else "light") + if (fontScale == 1f) "" else "_font150"
}

/**
 * Base for the component screenshot tests. Each subclass runs once per [ScreenshotVariant] and writes
 * `<name>_<variant>.png` into `src/test/screenshots`.
 */
@RunWith(ParameterizedRobolectricTestRunner::class)
@Config(qualifiers = "w360dp-h800dp-xhdpi")
abstract class ScreenshotTest(private val variant: ScreenshotVariant) {
    @get:Rule
    val composeRule = createComposeRule()

    /** Captures [content] laid out in a padded column, cropped to its own bounds. */
    protected fun snapshot(name: String, content: @Composable ColumnScope.() -> Unit) {
        composeRule.setContent {
            Themed {
                Column(
                    modifier = Modifier
                        .testTag(SNAPSHOT_TAG)
                        .fillMaxWidth()
                        .background(AppTheme.colors.background)
                        .padding(AppTheme.spacing.md),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
                    content = content,
                )
            }
        }
        composeRule.onNodeWithTag(SNAPSHOT_TAG).captureRoboImage("${name}_${variant.fileSuffix}.png")
    }

    /** Captures the whole screen, including dialog and sheet windows that a node capture can't see. */
    @OptIn(ExperimentalRoborazziApi::class)
    protected fun screenSnapshot(name: String, content: @Composable () -> Unit) {
        composeRule.setContent {
            Themed {
                Box(Modifier.fillMaxSize().background(AppTheme.colors.background)) { content() }
            }
        }
        composeRule.waitForIdle()
        captureScreenRoboImage("${name}_${variant.fileSuffix}.png")
    }

    // Font scale goes through LocalDensity rather than the device configuration, so it reaches dialog
    // windows too (they inherit composition locals) and doesn't depend on the activity being recreated.
    @Composable
    private fun Themed(content: @Composable () -> Unit) {
        val density = LocalDensity.current
        CompositionLocalProvider(LocalDensity provides Density(density.density, variant.fontScale)) {
            AppTheme(darkTheme = variant.darkTheme, content = content)
        }
    }

    companion object {
        private const val SNAPSHOT_TAG = "snapshot"

        @JvmStatic
        @ParameterizedRobolectricTestRunner.Parameters(name = "{0}")
        fun variants(): List<Array<Any>> = ScreenshotVariant.entries.map { arrayOf(it) }
    }
}
