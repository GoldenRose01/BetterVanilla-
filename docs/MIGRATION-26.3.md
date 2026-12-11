# Minecraft 26.3 migration inventory

This inventory separates implementation from runtime validation. The monolithic Fabric source was split into the modules listed here. The clean Gradle build for all seven modules succeeded locally with JDK 25. Eight loader-startup checks (core only; core plus each module individually; all modules together) initialized core and reached Minecraft's EULA gate. The EULA was not accepted, so no world or gameplay test was performed. GitHub Actions remains to be checked after the PR is opened.

## Existing functionality in the source

| Feature | Module | Source status | Verified behavior |
|---|---|---|---|
| Elevator blocks, recipes, particles, teleportation | `elevators` | Implemented; source and resource files moved; `elevators:*` IDs preserved | Module loaded with core to EULA gate; no gameplay or old-world upgrade test |
| Golden Apple beacon bonus | `bettervanilla_beacon` | Implemented; item mixin and beacon accessor isolated | Module loaded with core to EULA gate; interaction not exercised |
| Dirt and concrete-powder cauldron conversions | `bettervanilla_cauldrons` | Implemented; conversion hook isolated | Module loaded with core to EULA gate; interaction not exercised |
| TreeCut (`off`, `fell`, `chop`) | `bettervanilla_treecut` | Implemented; `/gameset` extension and settings UI moved | Module loaded with core to EULA gate; world behavior not exercised |
| Per-player inventory and XP keep | `bettervanilla_keepinventory` | Implemented; player data mixins and command isolated | Module loaded with core to EULA gate; death/respawn not exercised |
| Villager trade editor | `bettervanilla_villagertrades` | Implemented; menu and command isolated | Module loaded with core to EULA gate; multiplayer GUI/save workflow not exercised |
| Shared JSON configuration and `/gameset` root | `core` | Implemented; core has no feature-module dependency | Clean build passed; core startup reached Minecraft EULA gate |

## Approved features not yet implemented

The codes below are retained from the task brief so the missing work stays visible. “Absent” means no implementation was found in the Fabric source during this migration audit. No code or asset from the attached Nekomas Fixed JAR or the missing ZIP is represented as integrated.

| Requested code | Brief scope | Planned module | Dependency note | Status |
|---|---|---|---|---|
| 7 | Dolphin behavior | `mobs` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 10A | Collect honey directly from hives | `vanilla-tweaks` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 11 | Clock behavior | `vanilla-tweaks` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 14 | Sniffer behavior | `mobs` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 15 | Damage indicators | `combat` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 16 | Visual refinements | `visuals` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 17 | Vanilla recipes and loot changes | `vanilla-tweaks` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 18 | Extended cauldrons | `bettervanilla_cauldrons` | Core; broader conversion scope still needs defining | Partial: only existing dirt-to-mud and concrete-powder conversions are present |
| E01–E12 | Underwater torch; emissive/animated refinements; emissive banners and pots; transparent banners/signs; shield and item-frame rendering | `visuals` (proposed) | Core; Ectoluminescence asset/code dependency not established | Absent |
| N01–N02, N19, N27, N37, N57–N58 | Area-effect arrows and Piercing interaction; placeable Glistering Melon; mannequin; ropes; stackable cakes and cake recipes | `nekomas-gameplay` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| N61, N63–N65 | Dyes, colored bricks, froglights, color variants | `nekomas-blocks` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| N76–N78, N80 | Wildfire, fortress room, Heart of the Nether, Wildfire trident | `nether-content` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| N81–N82, N84–N86 | Baobab, termites, hollow logs, shelf fungi, fallen trees | `worldgen` (proposed) | Core; no cross-feature dependency confirmed | Absent |
| 10B, N79, N83, B01–B07 | Moobloom pollination, Wildfire shield, natural termite mound generation, ostriches, prickly pear, condors | — | Excluded by the approved scope | Explicitly excluded |

The `BetterVanilla-feature-port-with-assets.zip` file was not attached in this session, so its torch, melon, and mannequin starting code could not be compared or imported.

## Registry and old-JAR transition

The elevator registry namespace and entry paths remain `elevators:*`, and the config directory remains `config/bettervanilla/`. The personal keep-inventory player-data key remains `BetterVanillaKeepInventory`. A world using elevator blocks needs the new core and `elevators` module present before it is opened. A world relying on personal keep-inventory requires the `keepinventory` module. Remove the old monolithic JAR before installing the split JARs because its mod ID `elevators` is reused by the new elevator module.

These IDs were checked in source, not by opening and saving a copy of an old world. Until a game-level migration check is completed, keep a backup and do not treat the upgrade as verified. Loading the old JAR and new `elevators` module together is a duplicate Fabric mod ID conflict.

## Attached JAR asset and license audit

The attached `nekomasfixed-0.5.5-26.3.jar` is an 8,836,888-byte Fabric JAR with 5,099 ZIP entries. Its `fabric.mod.json` identifies mod `nekomasfixed`, version `0.5.5-26.3`, author `Green_Jab`, and declares `MIT`. The archive has no bundled `LICENSE`, `NOTICE`, or credits file; its only `META-INF` file is the manifest. The upstream project page declares MIT and credits Nekoma, Green_JAB, CyberModder, Akshaj, and VelocyBlue; the public source repository's LICENSE still contains placeholder copyright fields. That is insufficient to confirm asset-by-asset ownership and the exact notice to preserve, so no resource from the JAR was copied into this migration. See [upstream project](https://www.curseforge.com/minecraft/mc-mods/nekomas-fixed) and [public source repository](https://github.com/GreenJAB/nekomas-fixed).

The archive includes namespaces `nekomasfixed` and `minecraft`. Extraction by itself would not mean integration; an asset only counts after its license is cleared, its identifiers are adapted as needed, and its models/textures/sounds are referenced and verified in game. Ectoluminescence's Modrinth page declares MIT, while its linked public source repository labels the project CC0. Because these license declarations differ, this migration does not copy its assets; no E-inspired feature is integrated pending clarification. See [Ectoluminescence on Modrinth](https://modrinth.com/mod/ectoluminescence) and its [source repository](https://github.com/Technicman69/Ectoluminescence).

## Remaining verification

- GitHub Actions run and uploaded module artifacts after the PR is opened.
- Dedicated server startup and client component checks.
- Actual elevator, beacon, cauldron, TreeCut, keep-inventory, and villager-trade interactions.
- Upgrade a copy of a world created with the former monolithic JAR.
- Gameplay interactions, old-world upgrade, and any EULA-dependent full server test.
- Asset-by-asset ownership/notice confirmation before any third-party resource port.
