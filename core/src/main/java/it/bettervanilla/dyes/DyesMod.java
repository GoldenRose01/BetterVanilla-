package it.bettervanilla.dyes;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

/**
 * Four additional dyes from Nekoma's Fixed (N61): amber, aqua, indigo and crimson.
 * The items are always registered; crafting is gated by the "dyes" switch, so with the switch off
 * the dyes cannot be obtained, while already saved items remain readable.
 */
public final class DyesMod implements ModInitializer {
    public static final String FEATURE = "dyes";
    public static final String NAMESPACE = "bettervanilla";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        Item[] dyes = new Item[4];
        int index = 0;
        for (String color : new String[] {"amber", "aqua", "indigo", "crimson"}) {
            Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, color + "_dye");
            dyes[index++] = Registry.register(BuiltInRegistries.ITEM, id,
                    new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
        }
        CreativeTabItems.addTo("ingredients", dyes);
    }
}
