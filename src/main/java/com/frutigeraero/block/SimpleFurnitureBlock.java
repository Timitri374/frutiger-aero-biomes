package com.frutigeraero.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Meuble sans orientation (table, lampe, plante...). */
public class SimpleFurnitureBlock extends Block {
    private final VoxelShape shape;

    public SimpleFurnitureBlock(Properties properties, double[][] boxes) {
        super(properties);
        this.shape = FurnitureShapes.union(boxes);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape;
    }
}
