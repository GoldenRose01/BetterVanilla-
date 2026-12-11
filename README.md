# BetterVanilla+ Fabric 26.3

BetterVanilla+ is a modular Fabric project for Minecraft Java 26.3 and Java 25. Install the core plus only the feature JARs you want. One Gradle build creates every JAR.

## Modules

| JAR / mod ID | Includes | Depends on |
|---|---|---|
| `bettervanilla` | Shared configuration and `/gameset` root | Fabric API |
| `elevators` | Elevator blocks and client particles | Core |
| `bettervanilla_beacon` | Golden Apple beacon bonus | Core |
| `bettervanilla_cauldrons` | Water cauldron item conversions | Core |
| `bettervanilla_treecut` | TreeCut and its Mod Menu settings | Core |
| `bettervanilla_keepinventory` | Per-player inventory and XP persistence | Core |
| `bettervanilla_villagertrades` | Villager trade editor | Core |

Every module declares its own entrypoint, mixin configuration (where needed), resources, and explicit core dependency. The core starts by itself. Elevator registry IDs retain the published `elevators:*` namespace.

## Install and update

Install Fabric Loader, Fabric API, Java 25, `bettervanilla-1.1.0-mc26.3.jar`, and the selected module JARs in `mods/`. Install the elevator module on both client and server when the world uses elevators; server-only features can run on a dedicated server. Client-side elevator particles and TreeCut settings are registered only by their relevant modules.

When replacing the former monolithic `elevators` JAR, stop the game and back up the world and `config/bettervanilla/` first. Remove the old JAR; do not load it beside the new `elevators` module because both use Fabric mod ID `elevators`. For worlds containing elevator blocks, install the core and elevator module before opening the world. Install `bettervanilla_keepinventory` to keep the player-data key `BetterVanillaKeepInventory` active. The config file remains `config/bettervanilla/config.json`.

Registry and persisted-data IDs have been preserved in source, but a real old-world upgrade has not yet been run. Keep the backup until that upgrade has been verified in game.

## `/gameset`

The core registers `/gameset` once; installed modules contribute their subcommands:

- TreeCut: `/gameset treecut <off|fell|chop>`
- Personal keep-inventory: `/gameset player keepinventory <on|off> <player>`
- Villager trade editor: `/gameset villagertrade`

Commands require the existing gamemaster permission. Module options remain in `config/bettervanilla/config.json`; review `docs/wiki/Comandi.md` and `docs/wiki/Compatibilita.md` before changing a world.

## Build and verification

Use the Gradle Wrapper with JDK 25:

```powershell
./gradlew clean buildAllMods
```

JARs are written to `modules/<module>/build/libs/` with module ID, project version, and Minecraft target in the filename. GitHub Actions builds all modules on pushes and pull requests, then uploads the JARs as a workflow artifact. A separate `v*` tag workflow builds from a clean checkout and attaches the modules to a GitHub Release.

The `horizon-26.3` branch and its Horizon build/release path remain separate from this Fabric Gradle build.

## Feature status

See [the migration inventory](docs/MIGRATION-26.3.md) for what is present, what was split into modules, requested features that are still absent, and the checks that remain before world-upgrade claims can be made.
