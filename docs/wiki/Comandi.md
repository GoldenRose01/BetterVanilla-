# Comandi

`/gameset` is registered once by the core. Feature commands appear only when their module is installed. Commands require the Minecraft gamemaster permission.

## TreeCut (`bettervanilla_treecut`)

```text
/gameset treecut <off|fell|chop>
```

Changes the saved TreeCut mode. Sneak while using an eligible axe to activate TreeCut; the mode determines whether the tree falls or is chopped.

## Personal KeepInventory (`bettervanilla_keepinventory`)

```text
/gameset player keepinventory on <player>
/gameset player keepinventory off <player>
```

Toggles inventory and experience retention at death for an online player. The setting is stored with player data.

## Villager trade editor (`bettervanilla_villagertrades`)

```text
/gameset villagertrade
```

Opens the editor for the nearest villager within 16 blocks. It can create, edit, or remove offers, including both costs, output, and maximum uses. The player must remain near the villager while the menu is open.

See [Installazione](Installazione.md) for the module list and [Inventario migrazione 26.3](../MIGRATION-26.3.md) for current verification status.
