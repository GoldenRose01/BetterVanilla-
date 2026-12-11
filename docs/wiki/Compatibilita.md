# Compatibilità

Lingue: [Italiano](Compatibilita.md) | [English](en-Compatibility.md) | [Español](es-Compatibility.md) | [简体中文](zh-Compatibility.md) | [हिन्दी](hi-Compatibility.md) | [العربية](ar-Compatibility.md) | [Português](pt-Compatibility.md) | [বাংলা](bn-Compatibility.md) | [Русский](ru-Compatibility.md) | [اردو](ur-Compatibility.md)

| Componente | Requisito |
|---|---|
| Minecraft Java | 26.3 |
| Mod loader | Fabric Loader 0.19.5 o successivo |
| API | Fabric API 0.169.0+26.3 |
| Java | 25 |
| Multigiocatore | gli stessi sub-mod su server e client |

La versione 2.0 è costruita solo per Minecraft 26.3. Le build 1.1.0 per 26.3 e 26.4 Snapshot 7 non vengono ricostruite per la 2.0.

Il core dichiara `breaks: elevators`: se il JAR monolitico 1.1.0 è installato accanto al core, Fabric rifiuta di avviare il gioco e mostra un messaggio di incompatibilità.

Le texture e i modelli degli ascensori usano risorse dedicate: le sostituzioni vanilla del resource pack non le modificano automaticamente. Eventuali override espliciti vanno in `assets/elevators/`.

---

## Contenuti

- [Home](Home.md)
- [Installazione](Installazione.md)
- [Ascensori](Ascensori.md)
- [Ricette](Ricette.md)
- [Calderoni](Calderoni.md)
- [Beacon](Beacon.md)
- [Comandi](Comandi.md)
- [Migrazione](Migrazione.md)
- [Versione 1.1.0](Versione-1.1.0.md)
- [Compatibilità](Compatibilita.md)
- [Problemi frequenti](FAQ.md)

[Repository](https://github.com/GoldenRose01/BetterVanilla-) | [Segnala un problema](https://github.com/GoldenRose01/BetterVanilla-/issues)
