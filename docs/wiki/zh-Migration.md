# 从 1.1.0 JAR 迁移到核心与子模组

语言：[Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 不再是单个 JAR。**核心**可独立启动，包含配置和 `/gameset`。每个功能是一个需要核心的**子模组**。

## 对存档没有影响的部分

- **方块和物品 ID 不变。** 电梯保留 `elevators:<变体>_elevator` 的 ID 和 `elevators:elevators` 创造模式标签。用 1.1.0 JAR 保存的存档可以用新的 elevators 子模组打开。
- **配置不变。** 文件仍为 `config/bettervanilla/config.json`，键名相同。未安装子模组的键会被保留。
- **个人 KeepInventory 不变。** 玩家数据键 `BetterVanillaKeepInventory` 保持不变。
- **命令不变。** `/gameset player keepinventory`、`/gameset villagertrade` 和 `/gameset treecut` 的用法与之前相同。

## 不要混用 JAR

核心声明了 `breaks: elevators`。如果 `mods` 中同时有 1.1.0 JAR 和核心，Fabric 将不会启动游戏并显示不兼容提示。安装核心前请先删除 1.1.0 JAR。

## 步骤

1. 关闭游戏或服务器，备份存档文件夹和 `config/`。
2. 从 `mods/` 中删除 `BetterVanilla+-1.1.0-26.3.jar`（或 26.4 快照版 JAR）。
3. 安装 Fabric API 和**核心**（`BetterVanilla+-core-2.0.0-alpha.1-26.3.jar`）。
4. 安装存档需要的子模组。**要打开包含电梯方块的存档，请安装 `elevators` 子模组**；否则这些方块会缺失。
5. 同样地，包含火把、闪光西瓜或训练假人的存档（启用后）需要对应的子模组。
6. 启动游戏，并检查日志中是否有注册表错误。

## 客户端与服务器

服务器和每个客户端必须安装相同的子模组。没有电梯子模组的客户端会将电梯显示为未知方块。

## 验证

存档更新测试见 `docs/FEATURE_STATUS.md`。在真实存档的副本上完成测试之前，不要认为升级已得到支持。
