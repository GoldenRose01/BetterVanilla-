package it.bettervanilla.core;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;

/**
 * Shared resource condition {@code bettervanilla:feature_enabled}. Recipes and loot tables of optional features
 * list it in {@code fabric:load_conditions}, so they load only while the matching config switch is on.
 * Changing the switch takes effect after {@code /reload}.
 */
public final class FeatureConditions {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, "feature_enabled");
    private static final ResourceConditionType<Enabled> TYPE = ResourceConditionType.create(ID,
            Codec.STRING.fieldOf("feature").xmap(Enabled::new, Enabled::feature));

    private FeatureConditions() {}

    public static void register() {
        ResourceConditions.register(TYPE);
    }

    private record Enabled(String feature) implements ResourceCondition {
        @Override
        public ResourceConditionType<?> getType() {
            return TYPE;
        }

        @Override
        public boolean test(RegistryOps.RegistryInfoLookup registries) {
            return BetterVanillaConfig.enabled(feature);
        }
    }
}
