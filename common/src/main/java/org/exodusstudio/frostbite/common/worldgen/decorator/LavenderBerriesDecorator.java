package org.exodusstudio.frostbite.common.worldgen.decorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import org.exodusstudio.frostbite.common.block.LavenderBerries;
import org.exodusstudio.frostbite.common.registry.BlockRegistry;
import org.exodusstudio.frostbite.common.registry.TreeDecoratorRegistry;

public class LavenderBerriesDecorator extends TreeDecorator {
    public static final MapCodec<LavenderBerriesDecorator> CODEC = Codec.floatRange(0.0F, 1.0F)
            .fieldOf("probability")
            .xmap(LavenderBerriesDecorator::new, decorator -> decorator.probability);

    private final float probability;

    public LavenderBerriesDecorator(float probability) {
        this.probability = probability;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return TreeDecoratorRegistry.LAVENDER_BERRIES.get();
    }

    @Override
    public void place(Context context) {
        RandomSource random = context.random();
        context.leaves().forEach(leaf -> {
            if (random.nextFloat() >= probability) {
                return;
            }

            BlockPos pos = leaf.below();
            if (!context.isAir(pos)) {
                return;
            }

            context.setBlock(pos, BlockRegistry.LAVENDER_BERRIES.get().defaultBlockState()
                    .setValue(LavenderBerries.BERRIES, random.nextFloat() < 0.3f));
            pos = pos.below();

            for (int length = 0; length < 4 && context.isAir(pos); length++) {
                context.setBlock(pos, BlockRegistry.LAVENDER_BERRIES_PLANT.get().defaultBlockState()
                        .setValue(LavenderBerries.BERRIES, random.nextFloat() < 0.3f));
                pos = pos.below();
            }
        });
    }
}
