package org.exodusstudio.frostbite.common.block.block_entities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.exodusstudio.frostbite.common.registry.BlockEntityRegistry;

public class FrostbiteSignBlockEntity extends SignBlockEntity {
    public FrostbiteSignBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(BlockEntityRegistry.FROSTBITE_SIGN.get(), worldPosition, blockState);
    }

    public FrostbiteSignBlockEntity(final BlockEntityType<? extends SignBlockEntity> type, final BlockPos worldPosition, final BlockState blockState) {
        super(type, worldPosition, blockState);
    }
}
