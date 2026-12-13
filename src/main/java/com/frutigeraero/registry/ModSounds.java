package com.frutigeraero.registry;

import com.frutigeraero.FrutigerAero;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, FrutigerAero.MODID);

    public static final RegistryObject<SoundEvent> DWELLER_AMBIENT = register("entity.aero_dweller.ambient");
    public static final RegistryObject<SoundEvent> DWELLER_HURT = register("entity.aero_dweller.hurt");
    public static final RegistryObject<SoundEvent> DWELLER_BURST = register("entity.aero_dweller.burst");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(FrutigerAero.MODID, name)));
    }
}
