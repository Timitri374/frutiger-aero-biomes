package com.frutigeraero;

import com.frutigeraero.registry.ModBlocks;
import com.frutigeraero.registry.ModCreativeTabs;
import com.frutigeraero.registry.ModEntities;
import com.frutigeraero.registry.ModItems;
import com.frutigeraero.worldgen.AeroRegion;
import com.frutigeraero.worldgen.AeroSurfaceRules;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

@Mod(FrutigerAero.MODID)
public class FrutigerAero {
    public static final String MODID = "frutigeraero";

    public FrutigerAero() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModEntities.ENTITY_TYPES.register(bus);
        ModItems.ITEMS.register(bus);
        ModCreativeTabs.TABS.register(bus);
        bus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            // Le poids règle la fréquence du biome (1 = rare, 10 = autant que le vanilla)
            Regions.register(new AeroRegion(new ResourceLocation(MODID, "overworld"), 3));
            SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, MODID, AeroSurfaceRules.make());
        });
    }
}
