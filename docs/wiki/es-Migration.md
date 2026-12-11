# Migración del JAR 1.1.0 al núcleo y a los sub-mods

Idiomas: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 ya no es un solo JAR. El **núcleo** arranca por sí solo y contiene la configuración y `/gameset`. Cada función es un **sub-mod** que requiere el núcleo.

## Qué no cambia para los mundos

- **IDs de bloques y objetos.** Los ascensores mantienen los IDs `elevators:<variante>_elevator` y la pestaña `elevators:elevators`. Un mundo guardado con el JAR 1.1.0 se abre con el nuevo sub-mod elevators.
- **Configuración.** El archivo sigue siendo `config/bettervanilla/config.json` con las mismas claves. Se conservan las claves de los sub-mods que no instalas.
- **KeepInventory personal.** La clave de datos del jugador `BetterVanillaKeepInventory` no cambia.
- **Comandos.** `/gameset player keepinventory`, `/gameset villagertrade` y `/gameset treecut` funcionan igual.

## No mezcles los JAR

El núcleo declara `breaks: elevators`. Si `mods` contiene el JAR 1.1.0 y el núcleo, Fabric no arranca el juego y muestra un mensaje de incompatibilidad. Elimina el JAR 1.1.0 antes de instalar el núcleo.

## Procedimiento

1. Cierra el juego o el servidor y haz una copia de seguridad de la carpeta del mundo y de `config/`.
2. Elimina `BetterVanilla+-1.1.0-26.3.jar` (o el JAR de la snapshot 26.4) de `mods/`.
3. Instala Fabric API y el **núcleo** (`BetterVanilla+-core-2.0.0-alpha.1-26.3.jar`).
4. Instala los sub-mods que necesite el mundo. **Para abrir un mundo con bloques de ascensores, instala el sub-mod `elevators`**; sin él esos bloques faltarían.
5. Del mismo modo, un mundo con antorchas, melones brillantes o maniquíes necesita el sub-mod correspondiente, una vez activado.
6. Inicia el juego y revisa el registro por si aparecen errores de registro.

## Cliente y servidor

El servidor y cada cliente deben tener los mismos sub-mods. Un cliente sin el sub-mod de ascensores verá los ascensores como bloques desconocidos.

## Verificación

La prueba de actualización de mundo se describe en `docs/FEATURE_STATUS.md`. No consideres la actualización compatible hasta que se haya ejecutado sobre una copia de un mundo real.
