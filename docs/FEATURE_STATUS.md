# Stato delle funzionalità approvate

Questo file è la fonte unica dello stato delle funzioni. Il README e le release descrivono come funzionante solo ciò che
è marcato **Verificata** qui sotto. "Avvio verificato" significa che il server dedicato 26.4 carica il modulo senza errori;
non significa che il comportamento di gioco sia stato provato in partita.

Legenda: **Verificata** = implementata, compilata e avviata sul server di test · **Parziale** = codice o asset presenti ma
non ancora verificati, oppure solo una parte della funzione · **Assente** = non implementata.

## Funzioni già nel monolite 1.1.0 (portate nei moduli)

| Modulo | Funzione | Comandi | Stato | Note di verifica |
|---|---|---|---|---|
| `bettervanilla_elevators` | Ascensori (16 lane + 12 blocchi cesellati + rame) | — | Avvio verificato | Registrazione blocchi con ID `elevators:*` invariata. Teletrasporto in gioco non provato. |
| `bettervanilla_beacon` | Mela d'oro su beacon di livello 4 con Rigenerazione → Saturazione V | — | Avvio verificato | Logica invariata dal 1.1.0. Non provata in gioco. |
| `bettervanilla_cauldrons` | Terra → fango, polvere di calcestruzzo → calcestruzzo | — | Avvio verificato | Logica invariata. Non provata in gioco. |
| `bettervanilla_treecut` | Taglio alberi (`off` / `fell` / `chop`) | `/gameset treecut` | Avvio verificato | Schermate di configurazione client non provate. |
| `bettervanilla_keepinventory` | Keep-inventory personale | `/gameset player keepinventory on\|off <giocatore>` | Avvio verificato | Salvataggio NBT `BetterVanillaKeepInventory` invariato. |
| `bettervanilla_villagertrade` | Editor scambi villager | `/gameset villagertrade` | Avvio verificato | Menu non provato in gioco. |

## Funzioni dal materiale ZIP `BetterVanilla-feature-port-with-assets.zip` (branch `codex/feature-port-assets`)

| Modulo | Funzione | Comandi | Default | Stato | Note |
|---|---|---|---|---|---|
| `bettervanilla_underwatertorch` | Torcia subacquea (`elevators:glow_torch`, `wall_glow_torch`) | `/gameset glow_torch on\|off` | off | Parziale | Posizionamento a terra e a parete verificato sul server con comandi. Ricetta e luminosità in acqua non provate. |
| `bettervanilla_glisteringmelon` | Melone luccicante piazzabile (`elevators:glistering_melon_block`) | `/gameset glistering_melon_block on\|off` | off | Parziale | Posizionamento verificato sul server con comandi. Ricetta non provata. Asset da Nekoma's Fixed (MIT). |
| `bettervanilla_trainingdummy` | Manichino (`elevators:training_dummy`) | `/gameset training_dummy on\|off` | off | Parziale | Come sopra. Texture delle entità non incluse: nessun renderer le usa. |

Le ricette e le tabelle di bottino di queste funzioni dipendono dalla condizione `bettervanilla:feature_enabled` del core:
dopo `/gameset <funzione> on|off` serve `/reload` per aggiornare le ricette.

## Funzioni del primo batch implementate

| Modulo | Funzione | Comandi | Default | Stato | Note |
|---|---|---|---|---|---|
| `bettervanilla_sniffer` | Bottino dello Sniffer: deserto (14C), zone fredde (14D), tabella generale (14A), Badlands (14B) | `/gameset sniffer_loot on\|off` | off | Parziale | Tabelle caricate e lanciate sul server (`loot spawn`). 14A richiede `dyes`, 14B richiede `dyes` e `farmtools`. Scelta per bioma e scavo reale non provati. |
| `bettervanilla_dyes` | Colori ambra, acqua, indaco, marrone rossiccio (N61) | `/gameset dyes on\|off` | off | Parziale | Oggetti e ricette (condizionate) dal JAR. Crafting non provato sul server: nessun giocatore nei test. |
| `bettervanilla_farmtools` | Falce di legno (N41) con attacco nella mano secondaria (N07) | `/gameset farmtools on\|off` | off | Parziale | Attributi verificati sul server con un comando di prova (danno +1, velocità −2.4). Il colpo dalla mano secondaria richiede un giocatore e non è provato in gioco. Solo legno.
| `bettervanilla_recipes` | Disattivazione delle ricette vanilla del ciano da Pitcher Plant (17B) e dell'arancione da Torchflower (17C) | `/gameset disable_cyan_pitcher_dye on\|off`, `/gameset disable_orange_torchflower_dye on\|off` | off | Parziale | Verificato sul server con `/bvcraft`: ON → la ricetta vanilla non c'è più; OFF → torna identica. Con `dyes` attivo, da Pitcher Plant ora si ottiene l'indaco. Crafting da giocatore non provato. |

## Funzioni approvate ancora assenti

Nessuna di queste è implementata. Le dipendenze indicano cosa va fatto prima.

| Codice | Funzione | Dipendenze / note |
|---|---|---|
| 7 | Delfini | Richiede entità e asset dal JAR Nekoma (MIT) |
| 10A | Raccolta del miele dagli alveari | — |
| 10B | Impollinazione delle Moobloom | **Esclusa** |
| 11 | Orologi | — |
| 14 | Sniffer | — |
| 15 | Indicatori di danno | — |
| 16 | Ritocchi visivi | — |
| 17 | Ricette e bottini vanilla | Usa la condizione `bettervanilla:feature_enabled` del core |
| 18 | Calderoni estesi | Estende `bettervanilla_cauldrons` |
| E01–E12 | Torcia subacquea, rifiniture luminose e animate, stendardi e vasi emissivi, trasparenza di stendardi e cartelli, resa degli scudi, cornici trasparenti | Le ispirazioni da Ectoluminescence richiedono verifica di licenza degli asset. La torcia subacquea è parziale (vedi sopra). |
| N01–N02 | Frecce a effetto ad area, interazione con Perforazione | — |
| N19, N27, N37 | Funzioni da confermare: il materiale ricevuto non le associa a una funzione precisa | Da confermare con il proprietario del progetto |
| N57–N58 | Corde, torte impilabili e nuove ricette delle torte | — |
| N61, N63–N65 | Coloranti, mattoni colorati, froglight e varianti cromatiche | — |
| N76–N78, N80 | Wildfire, stanza nella fortezza, Heart of the Nether, tridente Wildfire | N79 e N83 sono **esclusi** |
| N81–N82, N84–N86 | Baobab, termiti, tronchi cavi, funghi a mensola, alberi caduti | Generazione naturale dei termitai **esclusa** (N83) |

Esclusioni confermate: 10B, N79, N83, B01–B07 (struzzi, fico d'India, condor, scudo Wildfire, generazione naturale dei termitai).

## Non ancora verificato

- Comportamento in gioco di tutti i moduli (teletrasporto, mela d'oro, calderoni, taglio alberi, keep-inventory, scambi).
- Test di aggiornamento da un mondo creato con il JAR 1.1.0 (vedi `docs/wiki/Migrazione.md` per la procedura).
- Schermate client e integrazione ModMenu.
