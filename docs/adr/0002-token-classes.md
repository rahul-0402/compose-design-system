# 2. Token classes are plain classes, not data classes

Status: accepted

## Context

`DsColors`, `DsTypography`, `DsSpacing`, `DsShapes` and `DsElevation` are public and apps construct them: a brand
theme is `lightColors().copy(primary = BrandBlue)`, or a full `DsColors(...)`. Until now they were data classes.

A data class makes every constructor parameter part of the binary API three times over: the constructor, `copy()`
and a `componentN()` per property. Adding a token, which a design system does all the time, changes the first two
descriptors and shifts the numbering of the third. An app that pulls in a newer version of this library through
another dependency, without recompiling, then fails with `NoSuchMethodError`. The ABI check
([README](../../README.md#binary-compatibility)) catches it, but the only way to pass it would be a major version.

After 1.0 that would mean a major release for every new colour role.

## Decision

The token classes are plain `@Immutable` classes with hand-written `equals`, `hashCode`, `toString` and `copy`.
There are no `componentN()` functions. Source compatibility is unchanged: the constructor and `copy()` have the
same parameters and names, and nobody destructures a colour scheme.

Adding a token after 1.0:

1. Add the parameter at the end of the constructor and of `copy()`, with a default (for colours, one that's
   derived from an existing role, so existing themes still meet contrast).
2. Keep the old constructor and the old `copy()` as `@Deprecated(level = DeprecationLevel.HIDDEN)` overloads that
   call the new ones. Hidden overloads stay in the bytecode for old callers but can't be called from new source.
3. Add the token to `equals`, `hashCode` and `toString`. `TokenClassesTest` fails if one is missed.
4. Run `apiDump`. The diff should only add lines.

This is how Material 3's `ColorScheme` grows between releases.

## Alternatives considered

- **Keep data classes, accept a major version per new token**: honest, but a design system that can't add a colour
  role in a minor release is one apps stop upgrading.
- **Poko** (compiler plugin that generates `equals`/`hashCode`/`toString` without `copy` or `componentN`): no
  boilerplate, but the plugin would have to go into android-build-logic's catalog first, and it doesn't generate
  `copy()`, which is the main way apps customise a theme. Worth revisiting if more public value classes appear.
- **Internal constructor plus factory functions or a builder**: hides the constructor, but the factory's signature
  has the same problem, so it moves the work rather than removing it.
- **Interfaces with private implementations**: binary compatible for readers, but apps can't override a single
  token without implementing all of them, and `@Immutable` has to be trusted rather than checked.

## Consequences

- About 300 lines of boilerplate across five files. It's mechanical and covered by `TokenClassesTest`, which
  changes one backing field at a time and checks all four functions notice.
- `@Immutable` is now a promise the compiler can't check on a plain class. Every property is a `val` of a stable
  type, and the stability report in CI still confirms the classes are inferred stable.
