# Installazione moduli Fabric

Questa build è destinata a Minecraft Java **26.3** e **Java 25**. Sono necessari Fabric Loader e Fabric API compatibili con 26.3.

## Scegli i JAR

Installa sempre il core `bettervanilla`, poi aggiungi solo i moduli desiderati:

| Mod ID | Funzione |
|---|---|
| `bettervanilla` | Configurazione e radice `/gameset` |
| `elevators` | Blocchi ascensore; client e server |
| `bettervanilla_beacon` | Bonus mela d'oro e beacon |
| `bettervanilla_cauldrons` | Conversioni nel calderone d'acqua |
| `bettervanilla_treecut` | TreeCut e schermata impostazioni |
| `bettervanilla_keepinventory` | KeepInventory personale |
| `bettervanilla_villagertrades` | Editor scambi villager |

Copia i JAR scelti nella cartella `mods` del client e/o server. Le funzionalità server si eseguono sul server; il modulo ascensori va installato anche sui client che devono vedere gli effetti particellari.

## Passaggio dal JAR monolitico

Prima di aggiornare, chiudi il gioco e fai una copia del mondo e di `config/bettervanilla/`. Rimuovi il vecchio JAR `elevators` prima di mettere il nuovo, poiché l'ID Fabric `elevators` è mantenuto dal modulo ascensori e non possono essere caricati entrambi. Se il mondo contiene blocchi ascensore, installa il core e `elevators` prima di aprirlo. Per conservare la preferenza KeepInventory dei giocatori, installa anche `bettervanilla_keepinventory`.

Gli ID degli ascensori `elevators:*`, la cartella di configurazione e la chiave dati giocatore sono mantenuti nel sorgente. L'aggiornamento di una copia di un vecchio mondo non è ancora stato eseguito: conserva la copia di sicurezza finché non viene verificato in gioco.

## `/gameset`

Il core registra una sola radice `/gameset`; ciascun modulo aggiunge i suoi comandi. I comandi richiedono il permesso gamemaster. Per elenco e sintassi consulta [Comandi](Comandi.md).

## Build locale

Con JDK 25 usa il Gradle Wrapper:

```powershell
./gradlew clean buildAllMods
```

I JAR appaiono in `modules/<modulo>/build/libs/`. Il workflow CI carica tutti i JAR come artifact. Il workflow tag `v*` li allega a una GitHub Release. Il percorso Horizon resta sulla branch `horizon-26.3`, separata dal build Fabric.

Per lo stato delle funzionalità approvate e la verifica asset/licenze vedi [Inventario migrazione 26.3](../MIGRATION-26.3.md).
