package com.frutigeraero.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Canapé qui fusionne avec ses voisins (comme les escaliers) :
 *  - deux canapés côte à côte (même orientation) n'ont plus d'accoudoir entre eux ;
 *  - un canapé placé "en équerre" forme un angle (dossier sur deux côtés).
 * Le modèle est dessiné face au NORD ; LEFT / RIGHT = ce qu'il y a à gauche / à droite quand on est assis.
 */
public class SofaBlock extends HorizontalDirectionalBlock {

    public enum Side implements StringRepresentable {
        ARM("arm"), NONE("none"), BACK("back");

        private final String name;

        Side(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public static final EnumProperty<Side> LEFT = EnumProperty.create("left", Side.class);
    public static final EnumProperty<Side> RIGHT = EnumProperty.create("right", Side.class);

    private final Map<Integer, Map<Direction, VoxelShape>> shapes = new HashMap<>();

    public SofaBlock(Properties properties) {
        super(properties);
        for (Side l : Side.values()) {
            for (Side r : Side.values()) {
                List<double[]> boxes = new ArrayList<>();
                boxes.add(new double[]{0, 0, 0, 16, 8, 16});      // assise
                boxes.add(new double[]{0, 8, 14, 16, 15, 16});    // dossier
                addColumn(boxes, l, 0);
                addColumn(boxes, r, 14);
                shapes.put(key(l, r), FurnitureShapes.rotations(boxes.toArray(new double[0][])));
            }
        }
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH).setValue(LEFT, Side.ARM).setValue(RIGHT, Side.ARM));
    }

    private static void addColumn(List<double[]> boxes, Side side, double x0) {
        if (side == Side.ARM) boxes.add(new double[]{x0, 8, 0, x0 + 2, 11, 14});
        if (side == Side.BACK) boxes.add(new double[]{x0, 8, 0, x0 + 2, 15, 14});
    }

    private static int key(Side l, Side r) {
        return l.ordinal() * 3 + r.ordinal();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, LEFT, RIGHT);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapes.get(key(state.getValue(LEFT), state.getValue(RIGHT))).get(state.getValue(FACING));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
        return withSides(context.getLevel(), context.getClickedPos(), state);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return withSides(level, pos, state);
    }

    private static BlockState withSides(BlockGetter level, BlockPos pos, BlockState state) {
        Direction f = state.getValue(FACING);
        return state
                .setValue(LEFT, sideFor(level, pos, f, f.getCounterClockWise()))
                .setValue(RIGHT, sideFor(level, pos, f, f.getClockWise()));
    }

    private static Side sideFor(BlockGetter level, BlockPos pos, Direction f, Direction s) {
        // 1) angle : le bloc devant est un canapé perpendiculaire -> dossier de ce côté
        BlockState front = level.getBlockState(pos.relative(f));
        if (front.getBlock() instanceof SofaBlock) {
            Direction f2 = front.getValue(FACING);
            if (f2.getAxis() != f.getAxis() && f2.getOpposite() == s) {
                BlockState sideState = level.getBlockState(pos.relative(s));
                boolean sideIsSameRun = sideState.getBlock() instanceof SofaBlock && sideState.getValue(FACING) == f;
                if (!sideIsSameRun) return Side.BACK;
            }
        }
        // 2) fusion : voisin de même orientation, ou canapé perpendiculaire qui nous regarde
        BlockPos sidePos = pos.relative(s);
        BlockState side = level.getBlockState(sidePos);
        if (side.getBlock() instanceof SofaBlock) {
            Direction sf = side.getValue(FACING);
            if (sf == f) return Side.NONE;
            if (sf.getAxis() != f.getAxis() && sidePos.relative(sf).equals(pos)) return Side.NONE;
        }
        return Side.ARM;
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
}
