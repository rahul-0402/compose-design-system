# 1. Maven coordinates and how releases reach Central

Status: proposed (needs the namespace verified before the first upload)

## Context

The library is going to Maven Central. That needs a group ID in a namespace the Central Portal has verified for the
publishing account, and a release process that can't ship something half-built.

The Kotlin package is `dev.rahulghag.designsystem`. Using `dev.rahulghag` as the group ID as well would read nicely,
but the Portal only grants a reverse-domain namespace after a DNS TXT record proves ownership of `rahulghag.dev`.

## Decision

- Coordinates: `io.github.rahul-0402:compose-design-system`.
- The package stays `dev.rahulghag.designsystem`. Group ID and package are independent; changing the package now
  would rename every import for no gain.
- Releases come from a `v*` tag. The workflow checks that the tag matches `VERSION_NAME`, runs the same checks as CI,
  and uploads a signed, staged deployment. Someone releases it by hand in the Portal.
- Between releases `VERSION_NAME` is a `-SNAPSHOT`. The release workflow refuses to run on one.

## Alternatives considered

- **`dev.rahulghag`**: matches the package, but needs the domain, and the namespace would stop being verifiable
  if the domain ever lapsed. Every published artifact keeps its group ID forever, so the dependency on a domain
  renewal is permanent.
- **JitPack only** (what android-build-logic does): no signing or namespace setup, but consumers have to add a
  third-party repository, builds happen on first request, and many companies block JitPack. Fine for build tooling
  pinned by one person; not for a library apps depend on.
- **Automatic release after upload**: one fewer manual step, but a bad upload to Central can't be deleted. The
  manual click is the last chance to look at the staged files.

## Consequences

- If the domain is bought and verified later, moving to `dev.rahulghag` is a breaking change for consumers
  (new coordinates). Worth deciding before 1.0, not after.
- Releasing needs four repository secrets (see [docs/releasing.md](../releasing.md)). Without them the workflow
  fails before building anything.
