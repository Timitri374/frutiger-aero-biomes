package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.item.AeroBubbleItem;
import net.minecraft.world.item.BlockItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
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

    public static final RegistryObject<Item> AERO_BUBBLE = ITEMS.register("aero_bubble",
            () -> new AeroBubbleItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Item> AERO_VILLAGER_SPAWN_EGG = ITEMS.register("aero_villager_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.AERO_VILLAGER, 0x7FD4FF, 0xFFFFFF, new Item.Properties()));
}
