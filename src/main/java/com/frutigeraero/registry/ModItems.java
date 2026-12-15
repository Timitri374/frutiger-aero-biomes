package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.item.AeroBubbleItem;
import com.frutigeraero.item.PureWaterBottleItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FrutigerAero.MODID);

    private static RegistryObject<Item> blockItem(String name, Supplier<? extends Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static final RegistryObject<Item> AERO_GLASS = blockItem("aero_glass", ModBlocks.AERO_GLASS);
    public static final RegistryObject<Item> DEW_FLOWER = blockItem("dew_flower", ModBlocks.DEW_FLOWER);
    public static final RegistryObject<Item> GLOSS_BLOCK = blockItem("gloss_block", ModBlocks.GLOSS_BLOCK);
    public static final RegistryObject<Item> AQUA_GEL_BLOCK = blockItem("aqua_gel_block", ModBlocks.AQUA_GEL_BLOCK);
    public static final RegistryObject<Item> LIME_GEL_BLOCK = blockItem("lime_gel_block", ModBlocks.LIME_GEL_BLOCK);
    public static final RegistryObject<Item> BUBBLE_GLASS = blockItem("bubble_glass", ModBlocks.BUBBLE_GLASS);
    public static final RegistryObject<Item> AERO_LANTERN = blockItem("aero_lantern", ModBlocks.AERO_LANTERN);

    public static final RegistryObject<Item> GLOSS_STAIRS = blockItem("gloss_stairs", ModBlocks.GLOSS_STAIRS);
    public static final RegistryObject<Item> GLOSS_SLAB = blockItem("gloss_slab", ModBlocks.GLOSS_SLAB);
    public static final RegistryObject<Item> AERO_LOCKER = blockItem("aero_locker", ModBlocks.AERO_LOCKER);
    public static final RegistryObject<Item> BUBBLE_TABLE = blockItem("bubble_table", ModBlocks.BUBBLE_TABLE);
    public static final RegistryObject<Item> BUBBLE_CHAIR = blockItem("bubble_chair", ModBlocks.BUBBLE_CHAIR);
    public static final RegistryObject<Item> WATER_COOLER = blockItem("water_cooler", ModBlocks.WATER_COOLER);
    public static final RegistryObject<Item> ORB_LAMP = blockItem("orb_lamp", ModBlocks.ORB_LAMP);
    public static final RegistryObject<Item> AERO_PLANTER = blockItem("aero_planter", ModBlocks.AERO_PLANTER);
    public static final RegistryObject<Item> AQUA_GEL_SOFA = blockItem("aqua_gel_sofa", ModBlocks.AQUA_GEL_SOFA);
    public static final RegistryObject<Item> LIME_GEL_SOFA = blockItem("lime_gel_sofa", ModBlocks.LIME_GEL_SOFA);

    public static final RegistryObject<Item> AERO_BUBBLE = ITEMS.register("aero_bubble",
            () -> new AeroBubbleItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Item> AERO_DWELLER_SPAWN_EGG = ITEMS.register("aero_dweller_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.AERO_DWELLER, 0x7FD4FF, 0xFFFFFF, new Item.Properties()));

    public static final RegistryObject<Item> PURE_WATER_BUCKET = ITEMS.register("pure_water_bucket",
            () -> new BucketItem(ModFluids.PURE_WATER,
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final RegistryObject<Item> PURE_WATER_BOTTLE = ITEMS.register("pure_water_bottle",
            () -> new PureWaterBottleItem(new Item.Properties().stacksTo(16)));
}
