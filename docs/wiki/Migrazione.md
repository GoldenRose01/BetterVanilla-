# Migrazione dal JAR 1.1.0 al core e ai sub-mod

Lingue: [Italiano](Migrazione.md)

BetterVanilla+ 2.0 non è più un solo JAR. Il **core** avvia da solo e contiene configurazione e `/gameset`.
Ogni funzione è un **sub-mod** separato che richiede il core.

## Cosa cambia per i mondi

- **ID dei blocchi e degli oggetti invariati.** Gli ascensori restano `elevators:<variante>_elevator`, incluso il
  creative tab `elevators:elevators`. Un mondo salvato con il JAR 1.1.0 contiene questi ID e si apre con il nuovo JAR
  elevators.
- **Configurazione invariata.** Il file resta `config/bettervanilla/config.json` con le stesse chiavi. Le chiavi di
  moduli non installati vengono mantenute.
- **KeepInventory personale invariato.** Il dato del giocatore `BetterVanillaKeepInventory` resta lo stesso.
- **Comandi invariati.** `/gameset player keepinventory`, `/gameset villagertrade`, `/gameset treecut` funzionano come prima.

## Non mescolare i JAR

Il core dichiara `breaks: elevators`. Se nella cartella `mods` ci sono il JAR 1.1.0 e il core, Fabric non avvia il gioco e
mostra un messaggio di incompatibilità. Rimuovi il JAR 1.1.0 prima di installare il core.

## Procedura

1. Chiudi il gioco o il server e fai una copia di backup della cartella del mondo e di `config/`.
2. Rimuovi `BetterVanilla+-1.1.0-26.3.jar` (o `26.4-snapshot`) da `mods/`.
3. Installa Fabric API e il **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.3.jar`).
4. Installa i sub-mod che servono al mondo. **Per aprire un mondo che contiene blocchi degli ascensori, installa il sub-mod
   `elevators`**: senza di esso quei blocchi risulterebbero mancanti.
5. Analogamente, per un mondo con le torce, i meloni luccicanti o i manichini (quando attivi) serve il rispettivo sub-mod.
6. Avvia il gioco e controlla che il log non contenga errori di registro.

## Client e server

Il server e ogni client devono avere gli stessi sub-mod. Un client senza il sub-mod degli ascensori vede gli ascensori
come blocchi sconosciuti.

## Verifica di aggiornamento

La prova di aggiornamento è descritta in `docs/FEATURE_STATUS.md`. Non dichiarare il passaggio supportato finché non è
stato eseguito su una copia di un mondo reale.
