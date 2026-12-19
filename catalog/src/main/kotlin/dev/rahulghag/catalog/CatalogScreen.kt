package dev.rahulghag.catalog

/**
 * Every page in the catalog. Adding a component means adding an entry here; the exhaustive
 * `when` in [CatalogContent] then refuses to compile until the entry has a screen.
 */
enum class CatalogScreen(val title: String, val section: Section) {
    Colors("Colour", Section.Foundations),
    Typography("Typography", Section.Foundations),
    Spacing("Spacing", Section.Foundations),
    Shapes("Shape", Section.Foundations),
    Elevation("Elevation", Section.Foundations),
    Buttons("Buttons", Section.Components),
    TextFields("Text fields", Section.Components),
    Cards("Cards and list items", Section.Components),
    ChipsBadgesAvatars("Chips, badges and avatars", Section.Components),
    Navigation("App bar and bottom navigation", Section.Components),
    ;

    enum class Section(val title: String) {
        Foundations("Foundations"),
        Components("Components"),
    }
}
