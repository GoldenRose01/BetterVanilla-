# Attribuzioni e provenienza degli asset

## Nekoma's Fixed 0.5.5-26.4 (MIT)

Gli asset di `bettervanilla_underwatertorch`, `bettervanilla_glisteringmelon` e `bettervanilla_trainingdummy`
(modelli, blockstate, texture, ricette e tabelle di bottino) provengono da **Nekoma's Fixed** 0.5.5-26.4,
autore dichiarato: **Green_Jab**, licenza dichiarata: **MIT**, sorgente: <https://github.com/GreenJAB/nekomas-fixed>.

- Il JAR di origine (`nekomasfixed-0.5.5-26.4.jar`, ricevuto come allegato) non contiene un file LICENSE: la licenza
  risulta solo da `fabric.mod.json` (`"license": "MIT"`). **Da fare:** copiare il testo completo della licenza MIT
  dal repository upstream in questo file prima della prima release pubblica.
- Il file `NEKOMAS-FIXED-ASSET-SOURCE.txt` del materiale ricevuto riporta la stessa provenienza.
- Il modulo `bettervanilla_sniffer` include le tabelle di bottino `gameplay/sniffer_digging_desert` e
`gameplay/sniffer_digging_snowy`, copiate dal JAR di Nekoma's Fixed con il namespace cambiato in `bettervanilla`.
Sono inclusi solo gli asset referenziati dalle funzioni implementate. Le texture delle entità del manichino
  (`textures/entity/target_dummy/*`) non sono incluse, perché nessun renderer le usa.

Il modulo `bettervanilla_dyes` include texture e modelli dei colori ambra, acqua, indaco e marrone rossiccio
(`textures/item/*_dye.png`, `models/item/*_dye.json`), e il modulo `bettervanilla_farmtools` la texture e il modello
della falce di legno, copiati da Nekoma's Fixed 0.5.5-26.4 (MIT, Green_Jab), con il namespace cambiato in `bettervanilla`.
Le tabelle `gameplay/sniffer_digging` e `gameplay/sniffer_digging_badlands` del modulo `bettervanilla_sniffer` provengono
dallo stesso JAR.

## Ectoluminescence (funzioni E, ispirazione)

Le funzioni E01–E12 sono ispirate a Ectoluminescence. Nessun asset di quel progetto è incluso in questo repository.
La disponibilità e la licenza degli asset vanno verificate prima di importarli (vedi `docs/FEATURE_STATUS.md`).

## Altri asset

Le texture, i modelli, le animazioni e i suoni già presenti nel monolite 1.1.0 (ascensori) sono opera del progetto
BetterVanilla+ e sono distribuiti con la licenza CC0-1.0 del repository.
