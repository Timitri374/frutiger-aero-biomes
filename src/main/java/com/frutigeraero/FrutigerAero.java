package com.frutigeraero;

import com.frutigeraero.registry.ModBlockEntities;
import com.frutigeraero.registry.ModBlocks;
import com.frutigeraero.registry.ModCreativeTabs;
import com.frutigeraero.registry.ModEntities;
import com.frutigeraero.registry.ModFluids;
import com.frutigeraero.registry.ModItems;
import com.frutigeraero.registry.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FrutigerAero.MODID)
public class FrutigerAero {
    public static final String MODID = "frutigeraero";

    public FrutigerAero() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModFluids.FLUID_TYPES.register(bus);
        ModFluids.FLUIDS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        ModBlockEntities.BLOCK_ENTITIES.register(bus);
        ModSounds.SOUNDS.register(bus);
        ModEntities.ENTITY_TYPES.register(bus);
        ModItems.ITEMS.register(bus);
        ModCreativeTabs.TABS.register(bus);
    }
}
