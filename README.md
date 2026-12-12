# BetterVanilla+ — Fabric, Minecraft 26.4

BetterVanilla+ is a modpack-style set of vanilla-style features for Minecraft Java **26.4** on **Fabric** with **JDK 25**. It ships as one JAR; each feature is a module you turn on or off in the config.

📚 Wiki: [Italiano](docs/wiki/Home.md) · [Multilingual](docs/wiki/Languages.md) · Feature status: [docs/FEATURE_STATUS.md](docs/FEATURE_STATUS.md) · Migration: [docs/wiki/Migrazione.md](docs/wiki/Migrazione.md)

## What it is

BetterVanilla+ is one Fabric mod. Every feature is a module inside the same JAR and can be switched on or off in the config file, without installing anything else.

```
core/src/main/java/it/bettervanilla/
  core/                    shared config, /gameset root, feature conditions
  elevators/               elevator blocks (namespace bettervanilla:*)
  beacon/                  golden apple on a level 4 regeneration beacon
  cauldrons/               dirt → mud, concrete powder → concrete in water cauldrons
  treecut/                 sneak-chop trees; /gameset treecut
  keepinventory/           personal keep-inventory; /gameset player keepinventory
  villagertrade/           villager trade editor; /gameset villagertrade
  underwatertorch/         optional glow torch (off by default)
  glisteringmelon/         optional placeable glistering melon block (off by default)
  trainingdummy/           optional training dummy (off by default)
  farmtools/ dyes/ recipes/ sniffer/   further features
rust/                      Horizon package (separate build, not part of Gradle)
jar/                       previously released JARs (kept for reference and migration)
```

## JAR produced by `./gradlew build`

`core/build/libs/BetterVanilla+-<version>-26.4.jar`, Fabric mod id `bettervanilla`. It requires Fabric Loader and Fabric API. ModMenu and Cloth Config are optional and only add the settings screen.

`<version>` is the Gradle `version` in `gradle.properties`.

## Install

**Client and server:** Fabric Loader, Fabric API and the BetterVanilla+ JAR. Install the same JAR on the server and on every client that joins it.

**Single player:** install the JAR in the profile you play with.

Remove any older split BetterVanilla+ JARs (`BetterVanilla+-core-*`, `BetterVanilla+-<module>-*`) from `mods/` before starting. They use the same mod id and will conflict. See [Migration](docs/wiki/Migrazione.md).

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

One file: `config/bettervanilla/config.json`. Each module adds its keys with defaults, and a feature is off when its `...Enabled` key is `false`. Keys you do not use are kept in the file.
A value of the wrong type is ignored and logged. A file that cannot be parsed is left untouched and the defaults are used.

## Build locally

Requires JDK 25.

```bash
./gradlew build                  # builds the JAR and runs the tests
python3 scripts/verify-jars.py   # checks fabric.mod.json, version, feature packages and mixins
./gradlew :core:runClient        # development client
./gradlew :core:runServer        # development server
```

On Windows use `gradlew.bat` instead of `./gradlew`.

## Continuous integration

`.github/workflows/build.yml` runs on every push and pull request: wrapper validation, `clean build` on JDK 25, `scripts/verify-jars.py`, and uploads the JAR as the artifact `BetterVanillaPlus-<sha>-26.4-jars`.

## Release

1. Set `version` in `gradle.properties` and update [docs/FEATURE_STATUS.md](docs/FEATURE_STATUS.md) and the wiki.
2. Tag the commit `vX.Y.Z` and push the tag.
3. `.github/workflows/release.yml` builds from scratch, runs the tests, checks that the JAR carries the tag version, and attaches it to a GitHub Release. Tags with a suffix such as `-alpha.1` are published as pre-releases.

A manual run of the same workflow (`workflow_dispatch`) builds and verifies everything but creates no release unless `dry_run` is set to `false` on a tag ref.

## Feature status

Only features marked as verified in [docs/FEATURE_STATUS.md](docs/FEATURE_STATUS.md) are described as working. Approved features that are not implemented are listed there with their dependencies.

## License

BetterVanilla+: CC0-1.0 (see [LICENSE](LICENSE)). Third-party assets keep their upstream licenses and credits; see [docs/ATTRIBUTION.md](docs/ATTRIBUTION.md).
