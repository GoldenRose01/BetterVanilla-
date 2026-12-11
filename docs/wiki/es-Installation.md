# Instalación

Idiomas: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requisitos

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** o posterior.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## Qué JAR instalar

Instala siempre el **núcleo** y luego añade solo los sub-mods que necesites. Los sub-mods no dependen entre sí.

| JAR | Contenido | Obligatorio |
|---|---|---|
| `BetterVanilla+-core-<versión>-26.4.jar` | configuración y `/gameset` | sí |
| `BetterVanilla+-elevators-<versión>-26.4.jar` | ascensores | no |
| `BetterVanilla+-beacon-<versión>-26.4.jar` | manzana dorada en beacons | no |
| `BetterVanilla+-cauldrons-<versión>-26.4.jar` | calderos | no |
| `BetterVanilla+-treecut-<versión>-26.4.jar` | tala de árboles | no |
| `BetterVanilla+-keepinventory-<versión>-26.4.jar` | conservación personal del inventario | no |
| `BetterVanilla+-villagertrade-<versión>-26.4.jar` | editor de intercambios de aldeanos | no |
| `BetterVanilla+-underwatertorch-<versión>-26.4.jar` | antorcha subacuática (opcional, desactivada) | no |
| `BetterVanilla+-glisteringmelon-<versión>-26.4.jar` | bloque de melón brillante (opcional, desactivado) | no |
| `BetterVanilla+-trainingdummy-<versión>-26.4.jar` | maniquí de entrenamiento (opcional, desactivado) | no |
| `BetterVanilla+-sniffer-<versión>-26.4.jar` | botín del Sniffer (opcional, desactivado) | no |
| `BetterVanilla+-dyes-<versión>-26.4.jar` | colorantes extra (opcional, desactivado) | no |
| `BetterVanilla+-farmtools-<versión>-26.4.jar` | hoz de madera (opcional, desactivado) | no |
| `BetterVanilla+-recipes-<versión>-26.4.jar` | recetas vanilla de tinte cian/naranja (opcional, desactivado) | no |

Cada sub-mod requiere el núcleo.

## Instalar

1. Instala Fabric Loader para Minecraft 26.4.
2. Copia Fabric API, el núcleo y los sub-mods elegidos en `mods`.
3. Elimina cualquier JAR 1.1.0. El núcleo no arranca junto a él. Consulta [Migración](es-Migration.md).
4. Inicia Minecraft con el perfil de Fabric.

## Servidor y cliente

Instala los mismos sub-mods en el servidor y en cada cliente que se conecte. Un bloque de un sub-mod que falte aparece como bloque desconocido. Los comandos y ajustes se ejecutan en el servidor; las partículas de los ascensores son un efecto del cliente del sub-mod elevators.

## Compilar desde el código

Con JDK 25, ejecuta `./gradlew build` (en Windows, `gradlew.bat build`). Los JAR de todos los módulos están en `*/build/libs/`. Las compilaciones automáticas están en la pestaña **Actions** del repositorio.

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
