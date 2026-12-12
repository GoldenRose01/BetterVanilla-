# Installation

Languages: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requirements

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** or later.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## Which JAR to install

BetterVanilla+ is one JAR: `BetterVanilla+-<version>-26.4.jar`. All features are inside it. Turn each feature on or off in `config/bettervanilla/config.json` or with `/gameset`.

| Feature | Contents | Default |
|---|---|---|
| elevators | elevators | on |
| beacon | golden apple on beacons | on |
| cauldrons | cauldrons | on |
| treecut | tree cutting | on |
| keepinventory | personal keep-inventory | on |
| villagertrade | villager trade editor | on |
| underwatertorch | underwater glow torch | off |
| glisteringmelon | glistering melon block | off |
| trainingdummy | training dummy | off |
| sniffer | Sniffer digging loot | off |
| dyes | extra dyes | off |
| farmtools | wooden sickle | off |
| recipes | vanilla cyan and orange dye recipes, replaceable | off |

## Install

1. Install Fabric Loader for Minecraft 26.4.
2. Copy Fabric API and `BetterVanilla+-<version>-26.4.jar` into `mods`.
3. Remove any 1.1.0 JAR or older split BetterVanilla+ JAR. See [Migration](en-Migration.md).
4. Start Minecraft with the Fabric profile and turn on the features you want.

## Server and client

Install the same JAR on the server and on every client that connects. Commands and settings run on the server; elevator particles are a client effect.

## Build from source

With JDK 25, run `./gradlew build` (on Windows, `gradlew.bat build`). The JAR is in `core/build/libs/`. Automated builds are available from the repository's **Actions** tab.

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
