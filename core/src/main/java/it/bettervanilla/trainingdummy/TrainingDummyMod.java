package it.bettervanilla.trainingdummy;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Locale;

/**
 * Training dummy (manichino): a tagged armor stand that records the damage it receives and can be picked up with
 * shears. The damage overlay is shown only while the feature is on.
 */
public final class TrainingDummyMod implements ModInitializer {
    public static final String FEATURE = "training_dummy";
    public static final String TAG = "bettervanilla.training_dummy";
    private static Item item;

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath("elevators", FEATURE));
        item = Registry.register(BuiltInRegistries.ITEM, key, new TrainingDummyItem(new Item.Properties().setId(key)));
        CreativeTabItems.addTo("functional_blocks", item);

        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            if (!(entity instanceof ArmorStand stand) || !isDummy(stand) || player.isSpectator()) {
                return InteractionResult.PASS;
            }
            if (!player.getItemInHand(hand).is(Items.SHEARS)) {
                return InteractionResult.FAIL;
            }
            if (level instanceof ServerLevel serverLevel) {
                stand.discard();
                if (!player.getAbilities().instabuild && !player.getInventory().add(new ItemStack(item))) {
                    stand.spawnAtLocation(serverLevel, item);
                }
            }
            return InteractionResult.SUCCESS;
        });
    }

    public static boolean isDummy(ArmorStand stand) {
        return stand.entityTags().contains(TAG);
    }

    public static void showDamage(ServerPlayer player, float amount) {
        if (BetterVanillaConfig.enabled(FEATURE)) {
            player.sendOverlayMessage(Component.translatable("message.elevators.training_dummy.hit",
                    String.format(Locale.ROOT, "%.1f", amount)));
        }
    }
}
