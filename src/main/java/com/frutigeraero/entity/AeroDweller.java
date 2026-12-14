package com.frutigeraero.entity;

import com.frutigeraero.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

/**
 * Habitant Aero : silhouette de bulle translucide qui se promène dans le village.
 * Aucun son vanilla : uniquement des bruits de bulles, avec des bulles autour de lui.
 */
public class AeroDweller extends PathfinderMob {

    public AeroDweller(EntityType<? extends AeroDweller> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    /** 0 = bleu ciel, 1 = vert clair, 2 = blanc (déterminé par l'UUID : identique client / serveur). */
    public int getAeroColor() {
        return Math.floorMod(getUUID().hashCode(), 3);
    }

    // ---------------- Comportement : se balader dans le village ----------------
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MoveTowardsRestrictionGoal(this, 0.8D));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.7D));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        // Reste dans un rayon de 30 blocs autour de l'endroit où il est apparu (le village)
        if (!level().isClientSide && !hasRestriction() && tickCount > 40) {
            restrictTo(blockPosition(), 30);
        }
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    // ---------------- Bulles autour de lui ----------------
    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide && random.nextInt(10) == 0) {
            level().addParticle(ParticleTypes.BUBBLE_POP,
                    getRandomX(0.8), getRandomY(), getRandomZ(0.8), 0.0, 0.03, 0.0);
        }
    }

    // ---------------- Sons : uniquement des bulles ----------------
    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.DWELLER_AMBIENT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.DWELLER_HURT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return null; // géré dans die()
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        // pas de bruit de pas
    }

    @Override
    public float getVoicePitch() {
        return 0.9F + random.nextFloat() * 0.3F;
    }

    /** Volume > 1 : les sons s'entendent de plus loin (et passent au-dessus du bruit des coups). */
    @Override
    protected float getSoundVolume() {
        return 1.5F;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 100;
    }

    // ---------------- Quand on le frappe : un "pop" + des bulles ----------------
    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean result = super.hurt(source, amount);
        if (result && level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, getX(), getY(0.6), getZ(),
                    14, 0.3, 0.5, 0.3, 0.05);
            // deuxième couche de son pour couvrir le bruit du coup
            serverLevel.playSound(null, getX(), getY(0.6), getZ(), ModSounds.DWELLER_HURT.get(),
                    SoundSource.NEUTRAL, 1.5F, 1.2F + random.nextFloat() * 0.3F);
        }
        return result;
    }

    // ---------------- Quand il meurt : explosion de bulles ----------------
    @Override
    public void die(DamageSource source) {
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, getX(), getY(0.5), getZ(),
                    70, 0.4, 0.7, 0.4, 0.15);
            serverLevel.playSound(null, getX(), getY(0.5), getZ(), ModSounds.DWELLER_BURST.get(),
                    SoundSource.NEUTRAL, 2.0F, 0.95F + random.nextFloat() * 0.1F);
            serverLevel.playSound(null, getX(), getY(0.5), getZ(), ModSounds.DWELLER_BURST.get(),
                    SoundSource.NEUTRAL, 2.0F, 1.15F + random.nextFloat() * 0.1F);
        }
        super.die(source);
    }

    /** Disparaît tout de suite (au lieu de tomber au sol) : il éclate. */
    @Override
    protected void tickDeath() {
        if (!level().isClientSide && !isRemoved()) {
            remove(Entity.RemovalReason.KILLED);
        }
    }
}
