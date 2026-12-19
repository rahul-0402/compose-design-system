package dev.rahulghag.designsystem.components

import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import dev.rahulghag.designsystem.theme.AppTheme

/**
 * Bottom navigation between 3-5 top-level destinations. The bar only reports taps through
 * [onSelect]; the caller owns which destination is selected, so it can come from the nav back
 * stack and survive process death.
 */
@Composable
fun DsBottomNavigation(
    destinations: List<NavDestination>,
    selectedKey: String,
    onSelect: (NavDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    // At most five items, so checking on every composition costs nothing and catches bad input early.
    validateDestinations(destinations, selectedKey)
    val colors = AppTheme.colors
    NavigationBar(modifier = modifier, containerColor = colors.surface, contentColor = colors.onSurfaceVariant) {
        destinations.forEach { destination ->
            NavigationBarItem(
                selected = destination.key == selectedKey,
                onClick = { onSelect(destination) },
                // The item's own description includes the badge, so the icon and badge are hidden
                // from accessibility to avoid reading the count twice.
                modifier = Modifier.semantics { contentDescription = navItemDescription(destination) },
                icon = {
                    BadgedBox(
                        badge = { destination.badge?.let { NavBadgeView(it) } },
                        modifier = Modifier.clearAndSetSemantics {},
                    ) {
                        Icon(painterResource(destination.icon), contentDescription = null)
                    }
                },
                label = { Text(destination.label, style = AppTheme.typography.labelSmall) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = colors.onSecondaryContainer,
                    selectedTextColor = colors.onSurface,
                    indicatorColor = colors.secondaryContainer,
                    unselectedIconColor = colors.onSurfaceVariant,
                    unselectedTextColor = colors.onSurfaceVariant,
                ),
            )
        }
    }
}

@Composable
private fun NavBadgeView(badge: NavBadge) {
    when (badge) {
        NavBadge.Dot -> DsBadge()
        is NavBadge.Count -> DsBadge(count = badge.value)
    }
}
