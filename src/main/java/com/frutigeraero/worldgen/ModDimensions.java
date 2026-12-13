package com.frutigeraero.worldgen;

import com.frutigeraero.FrutigerAero;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public class ModDimensions {
    public static final ResourceKey<Level> AERO = ResourceKey.create(
            Registries.DIMENSION, new ResourceLocation(FrutigerAero.MODID, "aero_dimension"));
}
