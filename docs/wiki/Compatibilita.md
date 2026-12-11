# Modular compatibility

This Fabric build targets Minecraft Java **26.3**, Fabric Loader **0.19.5**, Fabric API **0.164.0+26.3**, and Java **25**. Install only artifacts built for this exact target.

All feature modules depend on the BetterVanilla+ core. The core itself starts without feature modules. Install elevator JARs on both server and clients using elevators; client particles are provided by the elevator module. Beacon, cauldron, TreeCut, personal keep-inventory, and villager editor logic are separate modules and can be selected independently.

The new elevator module retains the `elevators` Fabric ID and all elevator block/item registry IDs. Do not load it beside the old monolithic JAR: they share that mod ID. Back up worlds before replacing the old JAR. A copy of an existing world has not yet been opened with the new module layout.

The Horizon build and releases stay on the separate `horizon-26.3` branch.

See [modular migration](Migrazione-Modulare.md) and the [full migration inventory](../MIGRATION-26.3.md) for registry details and unchecked requirements.
