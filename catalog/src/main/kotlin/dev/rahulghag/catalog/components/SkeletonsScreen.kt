package dev.rahulghag.catalog.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.rahulghag.catalog.foundations.TokenLabel
import dev.rahulghag.catalog.foundations.TokenList
import dev.rahulghag.designsystem.components.ButtonVariant
import dev.rahulghag.designsystem.components.DsAvatar
import dev.rahulghag.designsystem.components.DsButton
import dev.rahulghag.designsystem.components.DsCard
import dev.rahulghag.designsystem.components.DsListItem
import dev.rahulghag.designsystem.components.DsSkeleton
import dev.rahulghag.designsystem.components.DsSkeletonGroup
import dev.rahulghag.designsystem.components.DsSkeletonText
import dev.rahulghag.designsystem.theme.AppTheme

private val people = listOf(
    "Asha Rao" to "Product designer",
    "Vikram Singh" to "Android engineer",
    "Meera Iyer" to "Engineering manager",
)

@Composable
internal fun SkeletonsScreen(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    var loading by rememberSaveable { mutableStateOf(true) }
    TokenList(contentPadding, modifier) {
        item(key = "toggle") {
            DsButton(
                text = if (loading) "Show content" else "Show skeleton",
                onClick = { loading = !loading },
                variant = ButtonVariant.Secondary,
            )
        }
        item(key = "list") {
            Column {
                TokenLabel("List", "skeleton matches the real row layout")
                DsCard {
                    if (loading) {
                        DsSkeletonGroup(description = "Loading people") {
                            Column { people.forEach { _ -> ListItemSkeleton() } }
                        }
                    } else {
                        people.forEach { (name, role) ->
                            DsListItem(headline = name, supporting = role, leading = {
                                DsAvatar(name = name, contentDescription = null)
                            })
                        }
                    }
                }
            }
        }
        item(key = "paragraph") {
            Column {
                TokenLabel("Text", "shorter last line")
                DsCard { DsSkeletonText(lines = 3) }
            }
        }
    }
}

@Composable
private fun ListItemSkeleton() {
    Row(
        modifier = Modifier.padding(vertical = AppTheme.spacing.md),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        DsSkeleton(Modifier.size(AppTheme.spacing.xxxl - AppTheme.spacing.sm), shape = AppTheme.shapes.full)
        DsSkeletonText(lines = 2)
    }
}
