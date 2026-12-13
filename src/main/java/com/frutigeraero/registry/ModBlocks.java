package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, FrutigerAero.MODID);

    /** Verre translucide bleu glacé, légèrement lumineux. */
    public static final RegistryObject<Block> AERO_GLASS = BLOCKS.register("aero_glass",
            () -> new GlassBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .lightLevel(state -> 8)));

    /** Fleur de rosée : petite fleur aqua qui brille doucement. */
    public static final RegistryObject<Block> DEW_FLOWER = BLOCKS.register("dew_flower",
            () -> new FlowerBlock(() -> MobEffects.SATURATION, 7,
                    BlockBehaviour.Properties.copy(Blocks.DANDELION)
                            .lightLevel(state -> 5)));
}
