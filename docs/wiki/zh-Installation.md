# 安装

语言：[Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## 要求

- Minecraft Java **26.4**。
- Fabric Loader **0.20.1** 或更高版本。
- Fabric API **0.169.3+26.4**。
- Java **25**。

## 需要安装哪些 JAR

始终安装**核心**，然后只添加需要的子模组。子模组之间互不依赖。

| JAR | 内容 | 是否必需 |
|---|---|---|
| `BetterVanilla+-core-<版本>-26.4.jar` | 配置和 `/gameset` | 是 |
| `BetterVanilla+-elevators-<版本>-26.4.jar` | 电梯 | 否 |
| `BetterVanilla+-beacon-<版本>-26.4.jar` | 信标上的金苹果 | 否 |
| `BetterVanilla+-cauldrons-<版本>-26.4.jar` | 炼药锅 | 否 |
| `BetterVanilla+-treecut-<版本>-26.4.jar` | 砍伐树木 | 否 |
| `BetterVanilla+-keepinventory-<版本>-26.4.jar` | 个人保留物品栏 | 否 |
| `BetterVanilla+-villagertrade-<版本>-26.4.jar` | 村民交易编辑器 | 否 |
| `BetterVanilla+-underwatertorch-<版本>-26.4.jar` | 水下发光火把（可选，默认关闭） | 否 |
| `BetterVanilla+-glisteringmelon-<版本>-26.4.jar` | 闪光西瓜方块（可选，默认关闭） | 否 |
| `BetterVanilla+-trainingdummy-<版本>-26.4.jar` | 训练假人（可选，默认关闭） | 否 |
| `BetterVanilla+-sniffer-<版本>-26.4.jar` | Sniffer 挖掘战利品（可选，默认关闭） | 否 |
| `BetterVanilla+-dyes-<版本>-26.4.jar` | 额外染料（可选，默认关闭） | 否 |
| `BetterVanilla+-farmtools-<版本>-26.4.jar` | 木镰刀（可选，默认关闭） | 否 |
| `BetterVanilla+-recipes-<版本>-26.4.jar` | 原版青色/橙色染料配方（可选，默认关闭） | 否 |

每个子模组都需要核心。

## 安装步骤

1. 为 Minecraft 26.4 安装 Fabric Loader。
2. 将 Fabric API、核心和你选择的子模组复制到 `mods` 文件夹。
3. 删除任何 1.1.0 的 JAR。核心无法与它同时启动。请参阅[迁移指南](zh-Migration.md)。
4. 使用 Fabric 配置文件启动 Minecraft。

## 服务器与客户端

在服务器和每个连接的客户端上安装相同的子模组。缺少某个子模组时，其方块会显示为未知方块。命令和设置在服务器端执行；电梯粒子是电梯子模组的客户端效果。

## 从源码构建

使用 JDK 25 运行 `./gradlew build`（Windows 上为 `gradlew.bat build`）。所有模块的 JAR 位于 `*/build/libs/`。自动构建可在仓库的 **Actions** 标签页下载。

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
