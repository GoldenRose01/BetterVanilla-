# BetterVanilla+ — Fabric, Minecraft 26.4

BetterVanilla+ is a set of vanilla-style features for Minecraft Java **26.4** on **Fabric** with **JDK 25**.
It is a monorepo: one shared **core** mod plus separately installable **sub-mods**. Install the core and only the sub-mods you want.

📚 Wiki: [Italiano](docs/wiki/Home.md) · [Multilingual](docs/wiki/Languages.md) · Feature status: [docs/FEATURE_STATUS.md](docs/FEATURE_STATUS.md) · Migration: [docs/wiki/Migrazione.md](docs/wiki/Migrazione.md)

## Architecture

```
core/                      BetterVanilla+ core (starts alone, no gameplay)
  config service           one file: config/bettervanilla/config.json
  /gameset root            single command root; modules attach their branch
  feature conditions       bettervanilla:feature_enabled for recipes and loot
modules/elevators/         elevator blocks (namespace elevators:*)
modules/beacon/            golden apple on a level 4 regeneration beacon
modules/cauldrons/         dirt → mud, concrete powder → concrete in water cauldrons
modules/treecut/           sneak-chop trees; /gameset treecut
modules/keepinventory/     personal keep-inventory; /gameset player keepinventory
modules/villagertrade/     villager trade editor; /gameset villagertrade
modules/underwatertorch/   optional glow torch (off by default)
modules/glisteringmelon/   optional placeable glistering melon block (off by default)
modules/trainingdummy/     optional training dummy (off by default)
rust/                      Horizon package (separate build, not part of Gradle)
jar/                       previously released JARs (kept for reference and migration)
```

Every sub-mod has its own `fabric.mod.json`, mixin config and entrypoints, and declares `"depends": {"bettervanilla": ">=<version>"}`.
A sub-mod JAR contains only its own classes. Shared code lives only in the core.

## JARs produced by `./gradlew build`

| JAR | Fabric mod id | Requires |
|---|---|---|
| `BetterVanilla+-core-<version>-26.4.jar` | `bettervanilla` | Fabric Loader, Fabric API |
| `BetterVanilla+-elevators-<version>-26.4.jar` | `bettervanilla_elevators` | core |
| `BetterVanilla+-beacon-<version>-26.4.jar` | `bettervanilla_beacon` | core |
| `BetterVanilla+-cauldrons-<version>-26.4.jar` | `bettervanilla_cauldrons` | core |
| `BetterVanilla+-treecut-<version>-26.4.jar` | `bettervanilla_treecut` | core (ModMenu and Cloth Config optional, for the settings screen) |
| `BetterVanilla+-keepinventory-<version>-26.4.jar` | `bettervanilla_keepinventory` | core |
| `BetterVanilla+-villagertrade-<version>-26.4.jar` | `bettervanilla_villagertrade` | core |
| `BetterVanilla+-underwatertorch-<version>-26.4.jar` | `bettervanilla_underwatertorch` | core |
| `BetterVanilla+-glisteringmelon-<version>-26.4.jar` | `bettervanilla_glisteringmelon` | core |
| `BetterVanilla+-trainingdummy-<version>-26.4.jar` | `bettervanilla_trainingdummy` | core |

`<version>` is the Gradle `version` in `gradle.properties`. The sub-mods declare no dependency on each other.

## Install

**Client and server:** Fabric Loader, Fabric API, the core JAR, and the sub-mod JARs you want. Install the same set on the server and on every client that joins it. The core alone is enough to start the game.

**Single player:** install the same JARs in the profile you play with. The integrated server uses that installation.

Do not put the old monolithic `BetterVanilla+-1.1.0-*.jar` in `mods/` together with the core. Fabric refuses to start (the core declares `breaks: elevators`). See [Migration](docs/wiki/Migrazione.md).

## Commands

All `/gameset` commands require operator permission (`COMMANDS_GAMEMASTER`).

| Command | Module | Effect |
|---|---|---|
| `/gameset player keepinventory on\|off <player>` | keepinventory | personal keep-inventory |
| `/gameset villagertrade` | villagertrade | trade editor for the nearest villager within 16 blocks |
| `/gameset treecut off\|fell\|chop` | treecut | tree-cutting mode |
| `/gameset glow_torch [on\|off]` | underwatertorch | optional, default off |
| `/gameset glistering_melon_block [on\|off]` | glisteringmelon | optional, default off |
| `/gameset training_dummy [on\|off]` | trainingdummy | optional, default off |

Switches for optional features that change recipes or loot tables need `/reload` (or a restart) before they take effect in recipes. Other settings in `config/bettervanilla/config.json` are read when they are used; `/gameset` changes are saved to the file immediately.

## Configuration

One file: `config/bettervanilla/config.json`. Each installed module adds its keys with defaults. Keys of modules that are not installed are kept, so removing a sub-mod does not delete its settings.
A value of the wrong type is ignored and logged. A file that cannot be parsed is left untouched and the defaults are used.

## Build locally

Requires JDK 25.

```bash
./gradlew build          # builds every JAR and runs the core tests
python3 scripts/verify-jars.py   # checks fabric.mod.json, versions and class separation
./gradlew :modules:elevators:runClient   # development client for one module
./gradlew :core:runServer                # development server for the core
```

On Windows use `gradlew.bat` instead of `./gradlew`.

## Continuous integration

`.github/workflows/build.yml` runs on every push and pull request: wrapper validation, `clean build` on JDK 25, `scripts/verify-jars.py`, and uploads all JARs as one artifact named `BetterVanillaPlus-<sha>-26.4-jars`.

## Release

1. Set `version` in `gradle.properties` and update [docs/FEATURE_STATUS.md](docs/FEATURE_STATUS.md) and the wiki.
2. Tag the commit `vX.Y.Z` and push the tag.
3. `.github/workflows/release.yml` builds from scratch, runs the tests, checks that every JAR carries the tag version, and attaches all JARs to a GitHub Release. Tags with a suffix such as `-alpha.1` are published as pre-releases.

A manual run of the same workflow (`workflow_dispatch`) builds and verifies everything but creates no release unless `dry_run` is set to `false` on a tag ref.

## Feature status

Only features marked as verified in [docs/FEATURE_STATUS.md](docs/FEATURE_STATUS.md) are described as working. Approved features that are not implemented are listed there with their dependencies.

## License

Core and sub-mods: CC0-1.0 (see [LICENSE](LICENSE)). Third-party assets keep their upstream licenses and credits; see [docs/ATTRIBUTION.md](docs/ATTRIBUTION.md).
