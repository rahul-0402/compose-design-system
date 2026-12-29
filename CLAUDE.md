# compose-design-system

Jetpack Compose design system: tokens, `AppTheme`, components, and a catalog app. See `ROADMAP.md` for what's done and what's next.

## Commands

```bash
./gradlew spotlessApply                      # format (ktlint) — run before committing
./gradlew build -PwarningsAsErrors=true      # compile, lint, unit tests
./gradlew buildHealth                        # dependency analysis: unused / undeclared deps fail
./gradlew :koverVerifyCoverage               # merged line coverage minimum (coverage.minLines)
./gradlew :designsystem:verifyRoborazziDebug # screenshot tests against src/test/screenshots
./gradlew :designsystem:apiDump              # rewrite designsystem/api/designsystem.api after a public API change
./gradlew :catalog:installDebug              # run the catalog on a device
```

CI runs the build, buildHealth, coverage and screenshot checks; a change is done when they pass locally (screenshots: when CI passes). Needs JDK 17+ and Android SDK platform 37.2 (`sdk.dir` in `local.properties`). If the build OOMs, add `--max-workers=2`.

## Build setup

There's no `build-logic/` here. Convention plugins and the `libs` version catalog come from [android-build-logic](https://github.com/rahul-0402/android-build-logic) via JitPack, pinned by `buildLogic.version` in `gradle.properties`. Don't add plugin or library versions locally; if something is missing from the catalog, it belongs in android-build-logic.

## Modules

- `:designsystem` — library. `tokens/` (colours, type, spacing, shape, elevation), `theme/` (`AppTheme`, CompositionLocals, Material 3 mapping), `components/`.
- `:catalog` — app with one page per token group and component.

## Conventions

- Components are named `Ds*` (`DsButton`, `DsCard`), take `modifier: Modifier = Modifier` as the first optional parameter, and read tokens only through `AppTheme.colors` / `.typography` / `.spacing` / `.shapes` / `.elevation`. No hard-coded colours or dp values except named private constants.
- Wrap Material 3 for behaviour (ripple, focus, touch targets, semantics); style it from tokens.
- Accessibility is part of the component: 48dp touch targets, roles and state descriptions, merged semantics where a row reads as one item.
- Logic that can be pulled out of a composable (colour mapping, text rules) goes in a plain `internal` function with a JUnit 5 test. Composables are excluded from coverage and covered by Roborazzi screenshot tests instead: add a `ScreenshotTest` subclass for every new component. Goldens are recorded on CI only, via the `record-screenshots` PR label; never commit locally recorded PNGs.
- Public API changes show up in `designsystem/api/designsystem.api`; `apiCheck` fails until it's regenerated with `apiDump`. Don't add parameters to an existing public composable without keeping the old signature as a hidden deprecated overload.
- Token classes (`DsColors` etc.) are plain classes with hand-written `equals` / `hashCode` / `toString` / `copy`, not data classes. To add a token, follow `docs/adr/0002-token-classes.md`.
- Library resources must use the `designsystem_` prefix (enforced by the convention plugin).
- Every new component gets a `CatalogScreen` entry and a page; the exhaustive `when` in `CatalogApp.kt` won't compile without one.
- Every screenshot test also gets an entry in `docs/components.md` (light and dark golden, a short note, a snippet). `scripts/check-gallery.py` fails in CI without one.
- Minimal comments, explaining why rather than what. No emojis in code.

## Git and PRs

- Conventional commits: `feat(button): …`, `fix(textfield): …`, `docs: …`. Several small commits per PR.
- One roadmap item per PR; tick its box in `ROADMAP.md` in the same PR.
- PR body: What / How to check / Notes, then a collapsed "Talking points" section with the design decisions and trade-offs.
- Branch from `main`. Never force-push `main`.
