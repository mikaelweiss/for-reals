# For Reals

Server-side Fabric mod for Minecraft 26.3 and 26.4 that makes biomes, weather and ecosystems feel real. Goals and design are in `README.md` and `docs/` (`problems.md`, `principles.md`, `plan.md`). Requires Java 25.

## Commands

- `./gradlew build`: a jar per version in `versions/<mc version>/build/libs/`, plus unit tests
- `./gradlew :26.4:runGameTest`: game tests on a headless server
- `./gradlew :26.4:runClient` / `:26.4:runServer`

## Gotchas

- Multi-version via Stonecutter (hard mode). Code that differs between Minecraft versions goes behind Stonecutter comments; each version's dependency versions live in `versions/<mc version>/gradle.properties`. Build both versions before finishing.
- Biome lookups go through `climate/BiomeAt.java`, because 26.4 stores a biome per block.
- All logic must run server-side; clients joining a dedicated server don't have the mod.
- The mod only activates in worlds with the `forreals:core` data pack enabled (see `Switch.java`). Worlds without it must play as vanilla.
