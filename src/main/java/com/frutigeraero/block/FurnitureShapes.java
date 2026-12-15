package com.frutigeraero.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;
import java.util.Map;

/** Formes de collision des meubles : décrites pour un meuble tourné vers le NORD (unités de 1/16 de bloc). */
public final class FurnitureShapes {
    private FurnitureShapes() {}

    public static VoxelShape union(double[][] boxes) {
        VoxelShape shape = Shapes.empty();
        for (double[] b : boxes) {
            shape = Shapes.or(shape, Block.box(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        return shape.optimize();
    }

    public static Map<Direction, VoxelShape> rotations(double[][] boxes) {
        Map<Direction, VoxelShape> map = new EnumMap<>(Direction.class);
        Direction[] order = {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
        for (int q = 0; q < 4; q++) {
            VoxelShape shape = Shapes.empty();
            for (double[] b : boxes) {
                double x1 = b[0], y1 = b[1], z1 = b[2], x2 = b[3], y2 = b[4], z2 = b[5];
                for (int i = 0; i < q; i++) { // quart de tour horaire : (x, z) -> (16 - z, x)
                    double nx1 = 16 - z2, nx2 = 16 - z1, nz1 = x1, nz2 = x2;
                    x1 = nx1; x2 = nx2; z1 = nz1; z2 = nz2;
                }
                shape = Shapes.or(shape, Block.box(x1, y1, z1, x2, y2, z2));
            }
            map.put(order[q], shape.optimize());
        }
        return map;
    }
}
