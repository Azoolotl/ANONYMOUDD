# The Anonymous — Fabric build scaffold

This repository is prepared for the **The Anonymous** Minecraft Java mod. It currently contains the Gradle/Fabric build setup and a minimal metadata file; the mod's Java implementation, client code, mixins, models, animations, textures, and voice assets still need to be added.

## Target toolchain

| Component | Version |
|---|---|
| Minecraft | 1.21.11 |
| Java | 21 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.141.3+1.21.11 |
| Yarn mappings | 1.21.11+build.4 |
| Fabric Loom | 1.14.10 |
| GeckoLib | 5.4.5 |

The build uses Loom's remapping plugin for the obfuscated Minecraft 1.21.11 toolchain. GeckoLib is resolved from its official Maven repository.

## Add the source code

Upload the source tree while preserving these paths:

- `src/main/java/` — common/server mod code.
- `src/client/java/` — client-only HUD, keybinds, rendering and mixins.
- `src/main/resources/` — `fabric.mod.json`, mixin config, assets, sounds, GeckoLib models and animations.

When adding the source, replace the scaffold `src/main/resources/fabric.mod.json` with the project's complete metadata and mixin declarations. Do not leave the placeholder metadata if your source uses different entrypoints or mixin config names.

## Build

Use JDK 21 and Gradle 9.2.1 or newer:

```bash
gradle build
```

The GitHub Actions workflow also builds the project on every push and pull request. Once the source code is present, the remapped mod JAR will be in `build/libs/`.

> **Important:** A successful build of this scaffold only verifies the build configuration and placeholder mod metadata. It does not mean the gameplay implementation is present or tested in Minecraft.
