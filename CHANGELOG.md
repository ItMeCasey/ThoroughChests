# Changelog

## 2026.12.20

- **Fixed off-by-one chest trim textures (#77):** Every chest tier (Copper, Iron, Gold, Diamond, Netherite) now displays its own matching trim texture instead of the tier below.
- **Fixed vanilla Copper Chest recipe conflict (#78):** Changed the Thorough Copper Chest recipe to 4 copper ingots in a `+` pattern around a chest so it no longer collides with vanilla's copper chest recipe.
- **Added Copper Upgrade Card (#76):** Added `copper_upgrade_card` (no bronze tier exists in Thorough Chests) with generated icon, item definition, model, lang entry, and recipe.
- **Upgrade vanilla chests directly:** Using `copper_upgrade_card` on a placed vanilla chest upgrades it to a Thorough Copper Chest, and using `iron_upgrade_card` on a placed vanilla copper chest upgrades it to a Thorough Iron Chest, preserving facing, waterlogging, and contents.

## 2026.11.1

First release. Minecraft 26.1.2, 26.2 and 26.3 on Forge and NeoForge.

- Five chest levels (Copper, Iron, Gold, Diamond, Netherite) with 36, 54, 72, 108 and 135 slots by default, configurable.
- Upgrade cards: one card, one level, contents kept.
- Scrolling, searchable chest screen that fits any screen size.
- Settings in the loader config (`thoroughchests-common.toml`), with the NeoForge config screen.
- Augments: Compact, Furnace (levels 1 to 3), Blast Furnace (levels 1 to 3), Magnet (levels 1 to 3), Feeder (levels 1 to 3) and Void, drawn as an overlay on the chest lid.
- Vanilla lid animation and sounds, comparator signal across the whole inventory, hopper and pipe access to every slot.
- Optional: BEI, JEI and REI categories, Show Me What This Is and Jade info lines, ModJS global, KubeJS bridge.
