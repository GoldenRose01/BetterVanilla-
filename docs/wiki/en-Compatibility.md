# Compatibility

Languages: [Italiano](Compatibilita.md) | [English](en-Compatibility.md) | [Español](es-Compatibility.md) | [简体中文](zh-Compatibility.md) | [हिन्दी](hi-Compatibility.md) | [العربية](ar-Compatibility.md) | [Português](pt-Compatibility.md) | [বাংলা](bn-Compatibility.md) | [Русский](ru-Compatibility.md) | [اردو](ur-Compatibility.md)

| Component | Requirement |
|---|---|
| Minecraft Java | 26.4 |
| Mod loader | Fabric Loader 0.20.1 or later |
| API | Fabric API 0.169.3+26.4 |
| Java | 25 |
| Multiplayer | the same sub-mods on server and clients |

Version 2.0 is built for Minecraft 26.4 only. The 1.1.0 builds for 26.4 and 26.4 Snapshot 7 are not rebuilt for 2.0.

The core declares `breaks: elevators`: Fabric refuses to start if the monolithic 1.1.0 JAR is installed next to the core, and shows an incompatibility message.

Elevator textures and models use dedicated resources: vanilla resource-pack replacements do not automatically affect elevators. Explicit overrides can be placed under `assets/elevators/`.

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
