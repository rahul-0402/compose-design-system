package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.designsystem.components.DsCard
import dev.rahulghag.designsystem.components.DsEmptyState
import dev.rahulghag.designsystem.components.DsErrorState
import dev.rahulghag.designsystem.components.DsFilterChip
import dev.rahulghag.designsystem.components.DsListItem
import dev.rahulghag.designsystem.components.DsLoadingState
import dev.rahulghag.designsystem.theme.AppTheme

private enum class DemoState { Loading, Empty, Error, Content }

@Composable
internal fun StatesScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    var state by rememberSaveable { mutableStateOf(DemoState.Loading) }
    Column(
        modifier = modifier
            .padding(contentPadding)
            .padding(AppTheme.spacing.lg),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        TokenLabel("Screen state", "switch to see each one in the same area")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            DemoState.entries.forEach { option ->
                DsFilterChip(label = option.name, selected = state == option, onSelectedChange = { state = option })
            }
        }
        DsCard(
            Modifier
                .fillMaxWidth()
                .height(DemoAreaHeight),
        ) {
            when (state) {
                DemoState.Loading -> DsLoadingState(message = "Loading orders")

                DemoState.Empty -> DsEmptyState(
                    title = "No orders yet",
                    message = "Orders you place show up here.",
                    actionLabel = "Browse products",
                    onAction = { state = DemoState.Content },
                )

                DemoState.Error -> DsErrorState(
                    title = "Couldn't load orders",
                    message = "Check your connection and try again.",
                    onRetry = { state = DemoState.Loading },
                )

                DemoState.Content -> Column {
                    DsListItem(headline = "Order #4821", supporting = "Delivered")
                    DsListItem(headline = "Order #4790", supporting = "On the way")
                }
            }
        }
    }
}

private val DemoAreaHeight = 320.dp
