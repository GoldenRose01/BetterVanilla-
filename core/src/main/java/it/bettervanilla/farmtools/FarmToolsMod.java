package it.bettervanilla.farmtools;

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
 * Wooden sickle from Nekoma's Fixed (N41, wooden material only) with its secondary-hand attack (N07).
 * The sickle attack works while the farmtools switch is on; the attribute modifiers are always present.
 */
public final class FarmToolsMod implements ModInitializer {
    public static final String FEATURE = "farmtools";
    public static final String NAMESPACE = "bettervanilla";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, "wooden_sickle");
        Item sickle = Registry.register(BuiltInRegistries.ITEM, id,
                new SickleItem(new SickleItem.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, id))
                        .attributes(SickleItem.woodenAttributes())));
        CreativeTabItems.addTo("tools_and_utilities", sickle);
    }
}
