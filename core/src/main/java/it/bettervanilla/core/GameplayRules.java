package it.bettervanilla.core;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

/**
 * Gameplay settings exposed as Fabric gamerules, shown in their own {@code bettervanilla:bettervanilla} category on
 * the game-rules screen. Values are stored per world and read at the point of use with
 * {@code level.getGameRules().get(RULE)}.
 */
public final class GameplayRules {
    public static final GameRuleCategory CATEGORY = GameRuleCategory.register(
            Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, "bettervanilla"));

    public static final GameRule<Boolean> BEACON_ENABLED = GameRuleBuilder.forBoolean(true)
            .category(CATEGORY)
            .buildAndRegister(id("beacon_enabled"));
    public static final GameRule<Integer> BEACON_REQUIRED_LEVEL = GameRuleBuilder.forInteger(4)
            .range(1, 4)
            .category(CATEGORY)
            .buildAndRegister(id("beacon_required_level"));
    public static final GameRule<Integer> BEACON_COOLDOWN_TICKS = GameRuleBuilder.forInteger(20)
            .range(1, 72000)
            .category(CATEGORY)
            .buildAndRegister(id("beacon_cooldown_ticks"));
    public static final GameRule<Integer> BEACON_RANGE = GameRuleBuilder.forInteger(50)
            .range(1, 512)
            .category(CATEGORY)
            .buildAndRegister(id("beacon_range"));
    public static final GameRule<Integer> BEACON_SATURATION_AMPLIFIER = GameRuleBuilder.forInteger(4)
            .range(0, 255)
            .category(CATEGORY)
            .buildAndRegister(id("beacon_saturation_amplifier"));

    public static final GameRule<Integer> ELEVATOR_RANGE = GameRuleBuilder.forInteger(128)
            .range(1, 4096)
            .category(CATEGORY)
            .buildAndRegister(id("elevator_range"));
    public static final GameRule<Integer> ELEVATOR_COOLDOWN_TICKS = GameRuleBuilder.forInteger(8)
            .range(0, 1200)
            .category(CATEGORY)
            .buildAndRegister(id("elevator_cooldown_ticks"));
    public static final GameRule<Integer> SPAWN_PROTECTION_RADIUS = GameRuleBuilder.forInteger(2)
            .range(0, 8)
            .category(CATEGORY)
            .buildAndRegister(id("spawn_protection_radius"));

    public static final GameRule<Integer> TREE_MAX_LOGS = GameRuleBuilder.forInteger(256)
            .range(10, 1024)
            .category(CATEGORY)
            .buildAndRegister(id("tree_max_logs"));
    public static final GameRule<Integer> TREE_MAX_LEAVES = GameRuleBuilder.forInteger(512)
            .range(10, 2048)
            .category(CATEGORY)
            .buildAndRegister(id("tree_max_leaves"));

    private GameplayRules() {}

    /** Creates the category and registers every gameplay rule. Called once from {@link BetterVanillaCore}. */
    public static void register() {
        // Class initialization above does the registration; this method only makes that explicit.
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, path);
    }
}
