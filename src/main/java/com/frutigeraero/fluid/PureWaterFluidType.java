package com.frutigeraero.fluid;

import com.frutigeraero.FrutigerAero;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidType;

import java.util.function.Consumer;

/** Eau pure : translucide, turquoise éclatant, presque surréaliste de netteté. */
public class PureWaterFluidType extends FluidType {
    public static final ResourceLocation STILL = new ResourceLocation(FrutigerAero.MODID, "block/pure_water_still");
    public static final ResourceLocation FLOW = new ResourceLocation(FrutigerAero.MODID, "block/pure_water_flow");

    public PureWaterFluidType() {
        super(FluidType.Properties.create()
                .descriptionId("block.frutigeraero.pure_water")
                .canSwim(true)
                .canDrown(true)
                .canPushEntity(true)
                .canExtinguish(true)
                .supportsBoating(true)
                .canConvertToSource(true)
                .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH));
    }

    @Override
    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return STILL;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOW;
            }

            @Override
            public int getTintColor() {
                return 0xA03FE6FF; // alpha A0 (translucide) + turquoise lumineux
            }
        });
    }
}
