package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FrutigerAero.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + FrutigerAero.MODID))
                    .icon(() -> new ItemStack(ModBlocks.AERO_GLASS.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.AERO_BUBBLE.get());
                        output.accept(ModItems.AERO_DWELLER_SPAWN_EGG.get());
                        output.accept(ModItems.AERO_GLASS.get());
                        output.accept(ModItems.BUBBLE_GLASS.get());
                        output.accept(ModItems.AQUA_GEL_BLOCK.get());
                        output.accept(ModItems.LIME_GEL_BLOCK.get());
                        output.accept(ModItems.GLOSS_BLOCK.get());
                        output.accept(ModItems.AERO_LANTERN.get());
                        output.accept(ModItems.DEW_FLOWER.get());
                    })
                    .build());
}
