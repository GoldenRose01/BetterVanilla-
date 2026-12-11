package it.bettervanilla.sniffer.mixin;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.sniffer.SnifferMod;
import java.util.function.BiConsumer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Replaces the digging loot table chosen by vanilla {@code dropSeed} with a biome table, as Nekoma's Fixed does:
 * cold biomes (temperature at most 0.15) use the snowy table, biomes whose id contains "des" use the desert table.
 * The general table (14A) needs the amber dye and the badlands table (14B) needs the wooden sickle: both are used
 * only when their switches are on, otherwise vanilla applies.
 * Vanilla guards and the drop consumer are kept; only the table key changes.
 */
@Mixin(Sniffer.class)
public abstract class SnifferMixin {
    private static final String DROP_SIGNATURE =
            "Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/resources/ResourceKey;Ljava/util/function/BiConsumer;)Z";

    @Redirect(
            method = "dropSeed",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/animal/sniffer/Sniffer;dropFromGiftLootTable(" + DROP_SIGNATURE))
    private static boolean bettervanilla$biomeDigLoot(Sniffer self, ServerLevel level,
                                                      ResourceKey<LootTable> key,
                                                      BiConsumer<ServerLevel, ItemStack> consumer) {
        if (!BetterVanillaConfig.enabled(SnifferMod.FEATURE)) {
            return self.dropFromGiftLootTable(level, key, consumer);
        }
        return self.dropFromGiftLootTable(level, tableFor(self, level, key), consumer);
    }

    private static ResourceKey<LootTable> tableFor(Sniffer self, ServerLevel level, ResourceKey<LootTable> fallback) {
        Holder<Biome> biome = level.getBiome(self.blockPosition());
        if (biome.value().getBaseTemperature() <= 0.15f) {
            return table("sniffer_digging_snowy");
        }
        String id = biome.unwrapKey().map(k -> k.identifier().toString()).orElse("unknown");
        if (id.contains("des")) {
            return table("sniffer_digging_desert");
        }
        // Tables with amber dye (14A) and wooden sickle (14B) are used only when their modules are enabled,
        // so that the loot never contains items whose switch is off.
        if (id.contains("badlands")) {
            return BetterVanillaConfig.enabled("dyes") && BetterVanillaConfig.enabled("farmtools")
                    ? table("sniffer_digging_badlands") : fallback;
        }
        return BetterVanillaConfig.enabled("dyes") ? table("sniffer_digging") : fallback;
    }

    private static ResourceKey<LootTable> table(String name) {
        Identifier id = Identifier.fromNamespaceAndPath("bettervanilla", "gameplay/" + name);
        return ResourceKey.create(Registries.LOOT_TABLE, id);
    }
}
