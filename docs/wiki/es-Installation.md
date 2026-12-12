# Instalación

Idiomas: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requisitos

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** o posterior.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## Qué JAR instalar

BetterVanilla+ es un único JAR: `BetterVanilla+-<versión>-26.4.jar`. Todas las funciones están dentro. Activa o desactiva cada función en `config/bettervanilla/config.json` o con `/gameset`.

| Función | Contenido | Por defecto |
|---|---|---|
| elevators | ascensores | activada |
| beacon | manzana dorada en beacons | activada |
| cauldrons | calderos | activada |
| treecut | tala de árboles | activada |
| keepinventory | keep-inventory personal | activada |
| villagertrade | editor de intercambios de aldeanos | activada |
| underwatertorch | antorcha luminosa bajo el agua | desactivada |
| glisteringmelon | bloque de melón brillante | desactivada |
| trainingdummy | muñeco de entrenamiento | desactivada |
| sniffer | botín de Sniffer | desactivada |
| dyes | tintes adicionales | desactivada |
| farmtools | hoz de madera | desactivada |
| recipes | recetas originales de tintes cian y naranja, reemplazables | desactivada |

## Instalación

1. Instala Fabric Loader para Minecraft 26.4.
2. Copia Fabric API y `BetterVanilla+-<versión>-26.4.jar` en la carpeta `mods`.
3. Elimina cualquier JAR 1.1.0 o JAR dividido anterior de BetterVanilla+. Consulta [Migración](es-Migration.md).
4. Inicia Minecraft con el perfil de Fabric y activa las funciones que quieras.

## Servidor y cliente

Instala el mismo JAR en el servidor y en cada cliente que se conecte. Los comandos y ajustes se ejecutan en el servidor; las partículas de los ascensores son un efecto del cliente.

## Compilar desde el código fuente

Con JDK 25 ejecuta `./gradlew build` (en Windows, `gradlew.bat build`). El JAR está en `core/build/libs/`. Las compilaciones automáticas están en la pestaña **Actions** del repositorio.

---

## Índice

- [Inicio](es-Home.md)
- [Instalación](es-Installation.md)
- [Ascensores](Ascensori.md)
- [Recetas](Ricette.md)
- [Calderos](Calderoni.md)
- [Bonus de beacon](Beacon.md)
- [Comandos](es-Commands.md)
- [Migración](es-Migration.md)
- [Versión 1.1.0](Versione-1.1.0.md)
- [Compatibilidad](es-Compatibility.md)
- [Preguntas frecuentes](es-FAQ.md)

[Repositorio](https://github.com/GoldenRose01/BetterVanilla-) | [Informar de un problema](https://github.com/GoldenRose01/BetterVanilla-/issues)
