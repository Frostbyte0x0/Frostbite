package org.exodusstudio.frostbite.common.worldgen.tree;

import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;
import org.exodusstudio.frostbite.common.registry.ConfiguredFeatureRegistry;

public class TreeGrowers {
    public static final TreeGrower MISTY = new TreeGrower(
            WeightedList.of(ConfiguredFeatureRegistry.MISTY_KEY), WeightedList.of(ConfiguredFeatureRegistry.MEGA_MISTY_KEY), WeightedList.of(),
            ConfiguredFeatureRegistry.MISTY_KEY);

    public static final TreeGrower DIM = new TreeGrower(
            WeightedList.of(ConfiguredFeatureRegistry.DIM_KEY), WeightedList.of(), WeightedList.of(), ConfiguredFeatureRegistry.DIM_KEY);

    public static final TreeGrower SILVER = new TreeGrower(
            WeightedList.of(ConfiguredFeatureRegistry.SILVER_KEY), WeightedList.of(), WeightedList.of(), ConfiguredFeatureRegistry.SILVER_KEY);

    public static final TreeGrower CHARM = new TreeGrower(
            WeightedList.of(ConfiguredFeatureRegistry.CHARM_KEY), WeightedList.of(), WeightedList.of(), ConfiguredFeatureRegistry.CHARM_KEY);

    public static final TreeGrower LAVENDER = new TreeGrower(
            WeightedList.of(ConfiguredFeatureRegistry.LAVENDER_KEY), WeightedList.of(), WeightedList.of(), ConfiguredFeatureRegistry.LAVENDER_KEY);
}
