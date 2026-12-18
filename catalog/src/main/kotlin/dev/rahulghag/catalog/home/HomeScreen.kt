package dev.rahulghag.catalog.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.CatalogScreen
import dev.rahulghag.designsystem.theme.AppTheme

@Composable
internal fun HomeScreen(onOpen: (CatalogScreen) -> Unit, contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val sections = CatalogScreen.entries.groupBy { it.section }
    LazyColumn(modifier = modifier, contentPadding = contentPadding) {
        CatalogScreen.Section.entries.forEach { section ->
            item(key = section.name, contentType = "header") {
                SectionHeader(section.title)
            }
            val screens = sections[section].orEmpty()
            if (screens.isEmpty()) {
                item(key = "${section.name}-empty", contentType = "empty") {
                    Text(
                        text = "Nothing here yet.",
                        style = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = AppTheme.spacing.lg, vertical = AppTheme.spacing.sm),
                    )
                }
            }
            items(screens, key = { it.name }, contentType = { "entry" }) { screen ->
                EntryRow(screen.title, onClick = { onOpen(screen) })
                HorizontalDivider(color = AppTheme.colors.surfaceVariant)
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = AppTheme.typography.labelLarge,
        color = AppTheme.colors.primary,
        modifier = Modifier.padding(
            start = AppTheme.spacing.lg,
            end = AppTheme.spacing.lg,
            top = AppTheme.spacing.xl,
            bottom = AppTheme.spacing.sm,
        ),
    )
}

@Composable
private fun EntryRow(title: String, onClick: () -> Unit) {
    Text(
        text = title,
        style = AppTheme.typography.bodyLarge,
        color = AppTheme.colors.onBackground,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = AppTheme.spacing.lg, vertical = AppTheme.spacing.lg),
    )
}
