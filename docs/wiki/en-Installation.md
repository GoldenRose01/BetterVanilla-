# Installation

Languages: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requirements

- Minecraft Java **26.3**.
- Fabric Loader **0.19.5** or later.
- Fabric API **0.169.0+26.3**.
- Java **25**.

## Which JARs to install

Always install the **core**, then add only the sub-mods you need. Sub-mods do not depend on each other.

| JAR | Contents | Required |
|---|---|---|
| `BetterVanilla+-core-<version>-26.3.jar` | configuration and `/gameset` | yes |
| `BetterVanilla+-elevators-<version>-26.3.jar` | elevators | no |
| `BetterVanilla+-beacon-<version>-26.3.jar` | golden apple on beacons | no |
| `BetterVanilla+-cauldrons-<version>-26.3.jar` | cauldrons | no |
| `BetterVanilla+-treecut-<version>-26.3.jar` | tree cutting | no |
| `BetterVanilla+-keepinventory-<version>-26.3.jar` | personal keep-inventory | no |
| `BetterVanilla+-villagertrade-<version>-26.3.jar` | villager trade editor | no |
| `BetterVanilla+-underwatertorch-<version>-26.3.jar` | underwater glow torch (optional, off) | no |
| `BetterVanilla+-glisteringmelon-<version>-26.3.jar` | glistering melon block (optional, off) | no |
| `BetterVanilla+-trainingdummy-<version>-26.3.jar` | training dummy (optional, off) | no |
| `BetterVanilla+-sniffer-<version>-26.3.jar` | Sniffer digging loot (optional, off) | no |
| `BetterVanilla+-dyes-<version>-26.3.jar` | extra dyes (optional, off) | no |
| `BetterVanilla+-farmtools-<version>-26.3.jar` | wooden sickle (optional, off) | no |
| `BetterVanilla+-recipes-<version>-26.3.jar` | vanilla cyan/orange dye recipes, replaceable (optional, off) | no |

Every sub-mod requires the core.

## Install

1. Install Fabric Loader for Minecraft 26.3.
2. Copy Fabric API, the core and your chosen sub-mods into `mods`.
3. Remove any 1.1.0 JAR. The core does not start alongside it. See [Migration](en-Migration.md).
4. Start Minecraft with the Fabric profile.

## Server and client

Install the same sub-mods on the server and on every client that connects. A block from a missing sub-mod appears as an unknown block. Commands and settings run on the server; elevator particles are a client effect of the elevators sub-mod.

## Build from source

With JDK 25, run `./gradlew build` (on Windows, `gradlew.bat build`). The JARs of all modules are in `*/build/libs/`. Automated builds are available from the repository's **Actions** tab.

---

## Contents

- [Home](en-Home.md)
- [Installation](en-Installation.md)
- [Elevators](en-Elevators.md)
- [Recipes](en-Recipes.md)
- [Cauldrons](en-Cauldrons.md)
- [Beacon bonus](en-Beacon.md)
- [Commands](en-Commands.md)
- [Migration](en-Migration.md)
- [Release 1.1.0](en-Release-1.1.0.md)
- [Compatibility](en-Compatibility.md)
- [Frequently asked questions](en-FAQ.md)

[Repository](https://github.com/GoldenRose01/BetterVanilla-) | [Report an issue](https://github.com/GoldenRose01/BetterVanilla-/issues)
