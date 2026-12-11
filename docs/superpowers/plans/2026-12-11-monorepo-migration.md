# BetterVanilla+ Monorepo Migration Implementation Plan

> **For agentic workers:** executed inline in this session (native mode). Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Turn BetterVanilla+ into a Gradle multi-project: a standalone `core` Fabric mod plus separately installable sub-mods (Elevators, Beacon, Cauldrons, TreeCut, KeepInventory, VillagerTrade), all built by one `./gradlew build` for Minecraft 26.3 / Fabric / JDK 25.

**Architecture:** `core` owns the config service (`config/bettervanilla/config.json`, unchanged file and keys), the single `/gameset` root command, and a branch registry through which modules attach subcommands. Each sub-mod is its own Fabric mod (own `fabric.mod.json`, own mixin config, own entrypoints) that `depends` on `bettervanilla` and only ships its own classes. Registry IDs stay in the `elevators` namespace so existing worlds keep working.

**Tech Stack:** Java 25 (Temurin 25), Gradle 9.7.1 wrapper, Fabric Loom 1.20.1 (unobfuscated), Fabric Loader 0.19.5, Fabric API 0.169.0+26.3 (see `gradle.properties`), Mixin, GitHub Actions.

**Spec:** the request in the session (monorepo, core + sub-mods, `/gameset`, migration from monolithic JAR, CI and release workflow). No separate spec file.

## Global Constraints

- Minecraft target: `26.3`; Java release `25`.
- Registry namespace for elevator blocks/items/creative tab stays `elevators` (IDs `elevators:<variant>_elevator`, tab `elevators:elevators`).
- Config file stays `config/bettervanilla/config.json`; existing keys keep their names (`elevatorRange`, `beaconEnabled`, `cauldronEnabled`, `treecut`, ...).
- Player NBT key `BetterVanillaKeepInventory` stays unchanged.
- `/gameset` command tree stays identical: `player keepinventory on|off <player>`, `villagertrade`, `treecut off|fell|chop`.
- Horizon (`rust/`, `horizon-26.3-*` tags) is not touched by the Gradle build.
- No stable release is created; the release workflow is verified without publishing.

## Review Focus

1. Old monolithic `elevators` JAR loaded together with the new core: must fail fast with a clear message, not crash mid-registration. -> Task 2 (`breaks` in core `fabric.mod.json`).
2. Module loaded without `core`: must be refused by Fabric dependency check. -> Task 2 test (metadata).
3. Config file written by v1.1.0 with extra or missing keys: must still load with defaults. -> Task 1 test.
4. Malformed `config.json` value types: must not overwrite the file. -> existing behaviour, Task 1 test.
5. Two modules registering the same `/gameset` child: must not duplicate. -> Task 3 test.

## Tasks

### Task 1: Core config service with module defaults
**Files:** Create `core/src/main/java/it/bettervanilla/core/BetterVanillaConfig.java`, `core/src/main/resources/config/bettervanilla/defaults.json` (core keys only: none beyond the shared ones). Test: `core/src/test/java/it/bettervanilla/core/ConfigMergeTest.java`.
**Interfaces:** Produces `BetterVanillaConfig.register(String moduleId, JsonObject defaults)`, `number(key,min,max)`, `enabled(key)`, `string(key,fallback)`, `save()`.
- Merge rule: keys present in the file override defaults only if the JSON type matches the default; unknown keys are kept on save.
- Pure merge logic is in `ConfigMerge.merge(JsonObject defaults, JsonObject file) -> JsonObject` so it is unit-testable without Fabric.

### Task 2: Core mod metadata and startup behaviour
**Files:** Create `core/src/main/resources/fabric.mod.json` (id `bettervanilla`, entrypoint `it.bettervanilla.core.BetterVanillaCore`, `breaks: {"elevators": "*"}`), `core/src/main/java/it/bettervanilla/core/BetterVanillaCore.java`.
- Core `onInitialize` loads config, registers `/gameset` root through `GameSetCommands`.

### Task 3: /gameset branch registry
**Files:** Create `core/src/main/java/it/bettervanilla/core/command/GameSetRegistry.java`. Produces `GameSetRegistry.addBranch(String id, Function<..>)` (de-duplicated by id). Root registered once via `CommandRegistrationCallback`.

### Task 4: Elevators module
**Files:** Move `src/main/java/it/elevators/ElevatorsMod.java` -> `modules/elevators/src/main/java/it/bettervanilla/elevators/ElevatorsMod.java`; `ElevatorsClient.java`; `mixin/NaturalSpawnerMixin.java`; resources `assets/elevators/**`, `data/elevators/**`; new `fabric.mod.json` (id `bettervanilla_elevators`, depends `bettervanilla`), `bettervanilla_elevators.mixins.json`.
- Keep `MOD_ID = "elevators"` for registry namespace.

### Task 5: Beacon module
**Files:** `BeaconAppleHandler.java`, `mixin/BeaconBlockEntityAccessor.java`, new `mixin/ItemEntityBeaconMixin.java`, `fabric.mod.json` (`bettervanilla_beacon`).

### Task 6: Cauldrons module
**Files:** `CauldronInteractionHandler.java`, new `mixin/ItemEntityCauldronMixin.java`, `fabric.mod.json` (`bettervanilla_cauldrons`).

### Task 7: TreeCut module
**Files:** `tree/TreeFeller.java`, `tree/TreeCutMode.java`, `client/TreeCutClothConfigScreen.java`, `client/TreeCutVanillaConfigScreen.java`, `client/BetterVanillaModMenuIntegration.java` (id `bettervanilla_treecut`). Registers `/gameset treecut`.

### Task 8: KeepInventory module
**Files:** `command/KeepInventoryAccess.java`, `mixin/PlayerKeepInventoryMixin.java`, `mixin/ServerPlayerKeepInventoryMixin.java`, `fabric.mod.json` (`bettervanilla_keepinventory`). Registers `/gameset player keepinventory`.

### Task 9: VillagerTrade module
**Files:** `command/VillagerTradeMenu.java`, `/gameset villagertrade` branch (`bettervanilla_villagertrade`).

### Task 10: Gradle multi-project, CI and release
**Files:** `settings.gradle`, root `build.gradle`, `gradle.properties` (Loom 1.20.1, version `2.0.0-alpha.1`), per-project `build.gradle`, `.github/workflows/build.yml`, `.github/workflows/release.yml`.
- Verification: `./gradlew build` on JDK 25 produces one core JAR and six module JARs; each module JAR contains no `it/bettervanilla/core` classes.

### Task 11: Documentation
**Files:** `README.md`, `docs/wiki/*` (Italian Home/Installazione/Comandi/Compatibilita/Migrazione), `docs/FEATURE_STATUS.md` (implemented / partial / missing, with dependencies), `project_context/context.md`.

## Verification matrix
- Build: clean-checkout `./gradlew clean build` (JDK 25).
- Config: core alone; core + each module; core + all modules (dev-run or server start if Mojang endpoints are reachable).
- Migration: old v1.1.0 JAR world with elevator blocks opened by new elevators module (requires Minecraft server jar; report if blocked).
