# 安装

语言: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## 要求

- Minecraft Java **26.4**。
- Fabric Loader **0.20.1** 或更高版本。
- Fabric API **0.169.3+26.4**。
- Java **25**。

## 安装哪个 JAR

BetterVanilla+ 只有一个 JAR：`BetterVanilla+-<版本>-26.4.jar`，所有功能都包含在其中。可以在 `config/bettervanilla/config.json` 中或使用 `/gameset` 命令开启或关闭每个功能。

| 功能 | 内容 | 默认 |
|---|---|---|
| elevators | 升降机 | 开启 |
| beacon | 信标上的金苹果效果 | 开启 |
| cauldrons | 炼药锅 | 开启 |
| treecut | 砍树 | 开启 |
| keepinventory | 个人死亡保留物品 | 开启 |
| villagertrade | 村民交易编辑器 | 开启 |
| underwatertorch | 水下发光火把 | 关闭 |
| glisteringmelon | 闪耀西瓜块 | 关闭 |
| trainingdummy | 训练假人 | 关闭 |
| sniffer | 嗅探兽挖掘战利品 | 关闭 |
| dyes | 额外染料 | 关闭 |
| farmtools | 木镰刀 | 关闭 |
| recipes | 原版青色和橙色染料配方，可替换 | 关闭 |

## 安装步骤

1. 为 Minecraft 26.4 安装 Fabric Loader。
2. 将 Fabric API 和 `BetterVanilla+-<版本>-26.4.jar` 复制到 `mods` 文件夹。
3. 删除任何 1.1.0 JAR 或旧的拆分版 BetterVanilla+ JAR。参见[迁移](zh-Migration.md)。
4. 使用 Fabric 配置启动 Minecraft，并开启需要的功能。

## 服务器与客户端

服务器和每个连接的客户端都安装同一个 JAR。命令和设置在服务器上运行；升降机粒子效果是客户端效果。

## 从源码构建

使用 JDK 25 运行 `./gradlew build`（Windows 上为 `gradlew.bat build`）。JAR 位于 `core/build/libs/`。自动构建可在仓库的 **Actions** 标签页获取。

---

## 目录

- [首页](zh-Home.md)
- [安装](zh-Installation.md)
- [升降机](Ascensori.md)
- [配方](Ricette.md)
- [炼药锅](Calderoni.md)
- [信标奖励](Beacon.md)
- [命令](zh-Commands.md)
- [迁移](zh-Migration.md)
- [1.1.0 版本](Versione-1.1.0.md)
- [兼容性](zh-Compatibility.md)
- [常见问题](zh-FAQ.md)

[仓库](https://github.com/GoldenRose01/BetterVanilla-) | [报告问题](https://github.com/GoldenRose01/BetterVanilla-/issues)
