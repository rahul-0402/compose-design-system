# Roadmap

Goal: a small, opinionated Compose design system that a real app could adopt — tokens first, components second, every component covered by screenshot tests, published to Maven Central.

## Milestone 1 — Foundations
- [x] Project setup using the conventions from [android-build-logic](https://github.com/rahul-0402/android-build-logic)
- [x] Tokens: color (light/dark), typography, spacing, shape, elevation
- [x] `AppTheme` with `CompositionLocal`s for tokens, Material 3 interop
- [x] Catalog app skeleton (one screen per component)

## Milestone 2 — Core components
- [x] Buttons (primary, secondary, tertiary, destructive; loading + disabled states)
- [x] Text fields (with error, helper text, character counter)
- [x] Cards and list items
- [x] Chips, badges, avatars
- [x] Top app bar and bottom navigation

## Milestone 3 — Feedback and overlays
- [x] Snackbar / toast host
- [x] Dialogs and bottom sheets
- [x] Empty, loading and error states
- [x] Skeleton loaders

## Milestone 4 — Quality
- [x] Roborazzi screenshot tests for every component, light + dark, font scale 1.0 and 1.5
- [x] Accessibility: content descriptions, touch targets, contrast checks
- [ ] Compose stability report clean (no unstable params in public API)
- [ ] Binary compatibility validator on the public API

## Milestone 5 — Release
- [ ] Publish to Maven Central
- [ ] Docs site / README gallery with screenshots
- [ ] v1.0.0 release
