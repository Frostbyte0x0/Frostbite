package org.exodusstudio.frostbite.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import org.exodusstudio.frostbite.common.block.block_entities.FrostbiteHangingSignBlockEntity;

public class FrostbiteCeilingHangingSignBlock extends CeilingHangingSignBlock {
    public FrostbiteCeilingHangingSignBlock(WoodType type, Properties properties) {
        super(type, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new FrostbiteHangingSignBlockEntity(worldPosition, blockState);
    }
}
