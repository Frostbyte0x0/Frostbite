package org.exodusstudio.frostbite.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import org.exodusstudio.frostbite.common.block.block_entities.FrostbiteSignBlockEntity;

public class FrostbiteWallSignBlock extends WallSignBlock {
    public FrostbiteWallSignBlock(WoodType type, Properties properties) {
        super(type, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new FrostbiteSignBlockEntity(worldPosition, blockState);
    }
}
