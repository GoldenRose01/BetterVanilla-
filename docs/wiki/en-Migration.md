# Migration from the 1.1.0 JAR to 2.0

Languages: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 is one JAR again. All features are inside it, and each one is switched on or off in the configuration.

## What stays the same for worlds

- **Block and item IDs.** Elevators keep the `elevators:<variant>_elevator` IDs and the `elevators:elevators` creative tab. A world saved with the 1.1.0 JAR opens with the 2.0 JAR.
- **Configuration.** The file remains `config/bettervanilla/config.json` with the same keys.
- **Personal KeepInventory.** The player data key `BetterVanillaKeepInventory` is unchanged.
- **Commands.** `/gameset player keepinventory`, `/gameset villagertrade` and `/gameset treecut` work as before.

## Do not mix JARs

Keep only one BetterVanilla+ JAR in `mods`. Remove the 1.1.0 JAR, and also any split 2.0 release JAR (`BetterVanilla+-core-*` or `BetterVanilla+-<feature>-*`). They use the same mod ID, and Fabric will not start with both.

## Procedure

1. Close the game or server and back up the world folder and `config/`.
2. Remove the 1.1.0 JAR and any split 2.0 JARs from `mods/`.
3. Install Fabric API and `BetterVanilla+-2.0.0-rc.4-26.4.jar`.
4. Do not turn off the elevators feature for a world that already contains elevator blocks, or those blocks may be missing. Do the same for glow torches, glistering melons and training dummies, and enable them before opening a world that uses them.
5. Start the game and check the log for registry errors.

## Client and server

The server and every client must run the same JAR with the same feature settings. A client that has a feature switched off may show its blocks as unknown.

## Verification

The world-update test is described in `docs/FEATURE_STATUS.md`. Do not treat the upgrade as supported until it has been run on a copy of a real world.
