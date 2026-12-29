# compose-design-system

Design tokens, theming and Jetpack Compose components, with screenshot tests and a catalog app.

Work in progress — see [ROADMAP.md](ROADMAP.md).

## Build

The build setup (SDK levels, Compose, formatting, lint, tests, coverage, dependency checks) comes from
[android-build-logic](https://github.com/rahul-0402/android-build-logic). The version is pinned in
`gradle.properties` as `buildLogic.version`; upgrading is a one-line change.

```bash
./gradlew build                 # compile, lint, unit tests
./gradlew spotlessApply         # format
./gradlew buildHealth           # dependency checks
./gradlew :koverVerifyCoverage  # coverage minimum
```

Requires JDK 17+ and the Android SDK (API 37.2).

## Modules

| Module | What it holds |
|---|---|
| `:designsystem` | Tokens, theme and components |
| `:catalog` | App with one page per token group and component, light/dark toggle |

## Screenshot tests

Every component has [Roborazzi](https://github.com/takahirom/roborazzi) screenshots in light and dark, at font scale 1.0 and 1.5, rendered on Robolectric. Goldens live in [`designsystem/src/test/screenshots`](designsystem/src/test/screenshots), so a visual change shows up as an image diff in the PR.

```bash
./gradlew :designsystem:testDebugUnitTest      # renders every screenshot, doesn't compare
./gradlew :designsystem:verifyRoborazziDebug   # fails on any pixel difference (CI runs this)
```

Don't record goldens locally. Font rendering differs between macOS and the Linux CI runner, so a golden recorded on a laptop fails CI. To accept an intentional change, add the `record-screenshots` label to the PR: a workflow re-records every golden on CI and commits them to the branch. Review the image diff, then push anything to re-run CI.

Known limitations:

- Infinite animations are disabled under Compose's test clock, so progress indicators and skeleton pulses are captured at their first frame. Their size, colour and placement are still checked; the motion isn't.
- Robolectric 4.18 renders on API 36 while the library targets 37 (pinned in `designsystem/src/test/resources/robolectric.properties`).

## Accessibility

What the tests hold every component to:

- **Touch targets and labels.** `TouchTargetTest` renders each component and walks the merged semantics tree, the one TalkBack sees. Every clickable, toggleable or selectable node must be at least 48×48dp and have text or a content description.
- **Contrast.** `ColorContrastTest` checks every on-colour against its container, plus the pairs components draw outside those roles (error text on a surface, labels on a scrolled app bar, navigation icons on their indicator). Text needs 4.5:1, borders and indicators 3:1 (WCAG 1.4.3 and 1.4.11), in both themes.
- **Text scaling.** Screenshots at font scale 1.5 catch clipped or truncated text.

Everything a screen reader hears that the caller doesn't pass in ("Navigate up", "Remove Kotlin", "3 new") is a `designsystem_` string resource, so apps can translate it.

Known limitations:

- Disabled content uses 38% alpha and fails 4.5:1 on purpose; WCAG exempts inactive components.
- The checks run on Robolectric, not on a device with TalkBack on. Focus order and what TalkBack actually announces are still checked by hand in the catalog.
- Contrast is checked on token pairs, not on rendered pixels, so a component that draws a colour on a container the tests don't list won't be caught.

## Compose stability

Every composable in `:designsystem` is skippable and every parameter is inferred as stable. CI enforces it:

```bash
./gradlew :designsystem:compileReleaseKotlin -PcomposeReports=true --rerun
scripts/check-compose-stability.sh designsystem/build/compose/reports designsystem
```

With strong skipping (the default since Kotlin 2.0.20) every restartable composable is skippable, so skippability alone proves nothing. What still matters is how a parameter is compared: stable types with `equals()`, everything else by identity. An unstable `List` parameter skips only when the caller passes the same instance, which a caller building a list inline never does. So the script fails on any parameter that isn't `stable`.

When the compiler can't infer a type that is effectively stable, list it in [`designsystem/compose-stability.conf`](designsystem/compose-stability.conf) with the reason. Today that's only `Painter`.

## Binary compatibility

The public ABI of `:designsystem` is committed in [`designsystem/api/designsystem.api`](designsystem/api/designsystem.api). `check` (and so `build` and CI) fails when the compiled release classes stop matching it, with a diff of what changed.

```bash
./gradlew :designsystem:apiCheck   # compare (runs as part of check)
./gradlew :designsystem:apiDump    # accept an intended change, then commit the file
```

This is a bytecode check, not a source check, and the difference matters for composables. Adding a parameter with a default value still compiles for every caller, but it changes the JVM method descriptor. An app that gets a newer version of this library through another dependency, without recompiling its own code, then crashes with `NoSuchMethodError`. The dump shows that as a changed line. To add a parameter without breaking anyone, keep the old function as a `@Deprecated(level = HIDDEN)` overload that calls the new one.

Additions fail the check too, so every new public declaration shows up in review. The check comes from `convention.android.abi` in android-build-logic. It exists because the Kotlin Gradle plugin's `abiValidation` doesn't see classes compiled by AGP's built-in Kotlin yet.

Known limitations:

- The token classes (`DsColors`, `DsTypography`, `DsSpacing`, `DsShapes`, `DsElevation`) are data classes, so their constructors, `copy()` and `componentN()` are public ABI. Adding a token changes all three, which breaks binary compatibility. That needs fixing before 1.0.
- Only the release variant is checked, since that's the one that gets published.

## Catalog

```bash
./gradlew :catalog:installDebug
```

Every page is an entry in `CatalogScreen`. Adding one makes the `when` in `CatalogApp.kt` stop compiling until the page has a screen, so a component can't be added to the list without one.
