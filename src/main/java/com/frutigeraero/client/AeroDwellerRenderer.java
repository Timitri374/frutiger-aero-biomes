package com.frutigeraero.client;

import com.frutigeraero.FrutigerAero;
import com.frutigeraero.entity.AeroDweller;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;

/** Corps de Steve, sans peau ni calques : seulement une texture de bulle translucide teintée. */
public class AeroDwellerRenderer extends MobRenderer<AeroDweller, PlayerModel<AeroDweller>> {
    private static final ResourceLocation[] TEXTURES = {
            new ResourceLocation(FrutigerAero.MODID, "textures/entity/aero_dweller_sky.png"),
            new ResourceLocation(FrutigerAero.MODID, "textures/entity/aero_dweller_green.png"),
            new ResourceLocation(FrutigerAero.MODID, "textures/entity/aero_dweller_white.png")
    };

    public AeroDwellerRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.35F);
        PlayerModel<AeroDweller> model = this.getModel();
        model.hat.visible = false;
        model.jacket.visible = false;
        model.leftSleeve.visible = false;
        model.rightSleeve.visible = false;
        model.leftPants.visible = false;
        model.rightPants.visible = false;
    }

    @Override
    public ResourceLocation getTextureLocation(AeroDweller entity) {
        return TEXTURES[entity.getAeroColor()];
    }

    /** Steve fait 1,8 bloc : on le réduit à 1,5 bloc. */
    @Override
    protected void scale(AeroDweller entity, PoseStack poseStack, float partialTick) {
        float s = 0.78F;
        poseStack.scale(s, s, s);
    }

    /** Rendu translucide. */
    @Nullable
    @Override
    protected RenderType getRenderType(AeroDweller entity, boolean bodyVisible, boolean translucent, boolean glowing) {
        ResourceLocation texture = getTextureLocation(entity);
        if (!bodyVisible && !translucent) {
            return glowing ? RenderType.outline(texture) : null;
        }
        return RenderType.entityTranslucent(texture);
    }
}
