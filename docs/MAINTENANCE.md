# Maintenance and update process

## Remote-only execution

All builds, tests, audits, mapping generation, bytecode inspection, graphical smoke tests, and artifact inspection must run through GitHub Actions or another owner-approved remote environment. Do not install, download, or run Java, any JDK, Gradle, the Gradle Wrapper distribution, or project dependencies on the owner's device.

## Routine dependency update

1. Review the upstream release notes and compatibility requirements.
2. Change only the relevant value in `gradle/versions/<minecraft-version>.properties`. The pinned Mod Menu version must remain compatible with that target and is reviewed like every other dependency; do not auto-merge its Dependabot update.
   For Gradle itself, regenerate the official Wrapper and verify both published checksums.
3. Trigger the hosted GitHub Actions build and wait for all tests to pass.
4. Confirm the hosted workflow runs both repository audit scripts.
5. Review the produced hosted artifacts and dependency changes.
6. Record the change in `CHANGELOG.md`.
7. Merge only after CI passes.

Dependabot may open update pull requests, but it must not auto-merge them.

## Minecraft version update

Update Minecraft compatibility in a dedicated branch and pull request:

1. Add or update the matching profile in `gradle/versions/` with Minecraft, loader, API or NeoForge, build plugin, Java, mappings, and artifact settings documented as compatible by their official projects.
2. Select remapping Loom for Fabric 1.21.1/1.21.11, non-remapping Loom for Fabric 26.2/26.3, or an isolated ModDevGradle NeoForge project for each target. Each target has its own isolated project, including `neoforge-26.3` with NeoForge `26.3.0.86`, ModDevGradle `2.0.148`, and Java 25.
3. Regenerate mappings in a GitHub-hosted build for the selected target.
4. Compile in the hosted workflow before changing mixins so mapping or signature failures are visible.
5. Inspect the affected client render bytecode, including `ParticleEngine.add`, `ParticleEngine.tick`, and `WeatherEffectRenderer.render` inside `LevelRenderer.addWeatherPass` for 1.21.11/26.2/26.3 or `LevelRenderer.renderSnowAndRain` for 1.21.1 when applicable.
6. Adapt a mixin only when the new bytecode requires it, and avoid hooks that can stall render-worker queues.
7. Add tests for any changed admission behavior and build every supported target.
8. Run a graphical client in a GitHub-hosted or other owner-approved remote environment with FPS Tune disabled and enabled for the new target.
9. In that remote environment, test a controlled particle storm, diagnostics overlay, Adaptive budget behavior, and optional weather-off suppression (streaks plus landing splash hidden while rain/snow sounds continue), then verify that normal particles, menus, world loading, disconnects, and shutdown remain stable.
10. Update the target metadata (`fabric.mod.json` or `META-INF/neoforge.mods.toml`), `README.md`, `AGENTS.md`, `docs/COMPATIBILITY.md`, `docs/DISTRIBUTION.md`, and `CHANGELOG.md`. Recheck the optional Mod Menu settings screen when its API or Minecraft compatibility changes.

Do not claim support for a Minecraft version based only on compilation.

## Release process

1. Confirm the working tree contains no secrets or generated files.
2. Trigger and confirm the hosted release workflow runs the selected-target build and both audit scripts.
3. Confirm all tests pass and inspect the hosted `fps-tune-*.jar` artifacts.
4. For a full release, set the same version in `gradle.properties`, `CHANGELOG.md`, and the release tag. For a target-specific patch, keep the internal version and use the documented target tag.
5. Merge through a pull request with the required CI check.
6. Create an annotated `vX.Y.Z` tag for a full release, or the documented target-specific tag such as `v1.1.1-mc1.21.1`, and push it.
7. Let the matching release workflow rebuild from the annotated tag, verify its signed target commit and `main` ancestry, and stage or publish JARs plus SHA-256 checksums. Target-specific workflows may create a draft first; publish only after the required remote client validation and maintainer review. For the 1.21.1 patch, run the hosted promotion mode in `release-1.21.1.yml` to attach the already verified target JARs to the existing `v1.1.1` release.
8. Download the release artifact, verify its checksum, and smoke-test that exact JAR before announcing it.

## Player update behavior

There is no in-mod updater. Updating means downloading the new GitHub Release JAR, removing the older FPS Tune JAR from the instance, adding the new JAR, and keeping only one FPS Tune version installed. Existing settings remain in `config/fpstune.properties`. The renamed release reads an existing `config/coretune.properties` only when the new file is absent, writes the migrated values to `config/fpstune.properties`, and leaves the original file untouched. Migration code and tests are required if the configuration format changes.

## NeoForge target maintenance

Keep each NeoForge project isolated from the Fabric root build. Projects include `neoforge-1.21.1`, `neoforge-1.21.11`, `neoforge-26.2`, and `neoforge-26.3`; each has a matching profile, versioned Java/resources directories, and hosted checks. Update the matching `gradle/versions/<version>-neoforge.properties`, versioned Java/resources directories, and NeoForge workflow together. Verify the exact target-version API event signatures and packaged TOML before merging a loader-specific change.


## Fabric 26.3 port

Use `./gradlew :clean :build -Pmc_target=26.3` only on GitHub-hosted runners. The `gradle/versions/26.3.properties` profile selects the non-remapping Loom plugin, sets `archive_suffix=-mc26.3` and `source_directory=src/26.3`, and outputs `fps-tune-mc26.3-<version>.jar`. During v1.3.0 development, `mc_target=26.3` is the default; retain explicit profiles for historical targets until the release transition is complete. NeoForge 26.3 remains a beta preview in an isolated project with hosted build, audit, and startup-smoke coverage; it is excluded from stable v1.3.0 until the loader reaches stable. Quilt is deferred from v1.3.0.

Inspect `ParticleEngine.tick`, `ParticleEngine.add` and its exact queue insertion instruction, plus the precipitation renderer and callers before adapting injections. Preserve successful-admission accounting and client-thread ownership. Deprecated APIs are not automatically broken APIs: migrate a bridge only when required or separately justified. Do not suppress missing mixin hooks to make a launch pass.

## NeoForge 26.1.2 target

The isolated `:neoforge-26.1.2` project uses Java 25, ModDevGradle 2.0.148, and NeoForge 26.1.2.114. Its profile and source set live under `gradle/versions/26.1.2-neoforge.properties` and `src/26.1.2-neoforge`. The dedicated hosted workflow builds, runs shared tests, audits client-only boundaries and packaging, and launches the client under Xvfb. Startup coverage does not replace gameplay and visual settings checks.

## Minecraft 26.4.1

Fabric: the 26.4 target also covers Minecraft 26.4.1 with the same jar. 26.4.1 is a hotfix: every class FPS Tune hooks (`ParticleEngine`, `ClientLevel`, `WeatherEffectRenderer`, the screen classes) is byte-identical to 26.4, and the changed classes (`Minecraft`, `Camera`, `Identifier`, realms and render backends) only add members. The profile builds against 26.4.1 (Fabric API `0.170.0+26.4.1`) and the metadata accepts `26.4` through `26.4.1`. `client-26.4.yml` runs the real client on both versions, passing `-Ptarget_override_<profile key>=<value>` for 26.4.

NeoForge: NeoForge 26.4.1 renamed the GUI layer API to HUD (`RegisterGuiLayersEvent` to `RegisterHudLayersEvent`, `VanillaGuiLayers` to `VanillaHudLayers`, `GuiLayer` to `HudLayer`), so 26.4.1 is its own isolated project `:neoforge-26.4.1` (`neoforge/26.4.1`, `src/26.4.1-neoforge`, `gradle/versions/26.4.1-neoforge.properties`, NeoForge `26.4.1.1-beta`) producing `fps-tune-neoforge-26.4.1-<version>.jar`. The 26.4 NeoForge jar stays 26.4 only.

## Fabric and NeoForge 26.4 port

Use `./gradlew :clean :build -Pmc_target=26.4` only on GitHub-hosted runners. The `gradle/versions/26.4.properties` profile uses non-remapping Loom 1.19.7 (Gradle 9.8+), Fabric Loader 0.20.1, Fabric API `0.169.3+26.4`, and Mod Menu `22.0.0-rc.1`, and outputs `fps-tune-mc26.4.1-<version>.jar`. NeoForge 26.4 is built as the isolated `neoforge-26.4` project against the beta loader `26.4.0.2-beta` (ModDevGradle 2.0.148); rebuild it against the first stable NeoForge 26.4. Forge has no 26.4 build yet. The NeoForge `GuiLayer.render` also lost its delta argument.

26.4 changes the mod had to follow:

- `WeatherEffectRenderer` has a single `render(WeatherRenderState, RenderPass, OitStage)`; the private pipeline overload and `renderOit` are gone, so the weather-off cancel targets that one method.
- `HudElement.extractRenderState` and screen render methods no longer take mouse or delta arguments.
- Tab titles are given to `MenuTabBar.Builder.addTab(title, tab)`, and `GridLayoutTab` has no title. The per-target `FPSTuneGridTab` keeps the title; older targets just pass it to `GridLayoutTab`.
- `Screen.addRenderableOnly` was removed; per-target `FPSTuneScreen.addLabel` adds text widgets (inactive, so never focused) with `addRenderableWidget` on 26.4.

Hosted checks: the CI matrix entry for 26.4 (build, shared tests, mixin bytecode evidence, client-only audit) and `client-26.4.yml` (real client with Mod Menu present and absent, settings/HUD screenshots, weather-off cancellation). Rain and snow with weather lightening were not exercised in a real storm on 26.4.
