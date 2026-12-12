package it.bettervanilla.farmtools;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.BetterVanillaTab;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/**
 * Sickles from Nekoma's Fixed (N41, wooden, iron, diamond and netherite) with its secondary-hand attack (N07).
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

        Item wooden = registerSickle("wooden_sickle", SickleItem.woodenAttributes());
        Item iron = registerSickle("iron_sickle", SickleItem.attributes(SickleItem.IRON_DAMAGE_BONUS));
        Item diamond = registerSickle("diamond_sickle", SickleItem.attributes(SickleItem.DIAMOND_DAMAGE_BONUS));
        Item netherite = registerSickle("netherite_sickle", SickleItem.attributes(SickleItem.NETHERITE_DAMAGE_BONUS));
        BetterVanillaTab.add(wooden);
        BetterVanillaTab.add(iron);
        BetterVanillaTab.add(diamond);
        BetterVanillaTab.add(netherite);
    }

    private static Item registerSickle(String name, ItemAttributeModifiers attributes) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, name);
        return Registry.register(BuiltInRegistries.ITEM, id,
                new SickleItem(new SickleItem.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, id))
                        .attributes(attributes)));
    }
}
