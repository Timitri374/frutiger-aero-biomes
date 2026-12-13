package com.frutigeraero.client;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.entity.AeroVillager;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CrossedArmsItemLayer;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;

public class AeroVillagerRenderer extends MobRenderer<AeroVillager, VillagerModel<AeroVillager>> {
    private static final ResourceLocation[] TEXTURES = {
            new ResourceLocation(FrutigerAero.MODID, "textures/entity/aero_villager_sky.png"),
            new ResourceLocation(FrutigerAero.MODID, "textures/entity/aero_villager_green.png"),
            new ResourceLocation(FrutigerAero.MODID, "textures/entity/aero_villager_white.png")
    };

    public AeroVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new VillagerModel<>(context.bakeLayer(ModelLayers.VILLAGER)), 0.45F);
        this.addLayer(new CrossedArmsItemLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(AeroVillager entity) {
        return TEXTURES[entity.getAeroColor()];
    }

    /** 1,5 bloc de haut (le modèle vanilla fait ~2,08 blocs à l'échelle 1). */
    @Override
    protected void scale(AeroVillager entity, PoseStack poseStack, float partialTick) {
        float s = 0.72F;
        if (entity.isBaby()) s *= 0.5F;
        poseStack.scale(s, s, s);
    }

    /** Rendu translucide. */
    @Nullable
    @Override
    protected RenderType getRenderType(AeroVillager entity, boolean bodyVisible, boolean translucent, boolean glowing) {
        ResourceLocation texture = getTextureLocation(entity);
        if (!bodyVisible && !translucent) {
            return glowing ? RenderType.outline(texture) : null;
        }
        return RenderType.entityTranslucent(texture);
    }
}
