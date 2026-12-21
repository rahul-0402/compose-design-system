package dev.rahulghag.designsystem.components

/** What a badge shows: `null` for a dot ("something new"), otherwise the count capped at [max] as "99+". */
internal fun badgeText(count: Int?, max: Int = 99): String? {
    require(max > 0) { "max must be positive, was $max" }
    return when {
        count == null -> null
        count > max -> "$max+"
        else -> count.toString()
    }
}
