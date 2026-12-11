# Compatibilidad

Idiomas: [Italiano](Compatibilita.md) | [English](en-Compatibility.md) | [Español](es-Compatibility.md) | [简体中文](zh-Compatibility.md) | [हिन्दी](hi-Compatibility.md) | [العربية](ar-Compatibility.md) | [Português](pt-Compatibility.md) | [বাংলা](bn-Compatibility.md) | [Русский](ru-Compatibility.md) | [اردو](ur-Compatibility.md)

| Componente | Requisito |
|---|---|
| Minecraft Java | 26.3 |
| Mod loader | Fabric Loader 0.19.5 o posterior |
| API | Fabric API 0.169.0+26.3 |
| Java | 25 |
| Multijugador | los mismos sub-mods en servidor y clientes |

La versión 2.0 está compilada solo para Minecraft 26.3. Las compilaciones 1.1.0 para 26.3 y 26.4 Snapshot 7 no se recompilan para la 2.0.

El núcleo declara `breaks: elevators`: si el JAR monolítico 1.1.0 está instalado junto al núcleo, Fabric se niega a arrancar y muestra un mensaje de incompatibilidad.

Las texturas y modelos de los ascensores usan recursos propios: las sustituciones vanilla del paquete de recursos no les afectan automáticamente. Las sobrescrituras explícitas van en `assets/elevators/`.

---

## Contenido

- [Inicio](es-Home.md)
- [Instalación](es-Installation.md)
- [Ascensores](es-Elevators.md)
- [Recetas](es-Recipes.md)
- [Calderos](es-Cauldrons.md)
- [Beacon](es-Beacon.md)
- [Comandos](es-Commands.md)
- [Migración](es-Migration.md)
- [Versión 1.1.0](es-Release-1.1.0.md)
- [Compatibilidad](es-Compatibility.md)
- [Preguntas frecuentes](es-FAQ.md)

[Repositorio](https://github.com/GoldenRose01/BetterVanilla-) | [Notificar un problema](https://github.com/GoldenRose01/BetterVanilla-/issues)
