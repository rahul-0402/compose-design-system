package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsButton
import dev.rahulghag.designsystem.theme.AppTheme
import kotlinx.coroutines.delay

@Composable
internal fun ButtonsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    TokenList(contentPadding, modifier) {
        item(key = "demo") { LoadingDemo() }
        items(ButtonVariant.entries, key = { it.name }) { variant -> VariantRow(variant) }
    }
}

@Composable
private fun VariantRow(variant: ButtonVariant) {
    Column {
        TokenLabel(variant.name, "enabled, disabled, loading")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            DsButton(text = "Save", onClick = {}, variant = variant)
            DsButton(text = "Save", onClick = {}, variant = variant, enabled = false)
            DsButton(text = "Save", onClick = {}, variant = variant, loading = true)
        }
    }
}

// Tap to see the loading state replace the label without changing the button's size.
@Composable
private fun LoadingDemo() {
    var loading by remember { mutableStateOf(false) }
    LaunchedEffect(loading) {
        if (loading) {
            delay(DEMO_LOADING_MILLIS)
            loading = false
        }
    }
    Column {
        TokenLabel("Try it", "tap to load for ${DEMO_LOADING_MILLIS / 1000}s")
        DsButton(text = "Place order", onClick = { loading = true }, loading = loading)
    }
}

private const val DEMO_LOADING_MILLIS = 2_000L
