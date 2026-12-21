package dev.rahulghag.designsystem.components

/**
 * Two lines keeps snackbar copy short at the default text size. Past [LARGE_FONT_SCALE] the same
 * copy needs about twice the lines, and cutting it off would hide the message from the people who
 * enlarged text to read it, so the cap is lifted there.
 */
internal fun snackbarMessageMaxLines(fontScale: Float): Int =
    if (fontScale >= LARGE_FONT_SCALE) Int.MAX_VALUE else DEFAULT_MAX_LINES

private const val DEFAULT_MAX_LINES = 2
private const val LARGE_FONT_SCALE = 1.3f
