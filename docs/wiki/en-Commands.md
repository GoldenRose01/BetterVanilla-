# Commands

Languages: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

All `/gameset` commands require the `COMMANDS_GAMEMASTER` permission. The core registers a single `/gameset` root; each installed sub-mod adds its own branch, so only the commands of installed sub-mods appear.

## Personal KeepInventory (`keepinventory`)

```text
/gameset player keepinventory on <player>
/gameset player keepinventory off <player>
```

Keeps or drops the inventory and experience of the given player on death. The setting is personal, independent of the `keepInventory` gamerule, and saved with player data. The player must be online.

## Villager trade editor (`villagertrade`)

```text
/gameset villagertrade
```

Opens the editor for the nearest villager within about 16 blocks horizontally. Create, edit or delete offers, setting the cost item and quantity, an optional second cost, the result, and the maximum number of uses. Pick up an item and click its slot: the menu copies the type without consuming the held item.

## Tree cutting (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

Sets the mode for sneaking with an axe: `off` (vanilla breaking), `fell` (one log at a time, the tree falls) or `chop` (the whole tree). The mode is saved in `config/bettervanilla/config.json`.

## Optional features (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

Without an argument, shows the current state. With `on` or `off`, changes the switch. Recipes change too: run `/reload` (or restart the server) afterwards. All optional features are off by default.


## Sniffer digging loot (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

When on, a Sniffer digging in deserts or cold biomes finds the loot of that biome. Default `off`. Run `/reload` after changing it.


## Extra dyes (`dyes`) and wooden sickle (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

Unlock the recipes of the four dyes (amber, aqua, indigo, crimson) and of the wooden sickle. Default `off`. Run `/reload` after changing them.

With the switch on, a sickle in the main hand lets the sickle in the off hand attack a target (right-click an entity, 12-tick cooldown). The wooden sickle has attack damage +1 and attack speed -2.4.

## Vanilla dye recipes (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

Hides the vanilla recipes for cyan dye (from pitcher plant) and orange dye (from torchflower) so they do not compete with the extra dyes. Default `off`. Run `/reload` after changing them.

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
