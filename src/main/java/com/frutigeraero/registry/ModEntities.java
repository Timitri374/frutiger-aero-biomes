package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.entity.AeroVillager;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FrutigerAero.MODID);

    public static final RegistryObject<EntityType<AeroVillager>> AERO_VILLAGER = ENTITY_TYPES.register("aero_villager",
            () -> EntityType.Builder.of(AeroVillager::new, MobCategory.MISC)
                    .sized(0.6F, 1.5F)
                    .clientTrackingRange(10)
                    .build(FrutigerAero.MODID + ":aero_villager"));
}
