package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FrutigerAero.MODID);

    public static final RegistryObject<Item> AERO_GLASS = ITEMS.register("aero_glass",
            () -> new BlockItem(ModBlocks.AERO_GLASS.get(), new Item.Properties()));

    public static final RegistryObject<Item> DEW_FLOWER = ITEMS.register("dew_flower",
            () -> new BlockItem(ModBlocks.DEW_FLOWER.get(), new Item.Properties()));
}
