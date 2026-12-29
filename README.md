# compose-design-system

Design tokens, theming and Jetpack Compose components, with screenshot tests and a catalog app.

<p>
  <img src="designsystem/src/test/screenshots/button_variants_light.png" width="260" alt="Buttons">
  <img src="designsystem/src/test/screenshots/textfield_states_dark.png" width="260" alt="Text fields, dark theme">
  <img src="designsystem/src/test/screenshots/list_items_light.png" width="260" alt="List items">
</p>

Every component, in light and dark, with a usage snippet: [docs/components.md](docs/components.md). The images are
the screenshot-test goldens, so they can't drift from what the code renders.

Work in progress — see [ROADMAP.md](ROADMAP.md).

## Using it

```kotlin
dependencies {
    implementation("io.github.rahul-0402:compose-design-system:<version>")
}
```

Not on Maven Central yet: the first release is v1.0.0. Until then, `./gradlew :designsystem:publishToMavenLocal`
and add `mavenLocal()` to try it. Each Compose dependency is published with the version it was built and tested
against, so the library doesn't need your Compose BOM and doesn't force its own on you. How releases work:
[docs/releasing.md](docs/releasing.md).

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

The same goldens are the [component gallery](docs/components.md). `scripts/check-gallery.py` (run in CI) fails when a golden has no gallery entry or the docs point at an image that doesn't exist.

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

- Adding a token to `DsColors`, `DsTypography`, `DsSpacing`, `DsShapes` or `DsElevation` changes their constructor and `copy()`. They're plain classes rather than data classes so the old signatures can stay behind as hidden overloads; [ADR 0002](docs/adr/0002-token-classes.md) has the steps.
- Only the release variant is checked, since that's the one that gets published.

## Publishing

`convention.publishing` from android-build-logic publishes the `release` variant with sources and a Dokka javadoc
jar. CI runs `publishToMavenLocal` and [`scripts/check-publication.sh`](scripts/check-publication.sh) on every PR, so a
broken POM shows up before a release. A `v*` tag runs the [release workflow](.github/workflows/release.yml), which
uploads a signed, staged deployment to the Central Portal; it goes public only after a manual Publish click there.
Details and the secrets it needs: [docs/releasing.md](docs/releasing.md). The coordinates are explained in
[ADR 0001](docs/adr/0001-maven-coordinates.md).

Known limitations:

- `ui-tooling-preview` is a runtime dependency of the AAR because the Compose convention adds it as
  `implementation` for `@Preview`. It's small and every Compose app already has it, but it shouldn't be there.
- Nothing has been uploaded yet. The release workflow has only been checked up to the upload step; the first real
  run is v1.0.0.

## Catalog

```bash
./gradlew :catalog:installDebug
```

Every page is an entry in `CatalogScreen`. Adding one makes the `when` in `CatalogApp.kt` stop compiling until the page has a screen, so a component can't be added to the list without one.
