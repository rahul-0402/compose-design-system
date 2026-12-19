package dev.rahulghag.designsystem.tokens

import androidx.compose.ui.graphics.Color

/**
 * Raw colour values. Nothing outside the tokens package should use these directly:
 * components read semantic roles from [DsColors] so light and dark themes stay in one place.
 */
internal object Palette {
    val Teal10 = Color(0xFF00201A)
    val Teal20 = Color(0xFF00382E)
    val Teal30 = Color(0xFF005143)
    val Teal40 = Color(0xFF0A6B59)
    val Teal80 = Color(0xFF7DD8BE)
    val Teal90 = Color(0xFFB9F2DF)

    val Slate10 = Color(0xFF141B27)
    val Slate20 = Color(0xFF283141)
    val Slate30 = Color(0xFF3E4858)
    val Slate40 = Color(0xFF566070)
    val Slate80 = Color(0xFFBCC6D6)
    val Slate90 = Color(0xFFD8E2F3)

    val Neutral6 = Color(0xFF0F141B)
    val Neutral10 = Color(0xFF181C22)
    val Neutral17 = Color(0xFF242A32)
    val Neutral90 = Color(0xFFE1E5EC)
    val Neutral95 = Color(0xFFEEF1F6)
    val Neutral98 = Color(0xFFF7F9FC)

    val NeutralVariant30 = Color(0xFF414752)
    val NeutralVariant50 = Color(0xFF6E7582)
    val NeutralVariant60 = Color(0xFF8A919D)
    val NeutralVariant80 = Color(0xFFC1C7D2)

    val Red40 = Color(0xFFB3261E)
    val Red80 = Color(0xFFF2B8B5)
    val Red20 = Color(0xFF601410)

    val Green40 = Color(0xFF1E6B2E)
    val Green80 = Color(0xFF8FD89B)
    val Green20 = Color(0xFF00390F)

    val Amber40 = Color(0xFF7A5300)
    val Amber80 = Color(0xFFF5C063)
    val Amber20 = Color(0xFF412C00)

    val White = Color(0xFFFFFFFF)
    val Black = Color(0xFF000000)
}
