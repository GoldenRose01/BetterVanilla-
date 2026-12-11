# 兼容性

语言：[Italiano](Compatibilita.md) | [English](en-Compatibility.md) | [Español](es-Compatibility.md) | [简体中文](zh-Compatibility.md) | [हिन्दी](hi-Compatibility.md) | [العربية](ar-Compatibility.md) | [Português](pt-Compatibility.md) | [বাংলা](bn-Compatibility.md) | [Русский](ru-Compatibility.md) | [اردو](ur-Compatibility.md)

| 组件 | 要求 |
|---|---|
| Minecraft Java | 26.3 |
| Mod loader | Fabric Loader 0.19.5 或更高版本 |
| API | Fabric API 0.169.0+26.3 |
| Java | 25 |
| 多人游戏 | 服务器和客户端安装相同的子模组 |

2.0 版本仅为 Minecraft 26.3 构建。1.1.0 针对 26.3 和 26.4 Snapshot 7 的版本不会为 2.0 重新构建。

核心声明了 `breaks: elevators`：如果单体的 1.1.0 JAR 与核心一同安装，Fabric 会拒绝启动并显示不兼容提示。

电梯的材质和模型使用专属资源：原版资源包的替换不会自动影响电梯。如需显式覆盖，请放在 `assets/elevators/` 下。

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
