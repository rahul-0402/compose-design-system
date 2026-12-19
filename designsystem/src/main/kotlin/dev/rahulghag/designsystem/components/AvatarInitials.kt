package dev.rahulghag.designsystem.components

/**
 * Up to two initials: first letter of the first and last word ("Rahul Ghag" → "RG"), or the
 * first letter of a single word. Works on code points, so names starting with characters outside
 * the Basic Multilingual Plane don't get split in half.
 */
internal fun initials(name: String): String {
    val words = name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
    if (words.isEmpty()) return ""
    val picked = if (words.size == 1) listOf(words.first()) else listOf(words.first(), words.last())
    return picked.joinToString("") { word -> String(Character.toChars(word.codePointAt(0))).uppercase() }
}

/**
 * Picks one of [count] background colours from the name, so the same person gets the same
 * colour on every screen and every launch. `hashCode` on String is specified by the JDK, so it's
 * stable across devices and app versions.
 */
internal fun avatarColorIndex(name: String, count: Int): Int {
    require(count > 0) { "count must be positive, was $count" }
    return Math.floorMod(name.trim().lowercase().hashCode(), count)
}
