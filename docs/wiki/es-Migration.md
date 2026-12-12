# Migración del JAR 1.1.0 a la 2.0

Idiomas: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 vuelve a ser un único JAR. Todas las funciones están dentro y cada una se activa o desactiva en la configuración.

## Lo que se mantiene para los mundos

- **IDs de bloques y objetos.** Los ascensores conservan los IDs `elevators:<variante>_elevator` y la pestaña `elevators:elevators`. Un mundo guardado con el JAR 1.1.0 se abre con el JAR 2.0.
- **Configuración.** El archivo sigue siendo `config/bettervanilla/config.json` con las mismas claves.
- **KeepInventory personal.** La clave de datos del jugador `BetterVanillaKeepInventory` no cambia.
- **Comandos.** `/gameset player keepinventory`, `/gameset villagertrade` y `/gameset treecut` funcionan como antes.

## No mezcles JAR

En `mods` debe quedar un solo JAR de BetterVanilla+. Elimina el JAR 1.1.0 y también cualquier JAR 2.0 dividido (`BetterVanilla+-core-*` o `BetterVanilla+-<función>-*`). Usan el mismo ID de mod y Fabric no arranca con ambos.

## Procedimiento

1. Cierra el juego o el servidor y haz una copia de seguridad de la carpeta del mundo y de `config/`.
2. Elimina de `mods/` el JAR 1.1.0 y cualquier JAR 2.0 dividido.
3. Instala Fabric API y `BetterVanilla+-2.0.0-rc.4-26.4.jar`.
4. No desactives la función de ascensores en un mundo que ya tiene bloques de ascensor, o esos bloques podrían faltar. Lo mismo para antorchas bajo el agua, melones brillantes y muñecos de entrenamiento: actívalos antes de abrir un mundo que los use.
5. Inicia el juego y revisa el log por errores de registro.

## Cliente y servidor

El servidor y cada cliente deben usar el mismo JAR con las mismas opciones de función. Un cliente con una función desactivada puede mostrar sus bloques como desconocidos.

## Verificación

La prueba de actualización de mundos está descrita en `docs/FEATURE_STATUS.md`. No consideres la actualización compatible hasta haberla ejecutado sobre una copia de un mundo real.
