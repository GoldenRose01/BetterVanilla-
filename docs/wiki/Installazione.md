# Installazione

Lingue: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)


## Requisiti

- Minecraft Java **26.4**.
- Fabric Loader 0.20.1 o successivo.
- Fabric API per 26.4.
- Java 25.

## Quali JAR installare

Installa sempre il **core**, poi aggiungi solo i sub-mod che ti servono.

| JAR | Contenuto | Obbligatorio |
|---|---|---|
| `BetterVanilla+-core-<versione>-26.4.jar` | configurazione e `/gameset` | sì |
| `BetterVanilla+-elevators-<versione>-26.4.jar` | ascensori | no |
| `BetterVanilla+-beacon-<versione>-26.4.jar` | mela d'oro sui beacon | no |
| `BetterVanilla+-cauldrons-<versione>-26.4.jar` | calderoni | no |
| `BetterVanilla+-treecut-<versione>-26.4.jar` | taglio alberi | no |
| `BetterVanilla+-keepinventory-<versione>-26.4.jar` | keep-inventory personale | no |
| `BetterVanilla+-villagertrade-<versione>-26.4.jar` | editor scambi villager | no |
| `BetterVanilla+-underwatertorch-<versione>-26.4.jar` | torcia subacquea (opzionale, disattivata) | no |
| `BetterVanilla+-glisteringmelon-<versione>-26.4.jar` | melone luccicante (opzionale, disattivato) | no |
| `BetterVanilla+-trainingdummy-<versione>-26.4.jar` | manichino (opzionale, disattivato) | no |
| `BetterVanilla+-sniffer-<versione>-26.4.jar` | bottino dello Sniffer (opzionale, disattivato) | no |
| `BetterVanilla+-dyes-<versione>-26.4.jar` | colori aggiuntivi (opzionale, disattivato) | no |
| `BetterVanilla+-farmtools-<versione>-26.4.jar` | falce di legno (opzionale, disattivato) | no |
| `BetterVanilla+-recipes-<versione>-26.4.jar` | ricette vanilla dei colori ciano/arancione (opzionale, disattivato) | no |

Ogni sub-mod richiede il core. Non esistono dipendenze tra sub-mod.

## Installare

1. Installa Fabric Loader per Minecraft 26.4.
2. Copia Fabric API, il core e i sub-mod scelti nella cartella `mods`.
3. Rimuovi l'eventuale JAR 1.1.0: il core non si avvia insieme ad esso. Vedi [Migrazione](Migrazione.md).
4. Avvia il gioco con il profilo Fabric.

## Server e client

Installa sul server e su ogni client che vi si connette lo stesso insieme di sub-mod. Un blocco di un modulo mancante
viene mostrato come blocco sconosciuto. I comandi e le impostazioni del server sono eseguiti lato server; le particelle
degli ascensori sono un effetto del client che ha il modulo elevators.

## Build del progetto

Con JDK 25 esegui `./gradlew build` (su Windows `gradlew.bat build`). I JAR di tutti i moduli si trovano in `*/build/libs/`.
