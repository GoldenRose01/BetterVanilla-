# Migrazione dal JAR 1.1.0 alla 2.0

Lingue: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 è di nuovo un solo JAR. Tutte le funzioni sono al suo interno e ognuna si attiva o si disattiva nella configurazione.

## Cosa resta uguale per i mondi

- **ID di blocchi e oggetti.** Gli ascensori mantengono gli ID `elevators:<variante>_elevator` e la creative tab `elevators:elevators`. Un mondo salvato con il JAR 1.1.0 si apre con il JAR 2.0.
- **Configurazione.** Il file resta `config/bettervanilla/config.json` con le stesse chiavi.
- **KeepInventory personale.** La chiave dei dati del giocatore `BetterVanillaKeepInventory` non cambia.
- **Comandi.** `/gameset player keepinventory`, `/gameset villagertrade` e `/gameset treecut` funzionano come prima.

## Non mescolare i JAR

Nella cartella `mods` deve restare un solo JAR di BetterVanilla+. Rimuovi il JAR 1.1.0 e anche gli eventuali JAR 2.0 divisi (`BetterVanilla+-core-*` o `BetterVanilla+-<funzione>-*`). Usano lo stesso ID mod e Fabric non avvia il gioco con entrambi.

## Procedura

1. Chiudi il gioco o il server e fai un backup della cartella del mondo e di `config/`.
2. Rimuovi da `mods/` il JAR 1.1.0 e gli eventuali JAR 2.0 divisi.
3. Installa Fabric API e `BetterVanilla+-2.0.0-rc.4-26.4.jar`.
4. Non disattivare la funzione ascensori per un mondo che contiene già blocchi di ascensore, altrimenti quei blocchi potrebbero mancare. Lo stesso vale per torce subacquee, meloni luccicanti e manichini: attivali prima di aprire un mondo che li usa.
5. Avvia il gioco e controlla il log per eventuali errori di registro.

## Client e server

Server e ogni client devono usare lo stesso JAR con le stesse impostazioni delle funzioni. Un client con una funzione disattivata può mostrare i suoi blocchi come sconosciuti.

## Verifica

Il test di aggiornamento del mondo è descritto in `docs/FEATURE_STATUS.md`. Non considerare l'aggiornamento supportato finché non è stato eseguito su una copia di un mondo reale.
