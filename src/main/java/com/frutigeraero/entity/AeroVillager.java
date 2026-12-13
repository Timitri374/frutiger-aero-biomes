package com.frutigeraero.entity;

import com.frutigeraero.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.Level;

/**
 * Habitant Aero : se comporte comme un villageois (métiers, lits, commerce)
 * mais est translucide, mesure 1,5 bloc et émet des bulles à la place des particules vanilla.
 */
public class AeroVillager extends Villager {

    public AeroVillager(EntityType<? extends AeroVillager> type, Level level) {
        super(type, level);
    }

    /** 0 = bleu ciel, 1 = vert clair, 2 = blanc (déterminé par l'UUID, identique client/serveur). */
    public int getAeroColor() {
        return Math.floorMod(getUUID().hashCode(), 3);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide && random.nextInt(30) == 0) {
            level().addParticle(ParticleTypes.BUBBLE_POP,
                    getRandomX(0.6), getRandomY(), getRandomZ(0.6), 0.0, 0.02, 0.0);
        }
    }

    /** Cœurs (12), colère (13), joie (14) et éclaboussures (42) deviennent des bulles. */
    @Override
    public void handleEntityEvent(byte id) {
        if (id == 12 || id == 13 || id == 14 || id == 42) {
            for (int i = 0; i < 7; i++) {
                level().addParticle(ParticleTypes.BUBBLE_POP,
                        getRandomX(1.0), getRandomY() + 0.5, getRandomZ(1.0),
                        random.nextGaussian() * 0.02,
                        random.nextGaussian() * 0.02 + 0.02,
                        random.nextGaussian() * 0.02);
            }
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public Villager getBreedOffspring(ServerLevel level, AgeableMob parent) {
        AeroVillager baby = ModEntities.AERO_VILLAGER.get().create(level);
        if (baby != null) {
            baby.finalizeSpawn(level, level.getCurrentDifficultyAt(baby.blockPosition()),
                    MobSpawnType.BREEDING, null, null);
        }
        return baby;
    }
}
