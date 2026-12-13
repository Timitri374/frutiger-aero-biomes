package com.frutigeraero.item;

import com.frutigeraero.registry.ModBlocks;
import com.frutigeraero.worldgen.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import javax.annotation.Nullable;
import java.util.List;

/** Clic droit : voyage entre l'Overworld et la dimension Aero (mêmes coordonnées X/Z). */
public class AeroBubbleItem extends Item {
    public AeroBubbleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer && serverPlayer.getServer() != null) {
            var target = level.dimension() == ModDimensions.AERO ? Level.OVERWORLD : ModDimensions.AERO;
            ServerLevel dest = serverPlayer.getServer().getLevel(target);

            if (dest == null) {
                player.displayClientMessage(Component.translatable("item.frutigeraero.aero_bubble.missing"), true);
                return InteractionResultHolder.fail(stack);
            }

            int x = serverPlayer.blockPosition().getX();
            int z = serverPlayer.blockPosition().getZ();

            dest.getChunk(x >> 4, z >> 4); // charge / génère le chunk d'arrivée
            int y = dest.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);

            // Petite plateforme de verre Aero si on arrive sur l'eau ou dans le vide
            BlockPos ground = new BlockPos(x, y - 1, z);
            BlockState below = dest.getBlockState(ground);
            if (!below.getFluidState().isEmpty() || !below.isFaceSturdy(dest, ground, Direction.UP)) {
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        dest.setBlockAndUpdate(ground.offset(dx, 0, dz), ModBlocks.AERO_GLASS.get().defaultBlockState());
                    }
                }
            }

            serverPlayer.teleportTo(dest, x + 0.5, y, z + 0.5, serverPlayer.getYRot(), serverPlayer.getXRot());
            serverPlayer.fallDistance = 0;
            dest.playSound(null, x + 0.5, y, z + 0.5, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1.0F, 1.0F);
            serverPlayer.getCooldowns().addCooldown(this, 60);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.frutigeraero.aero_bubble.tooltip"));
    }
}
