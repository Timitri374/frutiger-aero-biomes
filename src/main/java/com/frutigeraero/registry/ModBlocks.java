package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.block.AeroLockerBlock;
import com.frutigeraero.block.FacingFurnitureBlock;
import com.frutigeraero.block.SimpleFurnitureBlock;
import com.frutigeraero.block.SofaBlock;
import com.frutigeraero.block.WaterCoolerBlock;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, FrutigerAero.MODID);

    // Formes de collision (unités 1/16, meuble tourné vers le NORD)
    private static final double[][] TABLE = {
            {0, 13, 0, 16, 16, 16}, {1, 0, 1, 3, 13, 3}, {13, 0, 1, 15, 13, 3}, {1, 0, 13, 3, 13, 15}, {13, 0, 13, 15, 13, 15}};
    private static final double[][] CHAIR = {{2, 0, 2, 14, 8, 14}, {2, 8, 9, 14, 15, 14}};
    private static final double[][] LAMP = {{4, 0, 4, 12, 14, 12}};
    private static final double[][] PLANTER = {{4, 0, 4, 12, 6, 12}, {5, 6, 5, 11, 14, 11}};

    // ---------------- Blocs de base ----------------
    public static final RegistryObject<Block> AERO_GLASS = BLOCKS.register("aero_glass",
            () -> new GlassBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(state -> 8)));

    public static final RegistryObject<Block> DEW_FLOWER = BLOCKS.register("dew_flower",
            () -> new FlowerBlock(() -> MobEffects.SATURATION, 7,
                    BlockBehaviour.Properties.copy(Blocks.DANDELION).lightLevel(state -> 5)));

    public static final RegistryObject<Block> GLOSS_BLOCK = BLOCKS.register("gloss_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.SNOW)));

    public static final RegistryObject<Block> AQUA_GEL_BLOCK = BLOCKS.register("aqua_gel_block",
            () -> new GlassBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(state -> 6)));

    public static final RegistryObject<Block> LIME_GEL_BLOCK = BLOCKS.register("lime_gel_block",
            () -> new GlassBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN).lightLevel(state -> 6)));

    public static final RegistryObject<Block> BUBBLE_GLASS = BLOCKS.register("bubble_glass",
            () -> new GlassBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)));

    public static final RegistryObject<Block> AERO_LANTERN = BLOCKS.register("aero_lantern",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SEA_LANTERN)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(state -> 15)));

    // ---------------- Escaliers et dalles laqués ----------------
    public static final RegistryObject<Block> GLOSS_STAIRS = BLOCKS.register("gloss_stairs",
            () -> new StairBlock(() -> GLOSS_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.SNOW)));

    public static final RegistryObject<Block> GLOSS_SLAB = BLOCKS.register("gloss_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.SNOW)));

    // ---------------- Stockage ----------------
    public static final RegistryObject<Block> AERO_LOCKER = BLOCKS.register("aero_locker",
            () -> new AeroLockerBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_CONCRETE)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).strength(2.0F, 6.0F)));

    // ---------------- Fournitures ----------------
    public static final RegistryObject<Block> BUBBLE_TABLE = BLOCKS.register("bubble_table",
            () -> new SimpleFurnitureBlock(BlockBehaviour.Properties.copy(Blocks.GLASS).noOcclusion(), TABLE));

    public static final RegistryObject<Block> BUBBLE_CHAIR = BLOCKS.register("bubble_chair",
            () -> new FacingFurnitureBlock(BlockBehaviour.Properties.copy(Blocks.GLASS).noOcclusion(), CHAIR));

    public static final RegistryObject<Block> WATER_COOLER = BLOCKS.register("water_cooler",
            () -> new WaterCoolerBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_CONCRETE)
                    .mapColor(MapColor.SNOW).strength(1.5F, 3.0F).noOcclusion()));

    public static final RegistryObject<Block> ORB_LAMP = BLOCKS.register("orb_lamp",
            () -> new SimpleFurnitureBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .noOcclusion().lightLevel(state -> 14), LAMP));

    public static final RegistryObject<Block> AERO_PLANTER = BLOCKS.register("aero_planter",
            () -> new SimpleFurnitureBlock(BlockBehaviour.Properties.copy(Blocks.GLASS).noOcclusion(), PLANTER));

    public static final RegistryObject<Block> AQUA_GEL_SOFA = BLOCKS.register("aqua_gel_sofa",
            () -> new SofaBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).noOcclusion()));

    public static final RegistryObject<Block> LIME_GEL_SOFA = BLOCKS.register("lime_gel_sofa",
            () -> new SofaBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN).noOcclusion()));

    // ---------------- Eau pure (bloc liquide) ----------------
    public static final RegistryObject<LiquidBlock> PURE_WATER_BLOCK = BLOCKS.register("pure_water",
            () -> new LiquidBlock(ModFluids.PURE_WATER, BlockBehaviour.Properties.copy(Blocks.WATER)
                    .lightLevel(state -> 4).noLootTable()));
}
