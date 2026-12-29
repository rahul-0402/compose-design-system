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

## Catalog

```bash
./gradlew :catalog:installDebug
```

Every page is an entry in `CatalogScreen`. Adding one makes the `when` in `CatalogApp.kt` stop compiling until the page has a screen, so a component can't be added to the list without one.
