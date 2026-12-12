package it.bettervanilla.farmtools;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.farmtools.mixin.LivingEntityAccessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;

/**
 * Sickle from Nekoma's Fixed (SickleItem, N07 secondary-hand attack and attack speed).
 * Wooden material: attack damage +1.0 and attack speed -2.4, as the JAR sets them.
 * Iron, diamond and netherite keep the same attack speed; their damage bonus is the wooden one plus the
 * step vanilla adds from wooden to that material's sword (iron +2, diamond +3, netherite +4).
 * The secondary-hand mechanic runs only while the farmtools switch is on.
 */
public final class SickleItem extends Item {
    static final double DAMAGE_BONUS = 1.0;
    static final double IRON_DAMAGE_BONUS = 3.0;
    static final double DIAMOND_DAMAGE_BONUS = 4.0;
    static final double NETHERITE_DAMAGE_BONUS = 5.0;
    static final double SPEED_BONUS = -2.4;
    static final int COOLDOWN_TICKS = 12;
    static final int TICKER_CAP = 5;
    static final int FULL_STRENGTH_TICKER = 1000;
    static final float MIN_ATTACK_SCALE = 0.5F;

    public static final TagKey<Item> SICKLES =
            TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FarmToolsMod.NAMESPACE, "sickles"));

    public SickleItem(Item.Properties properties) {
        super(properties);
    }

    /** Attribute modifiers for the wooden sickle, the same values the JAR uses for wood. */
    public static ItemAttributeModifiers woodenAttributes() {
        return attributes(DAMAGE_BONUS);
    }

    /** Attribute modifiers for a sickle with the given damage bonus and the shared sickle attack speed. */
    public static ItemAttributeModifiers attributes(double damageBonus) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damageBonus, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, SPEED_BONUS, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }

    /** Off-hand click in the air: starts the cooldown and resets the attack ticker, as the JAR does. */
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (hand != InteractionHand.OFF_HAND || !canSecondaryAttack(player, hand)) {
            return InteractionResult.PASS;
        }
        ItemStack stack = player.getItemInHand(hand);
        player.getCooldowns().addCooldown(stack, COOLDOWN_TICKS);
        clampTicker(player);
        return InteractionResult.SUCCESS;
    }

    /** Off-hand click on a living entity: attacks it with the off-hand sickle, then swaps the hands back. */
    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        if (hand != InteractionHand.OFF_HAND || !canSecondaryAttack(player, hand)) {
            return InteractionResult.PASS;
        }
        player.getCooldowns().addCooldown(stack, COOLDOWN_TICKS);
        clampTicker(player);
        if (player.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        LivingEntityAccessor access = (LivingEntityAccessor) player;
        int savedTicker = access.bettervanilla$getAttackStrengthTicker();
        swapHands(player);
        access.bettervanilla$detectEquipmentUpdates();
        access.bettervanilla$setAttackStrengthTicker(FULL_STRENGTH_TICKER);
        player.attack(entity);
        swapHands(player);
        access.bettervanilla$setAttackStrengthTicker(savedTicker);
        return InteractionResult.SUCCESS;
    }

    private static boolean canSecondaryAttack(Player player, InteractionHand hand) {
        if (!BetterVanillaConfig.enabled(FarmToolsMod.FEATURE)) {
            return false;
        }
        if (!player.getItemInHand(InteractionHand.MAIN_HAND).is(SICKLES)) {
            return false;
        }
        if (player.getAttackStrengthScale(1.0F) < MIN_ATTACK_SCALE) {
            return false;
        }
        return player.getCooldowns().getCooldownPercent(player.getItemInHand(hand), 0.0F) <= 0.0F;
    }

    private static void clampTicker(Player player) {
        LivingEntityAccessor access = (LivingEntityAccessor) player;
        if (access.bettervanilla$getAttackStrengthTicker() > TICKER_CAP) {
            access.bettervanilla$setAttackStrengthTicker(TICKER_CAP);
        }
    }

    private static void swapHands(Player player) {
        ItemStack offHand = player.getItemInHand(InteractionHand.OFF_HAND);
        ItemStack mainHand = player.getItemInHand(InteractionHand.MAIN_HAND);
        player.setItemInHand(InteractionHand.OFF_HAND, mainHand);
        player.setItemInHand(InteractionHand.MAIN_HAND, offHand);
    }
}
