package org.exodusstudio.frostbite.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ShelfBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.exodusstudio.frostbite.common.block.block_entities.FrostbiteShelfBlockEntity;
import org.jetbrains.annotations.Nullable;

public class FrostbiteShelfBlock extends ShelfBlock {
    public FrostbiteShelfBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new FrostbiteShelfBlockEntity(blockPos, blockState);
    }
}
