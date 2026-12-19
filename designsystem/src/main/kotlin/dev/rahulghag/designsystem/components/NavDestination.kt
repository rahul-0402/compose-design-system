package dev.rahulghag.designsystem.components

import androidx.compose.runtime.Immutable

/**
 * A top-level destination in [DsBottomNavigation]. [key] identifies it and must be unique;
 * [icon] is a drawable resource id.
 */
@Immutable
data class NavDestination(val key: String, val label: String, val icon: Int, val badge: NavBadge? = null)

sealed interface NavBadge {
    /** Something new, no count. */
    data object Dot : NavBadge

    data class Count(val value: Int) : NavBadge {
        init {
            require(value > 0) { "Use no badge instead of a count of $value" }
        }
    }
}

// Material guidance: a bottom bar is for 3-5 top-level destinations. Two belong in tabs, six or
// more in a navigation drawer.
internal const val MIN_DESTINATIONS = 3
internal const val MAX_DESTINATIONS = 5

internal fun validateDestinations(destinations: List<NavDestination>, selectedKey: String) {
    require(destinations.size in MIN_DESTINATIONS..MAX_DESTINATIONS) {
        "Bottom navigation takes $MIN_DESTINATIONS-$MAX_DESTINATIONS destinations, got ${destinations.size}"
    }
    val duplicates = destinations.groupBy { it.key }.filterValues { it.size > 1 }.keys
    require(duplicates.isEmpty()) { "Duplicate destination keys: $duplicates" }
    require(destinations.any { it.key == selectedKey }) { "No destination with key '$selectedKey'" }
}

/** What TalkBack reads for an item: the label plus the badge, e.g. "Inbox, 3 new". */
internal fun navItemDescription(destination: NavDestination): String = when (val badge = destination.badge) {
    null -> destination.label
    NavBadge.Dot -> "${destination.label}, new"
    is NavBadge.Count -> "${destination.label}, ${badgeDescription(badge.value)}"
}
