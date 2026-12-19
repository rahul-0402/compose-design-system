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
    Bars("Top app bar and navigation bar", Section.Components),
    Snackbar("Snackbar", Section.Feedback),
    DialogsSheets("Dialogs and bottom sheets", Section.Feedback),
    States("Empty, loading and error states", Section.Feedback),
    Skeletons("Skeleton loaders", Section.Feedback),
    ;

    enum class Section(val title: String) {
        Foundations("Foundations"),
        Components("Components"),
        Feedback("Feedback and overlays"),
    }
}
