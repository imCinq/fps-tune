<p align="center">
  <img src="src/main/resources/assets/fpstune/icon.png" alt="FPS Tune logo" width="160">
</p>

<h1 align="center">FPS Tune</h1>

<p align="center">A small client-side Minecraft mod that smooths stutter in particle-heavy and rainy scenes.</p>

FPS Tune limits some of what your game draws when a scene gets unusually busy. It is off until you turn it on. It does not replace general rendering optimizers or promise higher FPS.

## Features

- **Particle limit:** caps how many new particles appear each tick, keeping room for the ones near you.
- **Optional limits:** a maximum number of particles on screen, and hiding far-away ones.
- **Adaptive mode:** lowers the particle limit when frames stay slow, then raises it again.
- **Rain and snow:** Normal, Lighter or Hidden. Sounds keep playing.
- **Overlay:** optional on-screen particle counters.
- **F6** turns it on or off.

The trade-off is visual: fewer particles, and less rain and snow if you choose. Gameplay, the world and the server are untouched, and the mod sends no data.

## Download

Get the file for your Minecraft version and loader from [Releases](https://github.com/imCinq/fps-tune/releases).

| Minecraft | Fabric | NeoForge | Forge | Release |
| --- | :-: | :-: | :-: | --- |
| 26.4 | ✅ | ✅ (beta loader) | | [v1.4.0-mc26.4](https://github.com/imCinq/fps-tune/releases/tag/v1.4.0-mc26.4) |
| 26.3 | ✅ | ✅ | ✅ (one-off build) | [v1.4.0](https://github.com/imCinq/fps-tune/releases/tag/v1.4.0) |
| 26.1.2 | | ✅ (no longer updated) | | [v1.4.0](https://github.com/imCinq/fps-tune/releases/tag/v1.4.0) |
| 1.21.11 | ✅ | ✅ | | [v1.4.0](https://github.com/imCinq/fps-tune/releases/tag/v1.4.0) |

Older builds for 1.21.1 and 26.2 are in the [v1.2.5 release](https://github.com/imCinq/fps-tune/releases/tag/v1.2.5). They are no longer updated.

## Install

1. Install the matching loader. On Fabric, also install Fabric API.
2. Put one FPS Tune JAR in your `mods` folder.
3. Press **F6** in game, or open the settings from Mod Menu (Fabric, optional) or the Mods screen (NeoForge and Forge).

Some servers restrict client mods. Check their rules before turning it on.

## Performance

A deliberately extreme particle stress test on an Apple M2:

| Minecraft | Average FPS | 95th percentile frame time |
| --- | --- | --- |
| 1.21.11 | 210 → 215 | 6.65 → 5.63 ms |
| 26.2 | 79 → 103 | 17.61 → 14.39 ms |

Fewer particles are drawn with the mod on, and your results will differ. See the [benchmarking notes](docs/BENCHMARKING.md).

## More

- [Settings](docs/CONFIGURATION.md)
- [Compatibility and troubleshooting](docs/COMPATIBILITY.md)
- [Privacy](docs/PRIVACY.md)
- [Changelog](CHANGELOG.md)
- [Contributing](.github/CONTRIBUTING.md) and [architecture](docs/ARCHITECTURE.md)

FPS Tune is [MIT licensed](LICENSE). It is not affiliated with Mojang or Microsoft.
