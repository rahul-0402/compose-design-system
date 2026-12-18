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
