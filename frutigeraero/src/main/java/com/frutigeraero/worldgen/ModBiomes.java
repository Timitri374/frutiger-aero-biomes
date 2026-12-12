package com.frutigeraero.worldgen;

import com.frutigeraero.FrutigerAero;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes {
    public static final ResourceKey<Biome> AERO_MEADOW = ResourceKey.create(
            Registries.BIOME, new ResourceLocation(FrutigerAero.MODID, "aero_meadow"));
}
