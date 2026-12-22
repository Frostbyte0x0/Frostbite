package org.exodusstudio.frostbite.common.registry;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredHolder;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;
import org.exodusstudio.frostbite.common.worldgen.decorator.LavenderBerriesDecorator;

public class TreeDecoratorRegistry {
    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATOR_TYPES =
            DeferredRegister.create(BuiltInRegistries.TREE_DECORATOR_TYPE, Frostbite.MOD_ID);

    public static final DeferredHolder<TreeDecoratorType<?>, TreeDecoratorType<LavenderBerriesDecorator>> LAVENDER_BERRIES =
            TREE_DECORATOR_TYPES.register("lavender_berries",
                    () -> new TreeDecoratorType<>(LavenderBerriesDecorator.CODEC));
}
