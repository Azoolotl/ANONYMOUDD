# The Anonymous — Fabric mod

Minecraft Java **1.21.11** Fabric mod featuring the Anonymous Hunter progression, the Watching God, Nocturne, and the sanctuary system.

## Toolchain

| Component | Version |
|---|---|
| Minecraft | 1.21.11 |
| Java | 21 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.141.3+1.21.11 |
| Yarn mappings | 1.21.11+build.4 |
| Fabric Loom | 1.15.4 |
| GeckoLib | 5.4.5 |
| Gradle | 9.2.1 |

## Source layout

The complete source project is stored in `the-anonymous-source.zip`. It includes the Java implementation, client sources, resources, GeckoLib assets, voice recordings, documentation and Gradle wrapper.

GitHub Actions extracts that archive into the workspace, updates its Loom pin to 1.15.4, compiles the Java code, runs the pure-Java core rule tests, and builds the remapped mod JAR.

## Build locally

1. Extract `the-anonymous-source.zip`.
2. Open the contained `the-anonymous/` directory.
3. In `gradle.properties`, set `loom_version=1.15.4`.
4. Use JDK 21 and Gradle 9.2.1 or run the Gradle wrapper after updating its distribution URL.
5. Run:

```bash
gradle classes coreSelfTest
gradle build
```

The remapped mod JAR is produced in `build/libs/`.

## GitHub Actions artifact

Every push, pull request, or manual workflow run attempts a build. On success, download the `the-anonymous-build` artifact from the Actions run page.

A successful compilation and core self-test do not replace an actual Minecraft client/server launch test. Multiplayer behaviour, client rendering, sounds and GeckoLib animations still need in-game verification.
