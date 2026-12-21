package com.itmecasey.thoroughchests;

import java.util.Set;

/** The arithmetic of the Compact augment. The recipe lookup itself is Minecraft code. */
public final class Compaction {
    /** Non-reversible outputs that should never be auto-crafted by one-way compaction. */
    private static final Set<String> DENIED_ONE_WAY_OUTPUTS = Set.of(
            "minecraft:crafting_table",
            "minecraft:furnace",
            "minecraft:chest",
            "minecraft:trapped_chest",
            "minecraft:barrel",
            "minecraft:composter",
            "minecraft:lectern",
            "minecraft:loom",
            "minecraft:cartography_table",
            "minecraft:smithing_table",
            "minecraft:fletching_table",
            "minecraft:stonecutter",
            "minecraft:grindstone",
            "minecraft:beehive",
            "minecraft:bowl",
            "minecraft:stick",
            "minecraft:ladder",
            "minecraft:bucket",
            "minecraft:hopper",
            "minecraft:torch"
    );

    private Compaction() {
    }

    /** What one compaction pass of one item type does. */
    public record Plan(int crafts, int consumed, int produced) {
        public static final Plan NONE = new Plan(0, 0, 0);
    }

    /**
     * @param have       items of that type in the chest
     * @param perCraft   items one craft uses (4 for a 2x2 grid, 9 for a 3x3 grid)
     * @param result     items one craft gives
     * @param maxCrafts  most crafts this pass may make
     */
    public static Plan plan(int have, int perCraft, int result, int maxCrafts) {
        if (perCraft <= 0 || result <= 0 || have < perCraft || maxCrafts <= 0) {
            return Plan.NONE;
        }
        int crafts = Math.min(have / perCraft, maxCrafts);
        return new Plan(crafts, crafts * perCraft, crafts * result);
    }

    /** Whether a recipe with these numbers really compacts: it gives fewer items than it uses. */
    public static boolean compacts(int perCraft, int result) {
        return result < perCraft;
    }

    /** Whether the reverse recipe (one result back into items) returns at least as many items as one craft used. */
    public static boolean reversible(int perCraft, int backYield) {
        return backYield >= perCraft;
    }

    /** Whether a non-reversible output id is blocked by the built-in safeguard list. */
    public static boolean isDeniedOneWay(String outputId) {
        return outputId != null && DENIED_ONE_WAY_OUTPUTS.contains(outputId);
    }
}
