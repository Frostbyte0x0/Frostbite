package org.exodusstudio.frostbite.common.block;

import net.minecraft.world.level.block.state.BlockState;

public class LavenderLeavesBlock extends RangedLeavesBlock {
    public LavenderLeavesBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(PERSISTENT, true));
    }

    @Override
    protected boolean decaying(BlockState state) {
        return false;
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return false;
    }
}
