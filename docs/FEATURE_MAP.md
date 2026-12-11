# Mappa delle feature approvate → sorgente nel JAR Nekoma's Fixed

Fonte analizzata: `nekomasfixed-0.5.5-26.4.jar` (licenza dichiarata MIT, nessun file LICENSE nel JAR).
Analisi statica: classi, mixin e asset elencati dal file JAR. Nessun comportamento è stato provato in gioco.

Legenda stato: **Da implementare** = nessun codice in BetterVanilla+ · **Parziale** = presente in parte nel repository ·
**Fonte da identificare** = il JAR contiene la meccanica ma non ho ancora letto la classe che la implementa.

## Pacchetti del JAR (inventario)

| Pacchetto / file | Ruolo osservato |
|---|---|
| `mixin/SnifferEntityMixin`, `mixin/accessor/SnifferAccessor` | Sniffer (14) |
| `mixin/BeehiveBlockEntityMixin`, `mixin/BeeMixin` | Api e alveari (10) |
| `registry/block/AbstractClockBlock`, `FloorClockBlock`, `WallClockBlock`, `registry/block/entity/ClockBlockEntity`, `render/block/entity/ClockBlockEntityRenderer`, `network/UpdateClockPayload` | Orologi (11) |
| `mixin/client/MinecartModelMixin`, `mixin/client/AbstractMinecartEntityRendererMixin`, `assets/minecraft/textures/entity/minecart/new_minecart.png` | Carrelli (16A, 16B) |
| `mixin/client/ClientTooltipComponentMixin`, `registry/other/ContainerTooltipData`, `render/other/ContainerTooltipComponent` | Anteprima contenitori nei tooltip (16D) |
| `mixin/TrimPatternMixin`, `assets/minecraft/atlases/armor_trims.json` | Rifiniture armatura (16F, E02–E05) — da confermare |
| `mixin/client/SheepWoolLayerMixin`, `mixin/DyeItemMixin`, `util/ModDyeItems`, `util/ItemDyeMap`, `util/BlockDyeMap` | Lana e coloranti (17D, 61, 63) |
| `registry/block/StackedCakeBlock`, `registry/block/entity/StackedCakeBlockEntity` | Torte impilabili (17A, N57) |
| `registry/block/MelonBlock` | Melone sezionato (17F) |
| `registry/block/cauldron/*` (Honey, Ice, Magma, Slime, Soup), `mixin/AbstractCauldronBlockMixin`, `mixin/LayeredCauldronBlockMixin` | Calderoni (18, 10A) |
| `registry/item/DyedBrushItem`, `registry/other/DyedBrushBehaviour` | Pennelli tinti (N62) |
| `render/entity/*` (Wildfire, Moobloom, ecc.) | Mob (non in questo batch) |

## Codici richiesti in questo batch

| Codice | Feature | Sorgente nel JAR | Stato in BetterVanilla+ | Note |
|---|---|---|---|---|
| 7A | Delfino guida verso un oceano caldo dopo il pesce tropicale | Fonte da identificare (il mixin dei delfini non è ancora stato letto) | Da implementare | Richiede entità e obiettivo di navigazione |
| 10A | Miele raccolto in un calderone sotto alveare o nido | `mixin/BeehiveBlockEntityMixin`, `registry/block/cauldron/HoneyCauldronBlock` | Da implementare | Dipende dal calderone al miele (18) |
| 11A | Orologio posizionabile a pavimento | `registry/block/FloorClockBlock`, `AbstractClockBlock` | Da implementare | Richiede blocco e block entity |
| 11B | Orologio posizionabile a parete | `registry/block/WallClockBlock` | Da implementare | Dipende da 11A |
| 11C | Ora del mondo sul quadrante | `render/block/entity/ClockBlockEntityRenderer`, `ClockBlockModel` | Da implementare | Richiede renderer client |
| 11D | Ora memorizzata nell'orologio | `network/UpdateClockPayload`, `registry/block/entity/ClockBlockEntity` | Da implementare | Richiede payload di rete |
| 11E | Timer con conto alla rovescia | Fonte da identificare nel `ClockBlockEntity` | Da implementare | — |
| 11F | Allarme con campana applicata | Fonte da identificare | Da implementare | — |
| 11G | Uscita redstone e comparatore | Fonte da identificare | Da implementare | — |
| 14A | Tabella di bottino standard dello Sniffer | `mixin/SnifferEntityMixin`, `mixin/accessor/SnifferAccessor` | Implementata (`sniffer`), richiede `dyes` | Tabella copiata dal JAR. Attiva solo con `dyes` on, così l'ambra non esce con lo switch spento |
| 14B | Bottino nelle Badlands | `mixin/SnifferEntityMixin` (ramo per bioma) | Implementata (`sniffer`), richiede `dyes` e `farmtools` | Tabella copiata dal JAR. Attiva solo con entrambi gli switch |
| 14C | Bottino nel deserto | `mixin/SnifferEntityMixin` (ramo per bioma) | Implementata (`sniffer`) | Tabella copiata dal JAR, solo oggetti vanilla. Selezione per bioma non provata in gioco |
| 14D | Bottino nei biomi freddi (controllo temperatura) | `mixin/SnifferEntityMixin` (ramo per bioma) | Implementata (`sniffer`) | Soglia di temperatura 0.15 come nel JAR. Non provata in gioco |
| 15A | Numeri di danno fluttuanti | Fonte da identificare (renderer dedicato) | Da implementare | Richiede lato client |
| 16A | Modello alternativo dei carrelli | `mixin/client/MinecartModelMixin` | Da implementare | Asset MIT da verificare |
| 16B | Texture alternativa dei carrelli | `textures/entity/minecart/new_minecart.png`, `AbstractMinecartEntityRendererMixin` | Da implementare | Indipendente da 16A |
| 16C | Fuoco delle anime sulle entità | Fonte da identificare | Da implementare | — |
| 16D | Anteprima del contenuto nei tooltip | `mixin/client/ClientTooltipComponentMixin`, `registry/other/ContainerTooltipData` | Da implementare | Lato client |
| 16E | Illuminazione di etichette e numeri di danno | Fonte da identificare | Da implementare | Dipende da 15A |
| 16F | Ritocchi ai modelli delle armature | `mixin/TrimPatternMixin` (da confermare) | Da implementare | — |
| 17A | Torta vanilla sostituita con torta impilabile | `registry/block/StackedCakeBlock`, `StackedCakeBlockEntity` | Da implementare | Richiede blocco e ricetta |
| 17B | Disattivazione della ricetta del ciano da Pitcher Plant | `recipes/cyan_dye_from_pitcher_plant` (JAR: ricetta segnaposto con `barrier`) | Parziale (`recipes`) | Ricetta vanilla nascosta dalla mappa con un mixin su `RecipeMap.create`, non sostituendo il file. Verificato sul server: ON → indaco da Pitcher Plant; OFF → ciano vanilla. Crafting reale non provato |
| 17C | Disattivazione della ricetta dell'arancione da Torchflower | `recipes/orange_dye_from_torchflower` (JAR: segnaposto con `barrier`) | Parziale (`recipes`) | Come 17B, interruttore separato. Verificato sul server: ON → ricetta vanilla assente; OFF → vanilla ripristinata |
| 17D | Ricette di tintura della lana | `util/ModDyeItems`, `mixin/DyeItemMixin` | Da implementare | Vanilla e maculata gestibili a parte |
| 17E | Bottino del blocco di magma con Tocco di velluto | Fonte da identificare (tabella del blocco) | Da implementare | Hook di rottura da verificare |
| 17F | Raccolta del melone in base alle sezioni rimaste | `registry/block/MelonBlock` | Da implementare | Richiede lo stato aggiuntivo del melone |
| 18A | Riempire il calderone con bottiglie di miele | `registry/block/cauldron/HoneyCauldronBlock` | Da implementare | — |
| 18B | Prelevare miele con bottiglia vuota | `HoneyCauldronBlock`, `CauldronBehaviour` | Da implementare | — |
| 18C | Blocchi di miele dal calderone | `HoneyCauldronBlock` | Da implementare | — |
| 18D | Lentezza per le entità nel miele | `HoneyCauldronBlock` | Da implementare | — |
| 18E | Calderone ghiacciato | `registry/block/cauldron/IceCauldronBlock` | Da implementare | — |
| 18F | Calderone di magma | `registry/block/cauldron/MagmaCauldronBlock` | Da implementare | — |
| 18G | Calderone di slime | `registry/block/cauldron/SlimeCauldronBlock` | Da implementare | — |
| 18H | Zuppe con ingredienti | `registry/block/cauldron/SoupCauldronBlock`, `SoupCauldronBlockEntity` | Da implementare | Il bytecode include la mela d'oro incantata: differenza da decidere |
| 18I | Mescolare la zuppa con un bastone | `SoupCauldronBlock`, `util/SoupCauldronAnimator` | Da implementare | — |
| 18J | Servire la zuppa con una ciotola | `SoupCauldronBlock` | Da implementare | — |
| 18K | Segnale comparatore dei calderoni | `AbstractCauldronBlockMixin`, `LayeredCauldronBlockMixin` | Da implementare | — |
| E01 | Torcia subacquea (Glow Ink Sac + bastone) | Ricetta nel JAR; già implementata come `underwatertorch` | Parziale | Posizionamento a terra e a parete verificato sul server con comandi. Ricetta e luminosità in acqua non provate |
| E02–E12 | Rifiniture luminose e animate, stendardi e vasi emissivi, trasparenze, scudi, cornici | Fonte da identificare: Ectoluminescence (licenza da verificare) | Da implementare | Asset di terzi: provenienza separata |

## Dipendenze che cambiano il lavoro

- **10A** richiede **18A–18D** (calderone al miele) e il blocco dell'alveare.
- **11B** dipende da **11A**; **11C–11G** dipendono dal blocco orologio.
- **16E** dipende da **15A**.
- **14B** e **14C** richiedono le tabelle di bottino dei singoli biomi (vedi nota su ambra e falce di legno nel report precedente).
- **17A** richiede il blocco torta impilabile.

## Codici N aggiunti dalla richiesta successiva

| Codice | Feature | Sorgente nel JAR | Stato in BetterVanilla+ | Note |
|---|---|---|---|---|
| N01 | Frecce a effetto che creano una nube di pozione | Fonte da identificare (percorso dedicato della freccia) | Da implementare | — |
| N02 | Interazione tra frecce a effetto e Perforazione | Fonte da identificare | Da implementare | Dipende da N01 |
| N19 | Melone luccicante piazzabile, fabbricabile con nove fette | `registry/block/MelonBlock`, `assets/nekomasfixed/blockstates/glistering_melon.json` | Parziale (posizionamento verificato sul server; ricetta non provata) | Già presente il modulo `glisteringmelon` (blocco piazzabile). Ricetta a nove fette da verificare |
| N27 | Manichino da allenamento | `mixin/target_dummy/*` | Parziale | Già presente il modulo `trainingdummy`. Verifica in gioco mancante |
| N37 | Corda posizionabile | Fonte da identificare | Da implementare | Separata da N38 (ancora) |
| N57 | Torte impilabili | `registry/block/StackedCakeBlock`, `StackedCakeBlockEntity` | Da implementare | Stessa meccanica di 17A |
| N58 | Nuove ricette delle torte (mela, barbabietola, cioccolato, biscotto, bacche dolci, bacche luminose, pan cake) | `assets/nekomasfixed/blockstates/*_cake.json` | Da implementare | Ogni variante ha il proprio interruttore |
| N61 | Quattro coloranti aggiuntivi (ambra, acqua, indaco, marrone rossiccio) | `util/ModDyeItems`, `util/AllDyes`, `items/amber_dye.json` | Da implementare | — |
| N63 | Mattoni colorati con lastre, scale e muretti | `assets/nekomasfixed/blockstates/*_bricks*` | Da implementare | Indipendente da N61 |
| N64 | Froglight aggiuntive (20 varianti complessive) | Fonte da identificare (asset) | Da implementare | Asset da verificare |
| N65 | Varianti nei nuovi colori per tessuti, blocchi, contenitori | `assets/nekomasfixed/blockstates/*_wool*.json`, `mixin/client/SheepWoolLayerMixin` | Da implementare | Famiglie attivabili separatamente |
| N76 | Wildfire con combattimento a fasi | `registry/entity/WildFire/*`, `mixin/wildfire/*` | Da implementare | Entità con asset da verificare |
| N77 | Stanza del Wildfire nelle fortezze | Fonte da identificare (worldgen) | Da implementare | Dipende da N76 |
| N78 | Heart of the Nether | Fonte da identificare | Da implementare | Dipende da N76 |
| N80 | Tridente Wildfire | Fonte da identificare | Da implementare | Dipende da N76 |
| N81 | Baobab con generazione, famiglia di legno, frutti e semi | `registry/worldgen/tree/*`, `registry/worldgen/feature/*` | Da implementare | Famiglia di blocchi del legno da definire |
| N82 | Termiti | `registry/entity/*` (da identificare) | Da implementare | Esclusa la generazione naturale dei termitai (N83) |
| N84 | Tronchi cavi | Fonte da identificare | Da implementare | — |
| N85 | Funghi a mensola | Fonte da identificare | Da implementare | Dipende da N84 |
| N86 | Generazione degli alberi caduti | `registry/worldgen/tree/*` (da confermare) | Da implementare | — |
| N41 | Falce di legno | `registry/item/SickleItem`, `registry/registries/ItemRegistry` (WOODEN_SICKLE), `util/ModItemSettings.sickle` | Parziale (`farmtools`) | Oggetto e ricetta. Attributi come nel JAR: danno +1, velocità −2.4. Materiali diversi dal legno non inclusi |
| N07 | Attacco con la falce nella mano secondaria (click destro su entità, cooldown 12 tick) | `registry/item/SickleItem` (`interactLivingEntity`, `use`, `swapHands`) | Implementata (`farmtools`), non provata in gioco | Approvata dall'utente in aggiunta alla lista. Il click con l'interruttore spento non attacca |

Nota: N19 e N27 sono già presenti come moduli opzionali (`glisteringmelon`, `trainingdummy`), ma restano **Parziali** fino alla prova in gioco.
