package it.bettervanilla.treecut.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import it.bettervanilla.core.client.BetterVanillaClothScreen;
import net.fabricmc.loader.api.FabricLoader;

public final class BetterVanillaModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            if (FabricLoader.getInstance().isModLoaded("cloth-config")) {
                return BetterVanillaClothScreen.create(parent);
            }
            return new TreeCutVanillaConfigScreen(parent);
        };
    }
}
