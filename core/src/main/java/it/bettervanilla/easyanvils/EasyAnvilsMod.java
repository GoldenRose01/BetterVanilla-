package it.bettervanilla.easyanvils;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.BetterVanillaCore;
import it.bettervanilla.core.BetterVanillaTab;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * EasyAnvils-style anvil rules for BetterVanilla+, written from scratch. One switch, {@code easyAnvils}, turns the
 * whole feature on; the other keys in {@code config/bettervanilla/config.json} tune the individual rules.
 *
 * <p>Anvils with storage are separate blocks ({@link StoredAnvilBlock}). Cost, penalty, rename and repair rules are
 * applied to the vanilla anvil screen by {@code AnvilMenuMixin}.
 */
public final class EasyAnvilsMod implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("BetterVanilla+/easyanvils");
    /** The single feature switch in the shared config file. */
    public static final String FEATURE = "easyAnvils";
    /** Slots in the storage of an anvil with storage. */
    public static final int STORAGE_SLOTS = 27;

    /**
     * Set by {@code AnvilMenuMixin} while a rename-only take is processed, so the anvil break roll can be skipped.
     * Server-thread only.
     */
    public static boolean riskFreeTake;

    private static final StoredAnvilBlock STORED_ANVIL = registerStored("stored_anvil", Blocks.ANVIL);
    private static final StoredAnvilBlock STORED_CHIPPED_ANVIL = registerStored("stored_chipped_anvil", Blocks.CHIPPED_ANVIL);
    private static final StoredAnvilBlock STORED_DAMAGED_ANVIL = registerStored("stored_damaged_anvil", Blocks.DAMAGED_ANVIL);
    public static final BlockEntityType<StoredAnvilBlockEntity> STORED_ANVIL_ENTITY = registerBlockEntity();

    private EasyAnvilsMod() {}

    private static StoredAnvilBlock registerStored(String name, Block source) {
        Identifier id = Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        StoredAnvilBlock block = new StoredAnvilBlock(BlockBehaviour.Properties.ofFullCopy(source).setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        BlockItem item = new BlockItem(block, new Item.Properties().setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        // Without this, Block.asItem() returns AIR and the block never appears in the creative inventory.
        item.registerBlocks(Item.BY_BLOCK, item);
        return block;
    }

    private static BlockEntityType<StoredAnvilBlockEntity> registerBlockEntity() {
        ResourceKey<BlockEntityType<?>> key = ResourceKey.create(Registries.BLOCK_ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, "stored_anvil"));
        BlockEntityType<StoredAnvilBlockEntity> type = new BlockEntityType<>(StoredAnvilBlockEntity::new,
                Set.<Block>of(STORED_ANVIL, STORED_CHIPPED_ANVIL, STORED_DAMAGED_ANVIL));
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, key, type);
    }

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, true);
        defaults.addProperty("easyAnvilsConvertVanillaAnvilWhenInteracting", true);
        defaults.addProperty("easyAnvilsTooExpensiveLimit", -1);
        defaults.addProperty("easyAnvilsFreeRenames", "ALL_ITEMS");
        defaults.addProperty("easyAnvilsHalvedBookCosts", true);
        defaults.addProperty("easyAnvilsRepairWithMaterialUnitCost", 1);
        defaults.addProperty("easyAnvilsRepairWithMaterialRestoredPercent", 25);
        defaults.addProperty("easyAnvilsRepairWithOtherItemCost", 2);
        defaults.addProperty("easyAnvilsRepairWithOtherItemBonusPercent", 12);
        defaults.addProperty("easyAnvilsPriorWorkPenalty", "LIMITED");
        defaults.addProperty("easyAnvilsMaximumPriorWorkPenaltyIncrease", 4);
        defaults.addProperty("easyAnvilsRenameAndRepairCosts", "FIXED");
        defaults.addProperty("easyAnvilsPenaltyFreeRenamesAndRepairs", true);
        defaults.addProperty("easyAnvilsPenaltyFreeEnchantsForBooks", true);
        defaults.addProperty("easyAnvilsAnvilRepairing", true);
        defaults.addProperty("easyAnvilsAnvilBreakChancePercent", 5);
        defaults.addProperty("easyAnvilsRiskFreeAnvilRenaming", true);
        defaults.addProperty("easyAnvilsRenamingSupportsFormatting", true);
        BetterVanillaConfig.register(defaults);

        UseBlockCallback.EVENT.register(EasyAnvilsMod::onUseBlock);
        BetterVanillaTab.add(STORED_ANVIL.asItem());
        BetterVanillaTab.add(STORED_CHIPPED_ANVIL.asItem());
        BetterVanillaTab.add(STORED_DAMAGED_ANVIL.asItem());
        LOGGER.info("Easy anvils initialized");
    }

    private static InteractionResult onUseBlock(Player player, Level level, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide() || !BetterVanillaConfig.enabled(FEATURE)) return InteractionResult.PASS;
        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof AnvilBlock)) return InteractionResult.PASS;
        ItemStack held = player.getItemInHand(hand);

        if (held.is(Items.IRON_BLOCK) && BetterVanillaConfig.enabled("easyAnvilsAnvilRepairing")) {
            Block lesser = lessDamaged(state.getBlock());
            if (lesser != null) {
                replaceAnvil(level, pos, state, lesser);
                if (!player.hasInfiniteMaterials()) held.shrink(1);
                return InteractionResult.SUCCESS;
            }
        }

        if (held.isEmpty() && !(state.getBlock() instanceof StoredAnvilBlock)
                && BetterVanillaConfig.enabled("easyAnvilsConvertVanillaAnvilWhenInteracting")) {
            Block stored = storedVariant(state.getBlock());
            if (stored != null) {
                replaceAnvil(level, pos, state, stored);
                return StoredAnvilBlock.interact(level.getBlockState(pos), level, pos, player);
            }
        }
        return InteractionResult.PASS;
    }

    /** Swaps the anvil at {@code pos} for {@code target}, keeping its facing and moving any stored items across. */
    private static void replaceAnvil(Level level, BlockPos pos, BlockState oldState, Block target) {
        NonNullList<ItemStack> kept = null;
        if (level.getBlockEntity(pos) instanceof StoredAnvilBlockEntity old) {
            kept = old.snapshot();
            old.clearStorage();
        }
        BlockState next = target.defaultBlockState().setValue(AnvilBlock.FACING, oldState.getValue(AnvilBlock.FACING));
        level.setBlock(pos, next, Block.UPDATE_ALL);
        if (kept != null && level.getBlockEntity(pos) instanceof StoredAnvilBlockEntity fresh) {
            fresh.restore(kept);
        }
    }

    private static Block storedVariant(Block vanilla) {
        if (vanilla == Blocks.ANVIL) return STORED_ANVIL;
        if (vanilla == Blocks.CHIPPED_ANVIL) return STORED_CHIPPED_ANVIL;
        if (vanilla == Blocks.DAMAGED_ANVIL) return STORED_DAMAGED_ANVIL;
        return null;
    }

    /** The anvil one damage stage less worn, or {@code null} for an undamaged anvil. Works for both kinds. */
    private static Block lessDamaged(Block block) {
        if (block == Blocks.DAMAGED_ANVIL) return Blocks.CHIPPED_ANVIL;
        if (block == Blocks.CHIPPED_ANVIL) return Blocks.ANVIL;
        if (block == STORED_DAMAGED_ANVIL) return STORED_CHIPPED_ANVIL;
        if (block == STORED_CHIPPED_ANVIL) return STORED_ANVIL;
        return null;
    }

    /**
     * Turns a plain-text name into a styled one. {@code &} followed by a formatting code (for example {@code &c} or
     * {@code &l}) applies that colour or style; {@code &r} resets. Other text is kept as typed.
     */
    public static Component styledName(String raw) {
        MutableComponent root = Component.literal("");
        List<ChatFormatting> formats = new ArrayList<>();
        StringBuilder segment = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (c == '&' && i + 1 < raw.length()) {
                char code = Character.toLowerCase(raw.charAt(i + 1));
                ChatFormatting format = ChatFormatting.getByCode(code);
                if (format != null) {
                    appendSegment(root, segment, formats);
                    if (code == 'r') {
                        formats.clear();
                    } else if ("0123456789abcdef".indexOf(code) >= 0) {
                        formats.clear();
                        formats.add(format);
                    } else if (!formats.contains(format)) {
                        formats.add(format);
                    }
                    i++;
                    continue;
                }
            }
            segment.append(c);
        }
        appendSegment(root, segment, formats);
        return root;
    }

    private static void appendSegment(MutableComponent root, StringBuilder segment, List<ChatFormatting> formats) {
        if (segment.isEmpty()) return;
        root.append(Component.literal(segment.toString()).withStyle(formats.toArray(ChatFormatting[]::new)));
        segment.setLength(0);
    }
}
