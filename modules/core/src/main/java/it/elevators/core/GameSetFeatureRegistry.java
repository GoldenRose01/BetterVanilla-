package it.elevators.core;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
/** Extension point used by optional modules to add children to the shared /gameset command. */
public final class GameSetFeatureRegistry {
    private static final CopyOnWriteArrayList<Consumer<LiteralArgumentBuilder<CommandSourceStack>>> FEATURES = new CopyOnWriteArrayList<>();
    private GameSetFeatureRegistry() {}
    public static void register(Consumer<LiteralArgumentBuilder<CommandSourceStack>> feature) { FEATURES.add(feature); }
    static void attachTo(LiteralArgumentBuilder<CommandSourceStack> root) { FEATURES.forEach(feature -> feature.accept(root)); }
}
