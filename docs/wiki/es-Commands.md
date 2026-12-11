# Comandos

Idiomas: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

Todos los comandos `/gameset` requieren el permiso `COMMANDS_GAMEMASTER`. El núcleo registra un único `/gameset`; cada sub-mod instalado añade su propia rama, así que solo aparecen los comandos de los sub-mods instalados.

## KeepInventory individual (`keepinventory`)

```text
/gameset player keepinventory on <jugador>
/gameset player keepinventory off <jugador>
```

Conserva o no el inventario y la experiencia del jugador indicado al morir. El ajuste es personal, independiente de la regla `keepInventory`, y se guarda con los datos del jugador. El jugador debe estar conectado.

## Editor de intercambios de aldeanos (`villagertrade`)

```text
/gameset villagertrade
```

Abre el editor del aldeano más cercano, a unos 16 bloques en horizontal. Puedes crear, editar y eliminar ofertas, definiendo el objeto y la cantidad del coste, un segundo coste opcional, el resultado y el número máximo de usos. Coge un objeto y haz clic en su casilla: el menú copia el tipo sin consumir el objeto en la mano.

## Tala de árboles (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

Define el modo de talar con hacha agachado: `off` (rotura vanilla), `fell` (un tronco a la vez, el árbol cae) o `chop` (el árbol entero). El modo se guarda en `config/bettervanilla/config.json`.

## Funciones opcionales (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

Sin argumento muestra el estado actual. Con `on` u `off` cambia el interruptor. Las recetas también cambian: después ejecuta `/reload` (o reinicia el servidor). Todas las funciones opcionales están desactivadas por defecto.


## Botín de excavación del Sniffer (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

Cuando está activo, el Sniffer que excava en desiertos o biomas fríos encuentra el botín de ese bioma. Por defecto `off`. Tras cambiarlo, ejecuta `/reload`.


## Colorantes extra (`dyes`) y hoz de madera (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

Desbloquean las recetas de los cuatro colorantes (ámbar, agua, índigo, granate) y de la hoz de madera. Por defecto `off`. Tras cambiarlos, ejecuta `/reload`.

Con el interruptor activado, una hoz en la mano principal permite que la hoz de la mano secundaria ataque a un objetivo (clic derecho sobre una entidad, enfriamiento de 12 ticks). La hoz de madera tiene daño +1 y velocidad de ataque -2.4.

## Recetas de tintes vanilla (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

Oculta las recetas vanilla del tinte cian (de Pitcher Plant) y del naranja (de Torchflower) para que no compitan con los tintes extra. Por defecto `off`. Ejecuta `/reload` tras cambiarlos.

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
