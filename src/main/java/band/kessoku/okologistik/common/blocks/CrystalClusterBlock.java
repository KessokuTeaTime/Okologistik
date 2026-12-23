package band.kessoku.okologistik.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

final class CrystalClusterBlock extends Block {
    private final VoxelShape shape;

    CrystalClusterBlock(Properties properties, CrystalBlocks crystal) {
        super(properties);
        // Keep the rubble low and leave the space around the tips open to skylight.
        VoxelShape rubble = box(1, 0, 2, 15, 4, 14);
        shape = switch (crystal) {
            case CERES -> Shapes.or(rubble,
                    box(1, 4, 8, 15, 9, 12), box(4, 4, 4, 12, 12, 9), box(6, 12, 5, 10, 15, 8));
            case HAUMEA -> Shapes.or(rubble,
                    box(2, 4, 6, 14, 9, 12), box(7, 9, 5, 12, 12, 9), box(9, 12, 5, 13, 15, 9));
            case QUAOAR -> Shapes.or(rubble,
                    box(2, 4, 5, 14, 9, 11), box(3, 9, 5, 10, 11, 9), box(6, 11, 6, 10, 15, 9));
            case ORCUS -> Shapes.or(rubble,
                    box(5, 4, 5, 11, 8, 13), box(3, 5, 5, 8, 11, 9),
                    box(2, 11, 5, 6, 15, 9), box(8, 5, 5, 13, 10, 10), box(10, 10, 5, 14, 13, 10));
            case ERIS -> Shapes.or(rubble,
                    box(2, 4, 5, 14, 7, 12), box(2, 7, 4, 14, 10, 10), box(5, 10, 4, 11, 14, 10));
        };
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape;
    }
}
