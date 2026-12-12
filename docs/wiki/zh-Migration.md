# 从 1.1.0 JAR 迁移到 2.0

语言: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 再次只使用一个 JAR。所有功能都包含在其中，并可在配置中分别开启或关闭。

## 对存档保持不变的内容

- **方块和物品 ID。** 升降机保留 `elevators:<变体>_elevator` ID 和 `elevators:elevators` 创造模式物品栏。用 1.1.0 JAR 保存的存档可以用 2.0 JAR 打开。
- **配置。** 文件仍为 `config/bettervanilla/config.json`，键名不变。
- **个人 KeepInventory。** 玩家数据键 `BetterVanillaKeepInventory` 不变。
- **命令。** `/gameset player keepinventory`、`/gameset villagertrade` 和 `/gameset treecut` 与以前一样工作。

## 不要混用 JAR

`mods` 中只保留一个 BetterVanilla+ JAR。删除 1.1.0 JAR，以及所有拆分版 2.0 JAR（`BetterVanilla+-core-*` 或 `BetterVanilla+-<功能>-*`）。它们使用相同的模组 ID，两者同时存在时 Fabric 无法启动。

## 步骤

1. 关闭游戏或服务器，备份存档文件夹和 `config/`。
2. 从 `mods/` 删除 1.1.0 JAR 和所有拆分版 2.0 JAR。
3. 安装 Fabric API 和 `BetterVanilla+-2.0.0-rc.4-26.4.jar`。
4. 对于已有升降机方块的存档，不要关闭升降机功能，否则这些方块可能消失。发光火把、闪耀西瓜和训练假人同理：打开使用它们的存档前请先开启对应功能。
5. 启动游戏，并检查日志中是否有注册错误。

## 客户端与服务器

服务器和每个客户端必须使用同一个 JAR，并保持相同的功能设置。功能关闭的客户端可能会将其方块显示为未知方块。

## 验证

世界更新测试见 `docs/FEATURE_STATUS.md`。在真实存档的副本上运行测试之前，不要将此次升级视为已支持。
