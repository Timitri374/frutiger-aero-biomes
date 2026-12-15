package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.fluid.PureWaterFluidType;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, FrutigerAero.MODID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, FrutigerAero.MODID);

    public static final RegistryObject<FluidType> PURE_WATER_TYPE =
            FLUID_TYPES.register("pure_water", PureWaterFluidType::new);

    public static final RegistryObject<FlowingFluid> PURE_WATER =
            FLUIDS.register("pure_water", () -> new ForgeFlowingFluid.Source(ModFluids.PURE_WATER_PROPERTIES));

    public static final RegistryObject<FlowingFluid> FLOWING_PURE_WATER =
            FLUIDS.register("flowing_pure_water", () -> new ForgeFlowingFluid.Flowing(ModFluids.PURE_WATER_PROPERTIES));

    public static final ForgeFlowingFluid.Properties PURE_WATER_PROPERTIES =
            new ForgeFlowingFluid.Properties(PURE_WATER_TYPE, PURE_WATER, FLOWING_PURE_WATER)
                    .slopeFindDistance(4)
                    .levelDecreasePerBlock(1)
                    .block(ModBlocks.PURE_WATER_BLOCK)
                    .bucket(ModItems.PURE_WATER_BUCKET);
}
