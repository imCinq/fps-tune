# Contributing

## Ground rules

- Client-only. No networking, telemetry, packet changes, or anything that affects gameplay (combat, movement, inventory, targeting, clicking).
- Off by default.
- Prefer narrow, measurable changes.
- Settings text is written for players: plain words and the visible trade-off.
- Add tests for bug fixes and behavior changes, and update `docs/PRIVACY.md` if any new data is read or stored.

## Layout

| Path | Contents |
| --- | --- |
| `src/main`, `src/test` | Shared code and tests |
| `src/common` | Code shared by some versions, listed in each target's build |
| `src/<version>` | Fabric code for one Minecraft version |
| `src/<version>-neoforge`, `src/<version>-forge` | NeoForge and Forge code |
| `gradle/versions` | Version profiles |
| `neoforge/`, `forge/` | Separate Gradle projects |

Some classes differ between versions, so check `src/common` and every `src/<version>` copy when changing one.

## Building

- Fabric: `./gradlew build -Pmc_target=26.3` (or `26.4`, `1.21.11`)
- NeoForge and Forge: `./gradlew :neoforge-26.3:build` or `:forge-26.3:build`

CI builds every target on each pull request. Mixins depend on Minecraft internals, so check the target bytecode before changing one and test it in a running client.

## Releases

Pushing an annotated `vX.Y.Z` tag (`vX.Y.Z-mc26.4` for 26.4) builds a draft release with JARs, sources and checksums. Publish it after testing in game.
