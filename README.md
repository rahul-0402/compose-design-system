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

## Catalog

```bash
./gradlew :catalog:installDebug
```

Every page is an entry in `CatalogScreen`. Adding one makes the `when` in `CatalogApp.kt` stop compiling until the page has a screen, so a component can't be added to the list without one.
