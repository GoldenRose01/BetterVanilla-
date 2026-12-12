package it.bettervanilla.trainingdummy;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

import java.util.Locale;
import java.util.Map;

/**
 * The training dummy (manichino). Ported from Nekoma's Fixed: a humanoid that takes hits, shakes, records the last
 * damage for a weighted pressure plate, and breaks with shears, TNT or two creative hits.
 */
public final class TrainingDummyEntity extends Mob implements Shearable {
    private static final EntityDataAccessor<Boolean> ZOMBIE =
            SynchedEntityData.defineId(TrainingDummyEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<String> PLAYER_NAME =
            SynchedEntityData.defineId(TrainingDummyEntity.class, EntityDataSerializers.STRING);

    /** A second creative hit within this many ticks breaks the dummy (Nekoma: 5 ticks). */
    private static final long CREATIVE_BREAK_WINDOW = 5L;
    private static final EquipmentSlot[] ARMOUR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    /** Last damage dealt, read by the weighted pressure plate as a redstone signal. */
    private int lastDamage;
    private long lastHitTick = -1000L;

    public TrainingDummyEntity(EntityType<? extends TrainingDummyEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return LivingEntity.createLivingAttributes()
                .add(Attributes.STEP_HEIGHT, 0.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ZOMBIE, false);
        builder.define(PLAYER_NAME, "");
    }

    public boolean isZombie() {
        return this.entityData.get(ZOMBIE);
    }

    public void setZombie(boolean zombie) {
        this.entityData.set(ZOMBIE, zombie);
    }

    /** The player name whose skin the dummy wears, or an empty string for the default look. */
    public String playerName() {
        return this.entityData.get(PLAYER_NAME);
    }

    public void setPlayerName(String name) {
        this.entityData.set(PLAYER_NAME, name);
    }

    public int getLastDamage() {
        return this.lastDamage;
    }

    public void setLastDamage(int damage) {
        this.lastDamage = damage;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(Entity entity) {
        // Stays where it is put.
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.store("PlayerName", Codec.STRING, playerName());
        output.store("LastDamage", Codec.INT, this.lastDamage);
        output.store("IsZombie", Codec.BOOL, isZombie());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        input.read("PlayerName", Codec.STRING).ifPresent(this::setPlayerName);
        input.read("LastDamage", Codec.INT).ifPresent(this::setLastDamage);
        input.read("IsZombie", Codec.BOOL).ifPresent(this::setZombie);
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 location) {
        if (!TrainingDummyMod.enabled() || player.isSpectator()) {
            return InteractionResult.PASS;
        }
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.SHEARS)) {
            if (this.level() instanceof ServerLevel serverLevel) {
                breakAndDrop(serverLevel, !player.hasInfiniteMaterials());
                stack.hurtAndBreak(1, player, hand);
            }
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.NAME_TAG)) {
            Component name = stack.get(DataComponents.CUSTOM_NAME);
            if (name == null || name.getString().isEmpty()) {
                return InteractionResult.PASS;
            }
            setPlayerName(name.getString());
            setZombie(false);
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.PLAYER_HEAD) && stack.has(DataComponents.PROFILE)) {
            String name = stack.get(DataComponents.PROFILE).name().orElse("");
            setPlayerName(name);
            setZombie(false);
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.ZOMBIE_HEAD) || stack.is(Items.ROTTEN_FLESH)) {
            setZombie(true);
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.HAY_BLOCK)) {
            setPlayerName("");
            setZombie(false);
            return InteractionResult.SUCCESS;
        }
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable != null && isArmourSlot(equippable.slot())) {
            if (this.level() instanceof ServerLevel serverLevel) {
                EquipmentSlot slot = equippable.slot();
                ItemStack worn = getItemBySlot(slot).copy();
                setItemSlot(slot, stack.copyWithCount(1));
                if (!player.hasInfiniteMaterials()) {
                    stack.shrink(1);
                }
                if (!worn.isEmpty() && !player.getInventory().add(worn)) {
                    spawnAtLocation(serverLevel, worn);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (this.isRemoved() || !TrainingDummyMod.enabled()) {
            return false;
        }
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            breakAndDrop(level, !source.isCreativePlayer());
            return false;
        }
        if (this.isInvulnerableTo(level, source)) {
            return false;
        }
        if (source.is(DamageTypeTags.IS_EXPLOSION)) {
            breakAndDrop(level, true);
            return false;
        }
        Entity attacker = source.getEntity();
        if (!(attacker instanceof LivingEntity living)) {
            return false;
        }
        if (attacker instanceof Player player && player.isSpectator()) {
            return false;
        }

        ItemStack weapon = source.getWeaponItem();
        if (weapon != null && weapon.is(Items.SHEARS)) {
            breakAndDrop(level, !source.isCreativePlayer());
            if (!source.isCreativePlayer()) {
                weapon.hurtAndBreak(1, living, InteractionHand.MAIN_HAND);
            }
            return false;
        }

        long now = level.getGameTime();
        if (source.isCreativePlayer() && now - lastHitTick <= CREATIVE_BREAK_WINDOW) {
            breakAndDrop(level, false);
            return false;
        }

        float afterArmour = this.getDamageAfterArmorAbsorb(source, amount);
        float armourAbsorbed = amount - afterArmour;
        float dealt = afterArmour;
        int smiteLevel = 0;
        if (weapon != null && !weapon.isEmpty() && isZombie()) {
            Holder<Enchantment> smite = level.registryAccess()
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.SMITE);
            smiteLevel = EnchantmentHelper.getItemEnchantmentLevel(smite, weapon);
            dealt += 2.5F * smiteLevel;
        }
        boolean crit = attacker instanceof Player p && p.fallDistance > 0.0F && !p.onGround();

        this.lastHitTick = now;
        this.lastDamage = Math.max(0, Math.round(dealt));
        level.broadcastEntityEvent(this, (byte) 2);
        this.playSound(SoundEvents.ARMOR_STAND_HIT, 0.3F, 1.0F);

        if (attacker instanceof ServerPlayer player) {
            showDamage(player, dealt, weapon, crit, armourAbsorbed, smiteLevel);
        }
        return false;
    }

    private void showDamage(ServerPlayer player, float dealt, ItemStack weapon, boolean crit,
                            float armourAbsorbed, int smiteLevel) {
        if (!TrainingDummyMod.enabled()) {
            return;
        }
        Component message = Component.translatable("message.bettervanilla.training_dummy.hit",
                String.format(Locale.ROOT, "%.1f", dealt));
        if (weapon != null && !weapon.isEmpty()) {
            message = message.copy().append(" | ")
                    .append(Component.translatable("message.bettervanilla.training_dummy.weapon", weapon.getHoverName()));
        }
        if (crit) {
            message = message.copy().append(" | ").append(Component.translatable("message.bettervanilla.training_dummy.crit"));
        }
        if (weapon != null && !weapon.isEmpty()) {
            for (Map.Entry<Holder<Enchantment>, Integer> entry : weapon.getEnchantments().entrySet()) {
                message = message.copy().append(" | ")
                        .append(Enchantment.getFullname(entry.getKey(), entry.getValue()));
            }
        }
        if (armourAbsorbed > 0.0F) {
            message = message.copy().append(" | ").append(Component.translatable("message.bettervanilla.training_dummy.armour",
                    String.format(Locale.ROOT, "%.1f", armourAbsorbed)));
        }
        if (smiteLevel > 0) {
            message = message.copy().append(" | ").append(Component.translatable("message.bettervanilla.training_dummy.smite",
                    String.format(Locale.ROOT, "%.1f", 2.5F * smiteLevel)));
        }
        player.sendOverlayMessage(message);
    }

    /** Breaks the dummy: drops worn armour and, unless the breaker is in creative, the dummy item itself. */
    private void breakAndDrop(ServerLevel level, boolean dropItem) {
        for (EquipmentSlot slot : ARMOUR_SLOTS) {
            ItemStack worn = getItemBySlot(slot);
            if (!worn.isEmpty()) {
                spawnAtLocation(level, worn);
                setItemSlot(slot, ItemStack.EMPTY);
            }
        }
        if (dropItem) {
            spawnAtLocation(level, new ItemStack(TrainingDummyMod.item()));
        }
        this.playSound(SoundEvents.ARMOR_STAND_BREAK, 1.0F, 1.0F);
        this.kill(level);
    }

    @Override
    public boolean readyForShearing() {
        return this.isAlive();
    }

    @Override
    public void shear(ServerLevel level, SoundSource source, ItemStack tool) {
        breakAndDrop(level, true);
    }

    private static boolean isArmourSlot(EquipmentSlot slot) {
        for (EquipmentSlot armour : ARMOUR_SLOTS) {
            if (armour == slot) {
                return true;
            }
        }
        return false;
    }
}
