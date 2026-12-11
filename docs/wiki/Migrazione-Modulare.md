# Minecraft 26.3 migration inventory

| Module ID | Contents | Requires |
|---|---|---|
| `bettervanilla` | Shared configuration and `/gameset` root | Fabric API |
| `elevators` | Elevator blocks and particles | Core |
| `bettervanilla_beacon` | Beacon bonus | Core |
| `bettervanilla_cauldrons` | Water cauldron conversions | Core |
| `bettervanilla_treecut` | TreeCut and settings UI | Core |
| `bettervanilla_keepinventory` | Personal inventory and XP persistence | Core |
| `bettervanilla_villagertrades` | Villager trade editor | Core |

Always install the core plus the feature modules you use. For a world made with the old monolithic JAR, replace that JAR, install the new core and all required modules, and back up the world first. Elevator registry IDs remain under `elevators:*`; the old player-data key and config path are retained. The upgrade has not yet been exercised in game.

The repository inventory of existing, partial, missing, and excluded requested features is in [MIGRATION-26.3.md](../MIGRATION-26.3.md). It also records the attached JAR license audit and unverified checks.
