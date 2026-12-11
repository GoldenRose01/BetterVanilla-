# 命令

语言：[Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

所有 `/gameset` 命令都需要 `COMMANDS_GAMEMASTER` 权限。核心只注册一个 `/gameset` 根命令；每个已安装的子模组添加自己的分支，因此只会出现已安装子模组的命令。

## 个人 KeepInventory（`keepinventory`）

```text
/gameset player keepinventory on <玩家>
/gameset player keepinventory off <玩家>
```

设置指定玩家死亡时是否保留物品栏和经验。该设置是个人的，独立于 `keepInventory` 游戏规则，并随玩家数据保存。玩家必须在线。

## 村民交易编辑器（`villagertrade`）

```text
/gameset villagertrade
```

打开水平约 16 格范围内最近村民的编辑器。可以创建、编辑和删除交易，设置成本物品及数量、可选的第二成本、结果物品和最大使用次数。拿起一个物品并点击对应的格子：菜单会复制该物品的类型，而不会消耗你手中的物品。

## 砍伐树木（`treecut`）

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

设置潜行时用斧头砍树的模式：`off`（原版破坏）、`fell`（每次砍一根原木，树倒下）或 `chop`（整棵树）。模式保存在 `config/bettervanilla/config.json` 中。

## 可选功能（`underwatertorch`、`glisteringmelon`、`trainingdummy`）

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

不带参数时显示当前状态。使用 `on` 或 `off` 时切换开关。配方也会随之变化：之后执行 `/reload`（或重启服务器）。所有可选功能默认关闭。


## Sniffer 挖掘战利品（`sniffer`）

```text
/gameset sniffer_loot [on|off]
```

开启后，在沙漠或寒冷群系挖掘的 Sniffer 会找到该群系的战利品。默认 `off`。修改后执行 `/reload`。


## 额外染料（`dyes`）和木镰刀（`farmtools`）

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

解锁四种染料（琥珀、水、靛蓝、栗红）和木镰刀的配方。默认 `off`。修改后执行 `/reload`。

开关开启时，主手的镰刀可以让副手的镰刀攻击目标（右键实体，冷却 12 tick）。木镰刀：攻击伤害 +1，攻击速度 -2.4。

## 原版染料配方（`recipes`）

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

隐藏原版的青色染料（来自 Pitcher Plant）和橙色染料（来自 Torchflower）配方，避免与额外染料冲突。默认 `off`。更改后运行 `/reload`。

---

## 目录

- [首页](zh-Home.md)
- [安装](zh-Installation.md)
- [电梯](zh-Elevators.md)
- [配方](zh-Recipes.md)
- [炼药锅](zh-Cauldrons.md)
- [信标](zh-Beacon.md)
- [命令](zh-Commands.md)
- [迁移](zh-Migration.md)
- [1.1.0 版本](zh-Release-1.1.0.md)
- [兼容性](zh-Compatibility.md)
- [常见问题](zh-FAQ.md)

[仓库](https://github.com/GoldenRose01/BetterVanilla-) | [报告问题](https://github.com/GoldenRose01/BetterVanilla-/issues)
