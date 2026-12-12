package it.bettervanilla.easyanvils.mixin;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.easyanvils.EasyAnvilsMod;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Applies the easy-anvil cost, penalty, rename and break rules to the vanilla anvil screen. */
@Mixin(AnvilMenu.class)
abstract class AnvilMenuMixin {
    @Shadow
    private DataSlot cost;

    @Shadow
    private boolean onlyRenaming;

    @Shadow
    private String itemName;

    @Inject(method = "createResult", at = @At("TAIL"))
    private void easyanvils$applyRules(CallbackInfo ci) {
        if (!BetterVanillaConfig.enabled(EasyAnvilsMod.FEATURE)) return;
        AnvilMenu menu = (AnvilMenu) (Object) this;
        Slot resultSlot = menu.getSlot(AnvilMenu.RESULT_SLOT);
        ItemStack result = resultSlot.getItem();
        if (result.isEmpty()) return;
        ItemStack left = menu.getSlot(AnvilMenu.INPUT_SLOT).getItem();
        ItemStack right = menu.getSlot(AnvilMenu.ADDITIONAL_SLOT).getItem();

        boolean rename = this.onlyRenaming;
        boolean book = right.is(Items.ENCHANTED_BOOK);
        boolean material = !right.isEmpty() && left.isValidRepairItem(right);
        boolean sameItem = !right.isEmpty() && !book && !material && ItemStack.isSameItem(left, right);
        boolean repair = material || sameItem;
        int leftPenalty = left.getOrDefault(DataComponents.REPAIR_COST, 0);
        int rightPenalty = right.getOrDefault(DataComponents.REPAIR_COST, 0);
        int basePenalty = Math.max(leftPenalty, rightPenalty);
        int cost = this.cost.get();

        // Free renames: no levels at all, for every item or for name tags only.
        String freeRenames = BetterVanillaConfig.string("easyAnvilsFreeRenames", "ALL_ITEMS");
        boolean freeRename = rename && ("ALL_ITEMS".equals(freeRenames)
                || ("NAME_TAGS_ONLY".equals(freeRenames) && left.is(Items.NAME_TAG)));
        String renameCosts = BetterVanillaConfig.string("easyAnvilsRenameAndRepairCosts", "FIXED");
        boolean renameOrRepair = rename || repair;

        if (freeRename) {
            cost = 0;
        } else {
            // FIXED: renames and repairs ignore the prior work penalty. LIMITED: the total is kept below the
            // vanilla "Too Expensive" threshold of 40 levels.
            if (renameOrRepair && "FIXED".equals(renameCosts)) {
                cost = Math.max(0, cost - leftPenalty - rightPenalty);
            } else if (renameOrRepair && "LIMITED".equals(renameCosts)) {
                cost = Math.min(cost, 39);
            }
            if (book && BetterVanillaConfig.enabled("easyAnvilsHalvedBookCosts")) {
                cost = (cost + 1) / 2;
            }
        }

        if (result.isDamageableItem()) {
            int maxDamage = result.getMaxDamage();
            if (material && left.isDamaged()) {
                // Repairing with a material: flat level cost, and a fixed share of full durability restored.
                cost += BetterVanillaConfig.number("easyAnvilsRepairWithMaterialUnitCost", 0, 64);
                int restored = maxDamage * BetterVanillaConfig.number("easyAnvilsRepairWithMaterialRestoredPercent", 0, 100) / 100;
                result.setDamageValue(Math.max(0, left.getDamageValue() - restored));
            } else if (sameItem && left.isDamaged()) {
                // Combining two of the same item: flat level cost, plus bonus durability on top of vanilla.
                cost += BetterVanillaConfig.number("easyAnvilsRepairWithOtherItemCost", 0, 64);
                int bonus = maxDamage * BetterVanillaConfig.number("easyAnvilsRepairWithOtherItemBonusPercent", 0, 100) / 100;
                result.setDamageValue(Math.max(0, result.getDamageValue() - bonus));
            }
        }

        // Prior work penalty for the result item.
        boolean penaltyFree = (renameOrRepair && BetterVanillaConfig.enabled("easyAnvilsPenaltyFreeRenamesAndRepairs"))
                || (book && BetterVanillaConfig.enabled("easyAnvilsPenaltyFreeEnchantsForBooks"));
        String penaltyMode = BetterVanillaConfig.string("easyAnvilsPriorWorkPenalty", "LIMITED");
        int newPenalty;
        if ("NONE".equals(penaltyMode)) {
            newPenalty = 0;
        } else if (penaltyFree) {
            newPenalty = basePenalty;
        } else if ("LIMITED".equals(penaltyMode)) {
            int increase = BetterVanillaConfig.number("easyAnvilsMaximumPriorWorkPenaltyIncrease", 0, 1000);
            newPenalty = Math.min(AnvilMenu.calculateIncreasedRepairCost(basePenalty), basePenalty + increase);
        } else {
            newPenalty = AnvilMenu.calculateIncreasedRepairCost(basePenalty);
        }
        result.set(DataComponents.REPAIR_COST, newPenalty);

        // Formatting codes in the name, written as &c, &l and so on.
        if (itemName != null && itemName.indexOf('&') >= 0
                && BetterVanillaConfig.enabled("easyAnvilsRenamingSupportsFormatting")) {
            result.set(DataComponents.CUSTOM_NAME, EasyAnvilsMod.styledName(itemName));
        }

        this.cost.set(cost);
        int limit = BetterVanillaConfig.number("easyAnvilsTooExpensiveLimit", -1, 1000);
        if (limit >= 0 && cost > limit) {
            resultSlot.set(ItemStack.EMPTY);
            return;
        }
        resultSlot.set(result);
    }

    @Inject(method = "onTake", at = @At("HEAD"))
    private void easyanvils$beginTake(Player player, ItemStack stack, CallbackInfo ci) {
        EasyAnvilsMod.riskFreeTake = BetterVanillaConfig.enabled(EasyAnvilsMod.FEATURE)
                && BetterVanillaConfig.enabled("easyAnvilsRiskFreeAnvilRenaming")
                && this.onlyRenaming;
    }

    @Inject(method = "onTake", at = @At("TAIL"))
    private void easyanvils$endTake(Player player, ItemStack stack, CallbackInfo ci) {
        EasyAnvilsMod.riskFreeTake = false;
    }

    /** Replaces the vanilla 12% anvil break chance, which is the only float 0.12 in the take lambda. */
    @ModifyConstant(method = "lambda$onTake$0", constant = @Constant(floatValue = 0.12F))
    private static float easyanvils$breakChance(float original) {
        if (!BetterVanillaConfig.enabled(EasyAnvilsMod.FEATURE)) return original;
        if (EasyAnvilsMod.riskFreeTake) return 0.0F;
        return BetterVanillaConfig.number("easyAnvilsAnvilBreakChancePercent", 0, 100) / 100.0F;
    }
}
