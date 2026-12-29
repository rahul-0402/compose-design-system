# Changelog

Published to Maven Central as `io.github.rahul-0402:compose-design-system`. Versions follow semver for the public
ABI in [`designsystem/api/designsystem.api`](designsystem/api/designsystem.api): a minor release only adds lines to
it.

## v1.0.0

First release.

### Theme and tokens
- `AppTheme`, with `AppTheme.colors` / `.typography` / `.spacing` / `.shapes` / `.elevation` to read tokens. It also
  sets up `MaterialTheme` from the same tokens, so Material 3 components inside it match.
- `DsColors` with `lightColors()` / `darkColors()`: semantic roles with on-colours, including success, warning and
  inverse roles. Every pair meets WCAG AA in both themes.
- `DsTypography` (`defaultTypography(fontFamily)`), `DsSpacing` (4dp grid), `DsShapes`, `DsElevation`.

### Components
- Buttons: `DsButton` in primary, secondary, tertiary and destructive, with loading and disabled states.
- `DsTextField` with helper text, error and a character counter.
- `DsCard`, `DsListItem`.
- `DsFilterChip`, `DsInputChip`, `DsBadge`, `DsAvatar` (image or initials).
- `DsTopAppBar`, `DsBackButton`, `DsNavigationBar` / `DsNavigationBarItem`.
- `DsSnackbarHost` / `DsSnackbar`.
- `DsDialog`, `DsModalBottomSheet`.
- `DsEmptyState`, `DsErrorState`, `DsLoadingState`, `DsSkeleton`, `DsSkeletonGroup`.

Every component with an image and a snippet: [docs/components.md](docs/components.md).

### Guarantees checked in CI
- Roborazzi screenshots of every component in light and dark, at font scale 1.0 and 1.5.
- 48dp touch targets and a label on every interactive node; contrast of every token pair.
- Every public composable is skippable with only stable parameters.
- The public ABI matches the committed dump.
- The POM and Gradle metadata give every dependency a version, so the library doesn't need your Compose BOM.

### Requirements
minSdk 26. Built against Compose BOM 2026.12.00, Kotlin 2.5.0, AGP 9.5.3, compileSdk 37.2.

### Known limitations
- `ui-tooling-preview` is a runtime dependency of the AAR (see the README's Publishing section).
- Progress indicators and skeleton pulses are screenshot-tested at their first frame only.
