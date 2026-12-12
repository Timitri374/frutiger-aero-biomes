package com.frutigeraero.worldgen;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;

public class AeroSurfaceRules {
    private static final SurfaceRules.RuleSource SAND = SurfaceRules.state(Blocks.SAND.defaultBlockState());

    /** Fonds de lacs et de rivières en sable clair (effet "lagon"). L'herbe/terre vanilla s'applique ailleurs. */
    public static SurfaceRules.RuleSource make() {
        return SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.AERO_MEADOW),
                SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.waterBlockCheck(-1, 0)),
                        SurfaceRules.sequence(
                                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SAND),
                                SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, SAND))));
    }
}
