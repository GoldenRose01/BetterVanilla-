package it.bettervanilla.cauldrons;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;

public final class CauldronMod implements ModInitializer {
    public static final String FEATURE = "new_cauldrons";
    private static final String NAMESPACE = "bettervanilla";

    static NewCauldronBlock ice;
    static NewCauldronBlock honey;
    static NewCauldronBlock slime;
    static NewCauldronBlock magma;

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty("cauldronEnabled", true);
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        ice = register("ice_cauldron", Items.SNOWBALL);
        honey = register("honey_cauldron", Items.HONEY_BOTTLE);
        slime = register("slime_cauldron", Items.SLIME_BALL);
        magma = register("magma_cauldron", Items.MAGMA_CREAM);

        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            if (level.isClientSide() || !BetterVanillaConfig.enabled(FEATURE)) {
                return InteractionResult.PASS;
            }
            BlockPos pos = hitResult.getBlockPos();
            ItemStack held = player.getItemInHand(hand);
            Block target = level.getBlockState(pos).getBlock();
            NewCauldronBlock filled = null;
            if (target == Blocks.CAULDRON) {
                if (held.is(honey.fillItem())) filled = honey;
                else if (held.is(slime.fillItem())) filled = slime;
                else if (held.is(magma.fillItem())) filled = magma;
            } else if (target == Blocks.WATER_CAULDRON && held.is(ice.fillItem())
                    && level.getBiome(pos).value().coldEnoughToSnow(pos, level.getSeaLevel())) {
                filled = ice;
            }
            if (filled == null) {
                return InteractionResult.PASS;
            }
            level.setBlock(pos, filled.defaultBlockState(), Block.UPDATE_ALL);
            if (!player.getAbilities().instabuild) {
                held.shrink(1);
            }
            return InteractionResult.SUCCESS;
        });
    }

    private static NewCauldronBlock register(String path, Item fillItem) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, path);
        NewCauldronBlock block = Registry.register(BuiltInRegistries.BLOCK, id, new NewCauldronBlock(FEATURE,
                fillItem, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
                        .setId(ResourceKey.create(Registries.BLOCK, id))));
        Item.Properties itemProperties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        BlockItem item = new BlockItem(block, itemProperties);
        Registry.register(BuiltInRegistries.ITEM, id, item);
        item.registerBlocks(Item.BY_BLOCK, item);
        CreativeTabItems.addTo("functional_blocks", item);
        return block;
    }
}
