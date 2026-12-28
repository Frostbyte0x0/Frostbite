package org.exodusstudio.frostbite.common.block.block_entities;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import org.exodusstudio.frostbite.common.registry.BlockEntityRegistry;

public class FrostbiteHangingSignBlockEntity extends FrostbiteSignBlockEntity {
    public FrostbiteHangingSignBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(BlockEntityRegistry.FROSTBITE_HANGING_SIGN.get(), worldPosition, blockState);
    }

    @Override
    public int getTextLineHeight() {
        return 9;
    }

    @Override
    public int getMaxTextLineWidth() {
        return 60;
    }

    @Override
    public SoundEvent getSignInteractionFailedSoundEvent() {
        return SoundEvents.WAXED_HANGING_SIGN_INTERACT_FAIL;
    }
}
