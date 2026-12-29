# Releasing

The library is published to Maven Central as `io.github.rahul-0402:compose-design-system`
([why these coordinates](adr/0001-maven-coordinates.md)). Publishing setup comes from `convention.publishing` in
android-build-logic.

## One-time setup

1. Sign in to [central.sonatype.com](https://central.sonatype.com) with the `rahul-0402` GitHub account. That
   verifies the `io.github.rahul-0402` namespace.
2. Generate a user token (Account → Generate User Token).
3. Create a GPG key for signing, publish the public key to `keyserver.ubuntu.com`, and export the private key:
   `gpg --export-secret-keys --armor <KEY_ID>`.
4. Add the repository secrets:

   | Secret | Value |
   |---|---|
   | `MAVEN_CENTRAL_USERNAME` | token username |
   | `MAVEN_CENTRAL_PASSWORD` | token password |
   | `SIGNING_KEY` | the armored private key |
   | `SIGNING_KEY_PASSWORD` | its passphrase |

## Each release

1. On a branch, set `VERSION_NAME` in `gradle.properties` to the release version (no `-SNAPSHOT`), add the
   version to [CHANGELOG.md](../CHANGELOG.md), and merge it. `buildLogic.version` has to be an android-build-logic
   tag (`v1.1.0`), not a commit.
2. Tag the merge commit and push the tag: `git tag v1.0.0 && git push origin v1.0.0`.
3. The [Release](../.github/workflows/release.yml) workflow checks the tag against `VERSION_NAME` and that
   android-build-logic is pinned to a tag, runs the CI checks and uploads a signed deployment.
4. In the Portal, open Deployments, check the files, and click Publish. It reaches Maven Central in about
   half an hour.
5. Bump `VERSION_NAME` to the next `-SNAPSHOT`.

## Checking locally

No credentials needed:

```bash
./gradlew :designsystem:publishToMavenLocal
scripts/check-publication.sh
```

The script checks that the AAR, sources and javadoc jars, POM and Gradle module metadata are there, and that the
POM has versions for every dependency and doesn't leak test libraries.
