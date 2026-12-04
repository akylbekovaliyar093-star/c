# Chunk Limit

A separate Minecraft Forge 1.20.1 mod for Java 17.

## Targets
- Client render-distance slider: up to 64 chunks.
- Server view distance: 64 chunks.
- Server simulation distance: 56 chunks.

## Compatibility with Block Wars
This project uses its own mod ID (`chunklimit`) and Java package
(`com.akylbek.chunklimit`). It does not edit or replace Block Wars files,
registries, commands, or configuration.

Both JARs can be placed in the same `mods` folder. The server-side
simulation-distance setting must be supported by the server as well as
the client. On a multiplayer server, install this mod on the server too.

## Build
Run `gradle build` with Java 17 and Gradle 8.8 or use the GitHub Actions
workflow. The JAR is created in `build/libs`.
