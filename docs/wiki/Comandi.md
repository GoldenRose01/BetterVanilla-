# Comandi

Lingue: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)


Tutti i comandi `/gameset` richiedono il permesso `COMMANDS_GAMEMASTER`. Il core registra un solo comando `/gameset`;
ogni sub-mod aggiunge il proprio ramo, quindi compaiono solo i comandi dei moduli installati.

## KeepInventory individuale (`keepinventory`)

```text
/gameset player keepinventory on <player>
/gameset player keepinventory off <player>
```

Attiva o disattiva la conservazione di inventario ed esperienza alla morte per il giocatore indicato. L'impostazione
è personale, indipendente dalla gamerule `keepInventory`, e viene salvata con i dati del giocatore. Il giocatore deve essere online.

## Editor scambi villager (`villagertrade`)

```text
/gameset villagertrade
```

Apre l'editor per il villager più vicino entro circa 16 blocchi in orizzontale. Puoi creare, modificare ed eliminare
offerte, impostando oggetti, quantità, costo secondario facoltativo e numero massimo di utilizzi. Scegli un oggetto
prendendolo nell'inventario e cliccando lo slot: il menu copia il tipo senza consumarlo.

## Taglio alberi (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

Imposta la modalità di taglio con ascia in sneak: `off` (rottura vanilla), `fell` (un tronco alla volta, l'albero cade) o `chop` (tutto l'albero).
La modalità viene salvata in `config/bettervanilla/config.json`.

## Funzioni opzionali (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

Senza argomento mostra lo stato. Con `on` o `off` cambia l'interruttore. Il comando modifica anche le ricette:
dopo la modifica esegui `/reload` (o riavvia il server) perché le ricette si aggiornino.
Tutte le funzioni opzionali sono disattivate per default.

## Bottino dello Sniffer (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

Quando attivo, lo Sniffer che scava nel deserto o nei biomi freddi trova il bottino specifico del bioma. Il default è `off`. Dopo la modifica esegui `/reload`.

## Colori aggiuntivi (`dyes`) e falce di legno (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

Sbloccano la ricetta dei quattro colori (ambra, acqua, indaco, marrone rossiccio) e della falce di legno. Default `off`. Dopo la modifica esegui `/reload`.

Con l'interruttore acceso, una falce nella mano principale permette alla falce nella mano secondaria di attaccare un bersaglio (clic destro su un'entità, recupero di 12 tick). La falce di legno ha danno +1 e velocità di attacco -2.4.

## Ricette dei colori vanilla (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

Nasconde le ricette vanilla del ciano (da Pitcher Plant) e dell'arancione (da Torchflower), perché non competano con i colori aggiunti. Predefinito `off`. Dopo la modifica esegui `/reload`.
