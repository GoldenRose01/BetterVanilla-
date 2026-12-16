package it.bettervanilla.trainingdummy;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.Rotations;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/**
 * The training dummy (manichino). Ported from Nekoma's Fixed: a humanoid that takes hits, records the last damage for a
 * weighted pressure plate, shows the damage as a floating number, and breaks with shears, TNT or two creative hits.
 */
public final class TrainingDummyEntity extends Mob implements Shearable {
    /** The six limbs whose rotations can be set (degrees), as in Nekoma's pose. */
    public enum Part {
        HEAD("Head"), BODY("Body"), LEFT_ARM("LeftArm"), RIGHT_ARM("RightArm"), LEFT_LEG("LeftLeg"), RIGHT_LEG("RightLeg");

        private final String key;

        Part(String key) {
            this.key = key;
        }
    }

    private static final EntityDataAccessor<Boolean> ZOMBIE =
            SynchedEntityData.defineId(TrainingDummyEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<ResolvableProfile> PROFILE =
            SynchedEntityData.defineId(TrainingDummyEntity.class, EntityDataSerializers.RESOLVABLE_PROFILE);
    private static final Map<Part, EntityDataAccessor<Rotations>> POSE = new EnumMap<>(Part.class);

    static {
        for (Part part : Part.values()) {
            POSE.put(part, SynchedEntityData.defineId(TrainingDummyEntity.class, EntityDataSerializers.ROTATIONS));
        }
    }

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
        return Mob.createMobAttributes()
                .add(Attributes.STEP_HEIGHT, 0.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ZOMBIE, false);
        builder.define(PROFILE, ResolvableProfile.Static.EMPTY);
        for (Part part : Part.values()) {
            builder.define(POSE.get(part), defaultPose(part));
        }
    }

    /** Nekoma's default pose: arms and legs slightly apart, the rest straight. */
    private static Rotations defaultPose(Part part) {
        return switch (part) {
            case HEAD, BODY -> new Rotations(0.0F, 0.0F, 0.0F);
            case LEFT_ARM -> new Rotations(-5.0F, 0.0F, -5.0F);
            case RIGHT_ARM -> new Rotations(-5.0F, 0.0F, 5.0F);
            case LEFT_LEG -> new Rotations(-1.0F, 0.0F, -1.0F);
            case RIGHT_LEG -> new Rotations(1.0F, 0.0F, 1.0F);
        };
    }

    public Rotations getPose(Part part) {
        return this.entityData.get(POSE.get(part));
    }

    public void setPose(Part part, Rotations pose) {
        this.entityData.set(POSE.get(part), pose);
    }

    public boolean isZombie() {
        return this.entityData.get(ZOMBIE);
    }

    public void setZombie(boolean zombie) {
        this.entityData.set(ZOMBIE, zombie);
    }

    /** The profile whose skin the dummy wears; an empty profile means the default look. */
    public ResolvableProfile profile() {
        return this.entityData.get(PROFILE);
    }

    public void setProfile(ResolvableProfile profile) {
        this.entityData.set(PROFILE, profile);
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
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }

    @Override
    public boolean canUseSlot(EquipmentSlot slot) {
        return slot != EquipmentSlot.BODY && slot != EquipmentSlot.SADDLE;
    }

    @Override
    public ItemStack getPickResult() {
        return new ItemStack(TrainingDummyMod.item());
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.store("Profile", ResolvableProfile.CODEC, profile());
        output.store("LastDamage", Codec.INT, this.lastDamage);
        output.store("IsZombie", Codec.BOOL, isZombie());
        for (Part part : Part.values()) {
            output.store("Pose" + part.key, Rotations.CODEC, getPose(part));
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        input.read("Profile", ResolvableProfile.CODEC).ifPresent(this::setProfile);
        input.read("LastDamage", Codec.INT).ifPresent(this::setLastDamage);
        input.read("IsZombie", Codec.BOOL).ifPresent(this::setZombie);
        for (Part part : Part.values()) {
            input.read("Pose" + part.key, Rotations.CODEC).ifPresent(pose -> setPose(part, pose));
        }
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 location) {
        if (!TrainingDummyMod.enabled() || player.isSpectator()) {
            return InteractionResult.PASS;
        }
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.SHEARS)) {
            if (this.level() instanceof ServerLevel serverLevel) {
                destroy(serverLevel, true, true);
                stack.hurtAndBreak(1, player, hand);
            }
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.NAME_TAG)) {
            Component name = stack.get(DataComponents.CUSTOM_NAME);
            if (name == null) {
                return InteractionResult.PASS;
            }
            if (!name.getString().isEmpty()) {
                setProfile(ResolvableProfile.createUnresolved(name.getString()));
            }
            setZombie(false);
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.PLAYER_HEAD) && stack.has(DataComponents.PROFILE)) {
            setProfile(stack.get(DataComponents.PROFILE));
            setZombie(false);
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.ZOMBIE_HEAD) || stack.is(Items.SKELETON_SKULL) || stack.is(Items.ROTTEN_FLESH)) {
            setProfile(ResolvableProfile.Static.EMPTY);
            setZombie(true);
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.HAY_BLOCK)) {
            setProfile(ResolvableProfile.Static.EMPTY);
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
        if (source.getEntity() instanceof Mob && !level.getGameRules().get(GameRules.MOB_GRIEFING)) {
            return false;
        }
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            this.kill(level);
            return false;
        }
        if (this.isInvulnerableTo(level, source)) {
            return false;
        }
        if (source.is(DamageTypeTags.IS_EXPLOSION)) {
            destroy(level, false, false);
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Player player && player.isSpectator()) {
            return false;
        }

        ItemStack weapon = source.getWeaponItem();
        if (weapon != null && weapon.is(Items.SHEARS)) {
            boolean creative = source.isCreativePlayer();
            destroy(level, !creative, true);
            if (!creative && attacker instanceof LivingEntity living) {
                weapon.hurtAndBreak(1, living, InteractionHand.MAIN_HAND);
            }
            return true;
        }
        if (attacker instanceof Player player && !player.getAbilities().mayBuild) {
            return false;
        }

        long now = level.getGameTime();
        if (source.isCreativePlayer() && now - lastHitTick <= CREATIVE_BREAK_WINDOW) {
            destroy(level, false, true);
            return false;
        }

        if (!(attacker instanceof LivingEntity living)) {
            return false;
        }
        float afterArmour = this.getDamageAfterArmorAbsorb(source, amount);
        float armourAbsorbed = amount - afterArmour;
        float dealt = this.getDamageAfterMagicAbsorb(source, afterArmour);
        int smiteLevel = 0;
        if (weapon != null && !weapon.isEmpty() && isZombie()) {
            Holder<Enchantment> smite = level.registryAccess()
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.SMITE);
            smiteLevel = EnchantmentHelper.getItemEnchantmentLevel(smite, weapon);
            dealt += 2.5F * smiteLevel;
        }
        boolean crit = attacker instanceof Player p && isVanillaCrit(p);

        this.lastHitTick = now;
        this.lastDamage = Math.max(0, (int) dealt);
        // Nekoma's floating number: a NUMBER particle two blocks up, carrying the damage as its x speed.
        level.sendParticles(TrainingDummyMod.numberParticle(), this.getX(), this.getY() + 2.0, this.getZ(),
                0, 1.0, 0.0, 0.0, dealt);
        level.broadcastEntityEvent(this, (byte) 2);
        this.gameEvent(GameEvent.ENTITY_DAMAGE, living);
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
        Component message = Component.translatable("message.elevators.training_dummy.hit",
                String.format(Locale.ROOT, "%.1f", dealt));
        if (weapon != null && !weapon.isEmpty()) {
            message = message.copy().append(" | ")
                    .append(Component.translatable("message.elevators.training_dummy.weapon", weapon.getHoverName()));
        }
        if (crit) {
            message = message.copy().append(" | ").append(Component.translatable("message.elevators.training_dummy.crit"));
        }
        if (weapon != null && !weapon.isEmpty()) {
            for (Map.Entry<Holder<Enchantment>, Integer> entry : weapon.getEnchantments().entrySet()) {
                message = message.copy().append(" | ")
                        .append(Enchantment.getFullname(entry.getKey(), entry.getValue()));
            }
        }
        if (armourAbsorbed > 0.0F) {
            message = message.copy().append(" | ").append(Component.translatable("message.elevators.training_dummy.armour",
                    String.format(Locale.ROOT, "%.1f", armourAbsorbed)));
        }
        if (smiteLevel > 0) {
            message = message.copy().append(" | ").append(Component.translatable("message.elevators.training_dummy.smite",
                    String.format(Locale.ROOT, "%.1f", 2.5F * smiteLevel)));
        }
        player.sendOverlayMessage(message);
    }

    /**
     * Destroys the dummy: drops its worn armour, optionally the dummy item (carrying its custom name), plays the break
     * sound and, when asked, the oak-plank break particles.
     */
    private void destroy(ServerLevel level, boolean dropItem, boolean particles) {
        for (EquipmentSlot slot : ARMOUR_SLOTS) {
            ItemStack worn = getItemBySlot(slot);
            if (!worn.isEmpty()) {
                spawnAtLocation(level, worn);
                setItemSlot(slot, ItemStack.EMPTY);
            }
        }
        if (dropItem) {
            ItemStack stack = new ItemStack(TrainingDummyMod.item());
            Component name = this.getCustomName();
            if (name != null) {
                stack.set(DataComponents.CUSTOM_NAME, name);
            }
            spawnAtLocation(level, stack);
        }
        this.playSound(SoundEvents.ARMOR_STAND_BREAK, 1.0F, 1.0F);
        if (particles) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.OAK_PLANKS.defaultBlockState()),
                    this.getX(), this.getY(0.6666666666666666), this.getZ(), 10,
                    this.getBbWidth() / 4.0, this.getBbHeight() / 4.0, this.getBbWidth() / 4.0, 0.05);
        }
        this.kill(level);
    }

    @Override
    public boolean readyForShearing() {
        return this.isAlive();
    }

    @Override
    public void shear(ServerLevel level, SoundSource source, ItemStack tool) {
        destroy(level, true, true);
    }

    /** Vanilla's critical-hit condition for a falling player. */
    private static boolean isVanillaCrit(Player player) {
        return player.fallDistance > 0.0F
                && !player.onGround()
                && !player.onClimbable()
                && !player.isInWater()
                && !player.hasEffect(MobEffects.BLINDNESS)
                && !player.isPassenger()
                && !player.isSprinting();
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
