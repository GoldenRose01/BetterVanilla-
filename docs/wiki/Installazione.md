# Installazione

Lingue: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requisiti

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** o successivo.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## Quale JAR installare

BetterVanilla+ è un solo JAR: `BetterVanilla+-<versione>-26.4.jar`. Tutte le funzioni sono al suo interno. Attiva o disattiva ogni funzione in `config/bettervanilla/config.json` oppure con `/gameset`.

| Funzione | Contenuto | Default |
|---|---|---|
| elevators | ascensori | attiva |
| beacon | mela d'oro sui beacon | attiva |
| cauldrons | calderoni | attiva |
| treecut | taglio alberi | attiva |
| keepinventory | keep-inventory personale | attiva |
| villagertrade | editor scambi villager | attiva |
| underwatertorch | torcia subacquea | disattiva |
| glisteringmelon | melone luccicante | disattiva |
| trainingdummy | manichino | disattiva |
| sniffer | bottino dello Sniffer | disattiva |
| dyes | colori aggiuntivi | disattiva |
| farmtools | falce di legno | disattiva |
| recipes | ricette vanilla dei colori ciano e arancione, sostituibili | disattiva |

## Installa

1. Installa Fabric Loader per Minecraft 26.4.
2. Copia Fabric API e `BetterVanilla+-<versione>-26.4.jar` nella cartella `mods`.
3. Rimuovi eventuali JAR 1.1.0 o JAR divisi di BetterVanilla+ precedenti. Vedi [Migrazione](Migrazione.md).
4. Avvia Minecraft con il profilo Fabric e attiva le funzioni che ti servono.

## Server e client

Installa lo stesso JAR sul server e su ogni client che vi si connette. Comandi e impostazioni girano sul server; le particelle degli ascensori sono un effetto lato client.

## Compilazione dal sorgente

Con JDK 25 esegui `./gradlew build` (su Windows `gradlew.bat build`). Il JAR si trova in `core/build/libs/`. Le build automatiche sono disponibili nella scheda **Actions** del repository.

---

## Indice

- [Home](Home.md)
- [Installazione](Installazione.md)
- [Ascensori](Ascensori.md)
- [Ricette](Ricette.md)
- [Calderoni](Calderoni.md)
- [Bonus beacon](Beacon.md)
- [Comandi](Comandi.md)
- [Migrazione](Migrazione.md)
- [Versione 1.1.0](Versione-1.1.0.md)
- [Compatibilità](Compatibilita.md)
- [Domande frequenti](FAQ.md)

[Repository](https://github.com/GoldenRose01/BetterVanilla-) | [Segnala un problema](https://github.com/GoldenRose01/BetterVanilla-/issues)
