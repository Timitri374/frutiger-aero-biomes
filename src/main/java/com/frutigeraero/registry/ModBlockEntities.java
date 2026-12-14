package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.block.AeroLockerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, FrutigerAero.MODID);

    public static final RegistryObject<BlockEntityType<AeroLockerBlockEntity>> AERO_LOCKER =
            BLOCK_ENTITIES.register("aero_locker",
                    () -> BlockEntityType.Builder.of(AeroLockerBlockEntity::new, ModBlocks.AERO_LOCKER.get()).build(null));
}
