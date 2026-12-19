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

/** Spoken form, so TalkBack says "120 new" and not "99 plus". */
internal fun badgeDescription(count: Int?): String = if (count == null) "New" else "$count new"
