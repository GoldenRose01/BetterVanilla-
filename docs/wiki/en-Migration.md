# Migration from the 1.1.0 JAR to the core and sub-mods

Languages: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 is no longer one JAR. The **core** starts on its own and holds the configuration and `/gameset`. Each feature is a **sub-mod** that requires the core.

## What stays the same for worlds

- **Block and item IDs.** Elevators keep the `elevators:<variant>_elevator` IDs and the `elevators:elevators` creative tab. A world saved with the 1.1.0 JAR opens with the new elevators sub-mod.
- **Configuration.** The file remains `config/bettervanilla/config.json` with the same keys. Keys of sub-mods you do not install are kept.
- **Personal KeepInventory.** The player data key `BetterVanillaKeepInventory` is unchanged.
- **Commands.** `/gameset player keepinventory`, `/gameset villagertrade` and `/gameset treecut` work as before.

## Do not mix the JARs

The core declares `breaks: elevators`. If `mods` contains both the 1.1.0 JAR and the core, Fabric does not start the game and shows an incompatibility message. Remove the 1.1.0 JAR before installing the core.

## Procedure

1. Close the game or server and back up the world folder and `config/`.
2. Remove `BetterVanilla+-1.1.0-26.3.jar` (or the 26.4 snapshot JAR) from `mods/`.
3. Install Fabric API and the **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.3.jar`).
4. Install the sub-mods the world needs. **To open a world that contains elevator blocks, install the `elevators` sub-mod**; without it those blocks are missing.
5. In the same way, a world with glow torches, glistering melons or training dummies needs the matching sub-mod, once it is enabled.
6. Start the game and check the log for registry errors.

## Client and server

The server and every client must have the same sub-mods. A client without the elevators sub-mod sees elevators as unknown blocks.

## Verification

The world-update test is described in `docs/FEATURE_STATUS.md`. Do not treat the upgrade as supported until it has been run on a copy of a real world.
