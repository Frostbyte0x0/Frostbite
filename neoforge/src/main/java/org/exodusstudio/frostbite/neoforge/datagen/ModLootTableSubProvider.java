package org.exodusstudio.frostbite.neoforge.datagen;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.exodusstudio.frostbite.common.registry.BlockRegistry;

import java.util.List;
import java.util.Set;

public class ModLootTableSubProvider extends BlockLootSubProvider {
    public ModLootTableSubProvider(Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected void generate() {
        dropSelf(BlockRegistry.MISTY_LOG.get());
        dropSelf(BlockRegistry.MISTY_WOOD.get());
        dropSelf(BlockRegistry.STRIPPED_MISTY_LOG.get());
        dropSelf(BlockRegistry.STRIPPED_MISTY_WOOD.get());
        dropSelf(BlockRegistry.MISTY_PLANKS.get());
        dropSelf(BlockRegistry.MISTY_STAIRS.get());
        dropSelf(BlockRegistry.MISTY_SLAB.get());
        dropSelf(BlockRegistry.MISTY_FENCE.get());
        dropSelf(BlockRegistry.MISTY_FENCE_GATE.get());
        dropSelf(BlockRegistry.MISTY_DOOR.get());
        dropSelf(BlockRegistry.MISTY_TRAPDOOR.get());
        dropSelf(BlockRegistry.MISTY_PRESSURE_PLATE.get());
        dropSelf(BlockRegistry.MISTY_BUTTON.get());
        dropSelf(BlockRegistry.MISTY_SHELF.get());
        dropSelf(BlockRegistry.MISTY_SIGN.get());
        dropSelf(BlockRegistry.MISTY_HANGING_SIGN.get());

        dropSelf(BlockRegistry.CHARM_LOG.get());
        dropSelf(BlockRegistry.CHARM_WOOD.get());
        dropSelf(BlockRegistry.STRIPPED_CHARM_LOG.get());
        dropSelf(BlockRegistry.STRIPPED_CHARM_WOOD.get());
        dropSelf(BlockRegistry.CHARM_PLANKS.get());
        dropSelf(BlockRegistry.CHARM_STAIRS.get());
        dropSelf(BlockRegistry.CHARM_SLAB.get());
        dropSelf(BlockRegistry.CHARM_FENCE.get());
        dropSelf(BlockRegistry.CHARM_FENCE_GATE.get());
        dropSelf(BlockRegistry.CHARM_DOOR.get());
        dropSelf(BlockRegistry.CHARM_TRAPDOOR.get());
        dropSelf(BlockRegistry.CHARM_PRESSURE_PLATE.get());
        dropSelf(BlockRegistry.CHARM_BUTTON.get());
        dropSelf(BlockRegistry.CHARM_SHELF.get());
        dropSelf(BlockRegistry.CHARM_SIGN.get());
        dropSelf(BlockRegistry.CHARM_HANGING_SIGN.get());

        dropSelf(BlockRegistry.LAVENDER_LOG.get());
        dropSelf(BlockRegistry.LAVENDER_WOOD.get());
        dropSelf(BlockRegistry.STRIPPED_LAVENDER_LOG.get());
        dropSelf(BlockRegistry.STRIPPED_LAVENDER_WOOD.get());
        dropSelf(BlockRegistry.LAVENDER_PLANKS.get());
        dropSelf(BlockRegistry.LAVENDER_STAIRS.get());
        dropSelf(BlockRegistry.LAVENDER_SLAB.get());
        dropSelf(BlockRegistry.LAVENDER_FENCE.get());
        dropSelf(BlockRegistry.LAVENDER_FENCE_GATE.get());
        dropSelf(BlockRegistry.LAVENDER_DOOR.get());
        dropSelf(BlockRegistry.LAVENDER_TRAPDOOR.get());
        dropSelf(BlockRegistry.LAVENDER_PRESSURE_PLATE.get());
        dropSelf(BlockRegistry.LAVENDER_BUTTON.get());
        dropSelf(BlockRegistry.LAVENDER_SHELF.get());
        dropSelf(BlockRegistry.LAVENDER_SIGN.get());
        dropSelf(BlockRegistry.LAVENDER_HANGING_SIGN.get());



        dropOther(BlockRegistry.SLATED_ICE.get(), BlockRegistry.COBBLED_SLATED_ICE.asItem());
        dropSelf(BlockRegistry.COBBLED_SLATED_ICE.get());
        dropSelf(BlockRegistry.COBBLED_SLATED_ICE_STAIRS.get());
        dropSelf(BlockRegistry.COBBLED_SLATED_ICE_SLAB.get());
        dropSelf(BlockRegistry.COBBLED_SLATED_ICE_WALL.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_ICE.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_ICE_STAIRS.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_ICE_SLAB.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_ICE_WALL.get());
        dropSelf(BlockRegistry.SLATED_ICE_BRICKS.get());
        dropSelf(BlockRegistry.SLATED_ICE_BRICK_STAIRS.get());
        dropSelf(BlockRegistry.SLATED_ICE_BRICK_SLAB.get());
        dropSelf(BlockRegistry.SLATED_ICE_BRICK_WALL.get());
        dropSelf(BlockRegistry.SLATED_ICE_TILES.get());
        dropSelf(BlockRegistry.SLATED_ICE_TILE_STAIRS.get());
        dropSelf(BlockRegistry.SLATED_ICE_TILE_SLAB.get());
        dropSelf(BlockRegistry.SLATED_ICE_TILE_WALL.get());
        dropSelf(BlockRegistry.CHISELED_SLATED_ICE.get());
        dropSelf(BlockRegistry.ORNATE_SLATED_ICE.get());
        dropSelf(BlockRegistry.SLATED_ICE_PILLAR.get());



        dropOther(BlockRegistry.SLATED_SNOW.get(), BlockRegistry.COBBLED_SLATED_SNOW.asItem());

        dropSelf(BlockRegistry.COBBLED_SLATED_SNOW.get());
        dropSelf(BlockRegistry.COBBLED_SLATED_SNOW_STAIRS.get());
        dropSelf(BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get());
        dropSelf(BlockRegistry.COBBLED_SLATED_SNOW_WALL.get());

        dropSelf(BlockRegistry.POLISHED_SLATED_SNOW.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_SNOW_STAIRS.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_SNOW_SLAB.get());
        dropSelf(BlockRegistry.POLISHED_SLATED_SNOW_WALL.get());

        dropSelf(BlockRegistry.SLATED_SNOW_BRICKS.get());
        dropSelf(BlockRegistry.SLATED_SNOW_BRICK_STAIRS.get());
        dropSelf(BlockRegistry.SLATED_SNOW_BRICK_SLAB.get());
        dropSelf(BlockRegistry.SLATED_SNOW_BRICK_WALL.get());

        dropSelf(BlockRegistry.SLATED_SNOW_TILES.get());
        dropSelf(BlockRegistry.SLATED_SNOW_TILE_STAIRS.get());
        dropSelf(BlockRegistry.SLATED_SNOW_TILE_SLAB.get());
        dropSelf(BlockRegistry.SLATED_SNOW_TILE_WALL.get());

        dropSelf(BlockRegistry.CHISELED_SLATED_SNOW.get());
        dropSelf(BlockRegistry.ORNATE_SLATED_SNOW.get());
        dropSelf(BlockRegistry.SLATED_SNOW_PILLAR.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return List.of(
                BlockRegistry.MISTY_LOG.get(),
                BlockRegistry.MISTY_WOOD.get(),
                BlockRegistry.STRIPPED_MISTY_LOG.get(),
                BlockRegistry.STRIPPED_MISTY_WOOD.get(),
                BlockRegistry.MISTY_PLANKS.get(),
                BlockRegistry.MISTY_STAIRS.get(),
                BlockRegistry.MISTY_SLAB.get(),
                BlockRegistry.MISTY_FENCE.get(),
                BlockRegistry.MISTY_FENCE_GATE.get(),
                BlockRegistry.MISTY_DOOR.get(),
                BlockRegistry.MISTY_TRAPDOOR.get(),
                BlockRegistry.MISTY_PRESSURE_PLATE.get(),
                BlockRegistry.MISTY_BUTTON.get(),
                BlockRegistry.MISTY_SHELF.get(),
                BlockRegistry.MISTY_SIGN.get(),
                BlockRegistry.MISTY_HANGING_SIGN.get(),

                BlockRegistry.CHARM_LOG.get(),
                BlockRegistry.CHARM_WOOD.get(),
                BlockRegistry.STRIPPED_CHARM_LOG.get(),
                BlockRegistry.STRIPPED_CHARM_WOOD.get(),
                BlockRegistry.CHARM_PLANKS.get(),
                BlockRegistry.CHARM_STAIRS.get(),
                BlockRegistry.CHARM_SLAB.get(),
                BlockRegistry.CHARM_FENCE.get(),
                BlockRegistry.CHARM_FENCE_GATE.get(),
                BlockRegistry.CHARM_DOOR.get(),
                BlockRegistry.CHARM_TRAPDOOR.get(),
                BlockRegistry.CHARM_PRESSURE_PLATE.get(),
                BlockRegistry.CHARM_BUTTON.get(),
                BlockRegistry.CHARM_SHELF.get(),
                BlockRegistry.CHARM_SIGN.get(),
                BlockRegistry.CHARM_HANGING_SIGN.get(),

                BlockRegistry.LAVENDER_LOG.get(),
                BlockRegistry.LAVENDER_WOOD.get(),
                BlockRegistry.STRIPPED_LAVENDER_LOG.get(),
                BlockRegistry.STRIPPED_LAVENDER_WOOD.get(),
                BlockRegistry.LAVENDER_PLANKS.get(),
                BlockRegistry.LAVENDER_STAIRS.get(),
                BlockRegistry.LAVENDER_SLAB.get(),
                BlockRegistry.LAVENDER_FENCE.get(),
                BlockRegistry.LAVENDER_FENCE_GATE.get(),
                BlockRegistry.LAVENDER_DOOR.get(),
                BlockRegistry.LAVENDER_TRAPDOOR.get(),
                BlockRegistry.LAVENDER_PRESSURE_PLATE.get(),
                BlockRegistry.LAVENDER_BUTTON.get(),
                BlockRegistry.LAVENDER_SHELF.get(),
                BlockRegistry.LAVENDER_SIGN.get(),
                BlockRegistry.LAVENDER_HANGING_SIGN.get(),

                BlockRegistry.SLATED_ICE.get(),
                BlockRegistry.COBBLED_SLATED_ICE.get(),
                BlockRegistry.COBBLED_SLATED_ICE_STAIRS.get(),
                BlockRegistry.COBBLED_SLATED_ICE_SLAB.get(),
                BlockRegistry.COBBLED_SLATED_ICE_WALL.get(),
                BlockRegistry.POLISHED_SLATED_ICE.get(),
                BlockRegistry.POLISHED_SLATED_ICE_STAIRS.get(),
                BlockRegistry.POLISHED_SLATED_ICE_SLAB.get(),
                BlockRegistry.POLISHED_SLATED_ICE_WALL.get(),
                BlockRegistry.SLATED_ICE_BRICKS.get(),
                BlockRegistry.SLATED_ICE_BRICK_STAIRS.get(),
                BlockRegistry.SLATED_ICE_BRICK_SLAB.get(),
                BlockRegistry.SLATED_ICE_BRICK_WALL.get(),
                BlockRegistry.SLATED_ICE_TILES.get(),
                BlockRegistry.SLATED_ICE_TILE_STAIRS.get(),
                BlockRegistry.SLATED_ICE_TILE_SLAB.get(),
                BlockRegistry.SLATED_ICE_TILE_WALL.get(),
                BlockRegistry.CHISELED_SLATED_ICE.get(),
                BlockRegistry.ORNATE_SLATED_ICE.get(),
                BlockRegistry.SLATED_ICE_PILLAR.get(),

                BlockRegistry.SLATED_SNOW.get(),
                BlockRegistry.COBBLED_SLATED_SNOW.get(),
                BlockRegistry.COBBLED_SLATED_SNOW_STAIRS.get(),
                BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get(),
                BlockRegistry.COBBLED_SLATED_SNOW_WALL.get(),
                BlockRegistry.POLISHED_SLATED_SNOW.get(),
                BlockRegistry.POLISHED_SLATED_SNOW_STAIRS.get(),
                BlockRegistry.POLISHED_SLATED_SNOW_SLAB.get(),
                BlockRegistry.POLISHED_SLATED_SNOW_WALL.get(),
                BlockRegistry.SLATED_SNOW_BRICKS.get(),
                BlockRegistry.SLATED_SNOW_BRICK_STAIRS.get(),
                BlockRegistry.SLATED_SNOW_BRICK_SLAB.get(),
                BlockRegistry.SLATED_SNOW_BRICK_WALL.get(),
                BlockRegistry.SLATED_SNOW_TILES.get(),
                BlockRegistry.SLATED_SNOW_TILE_STAIRS.get(),
                BlockRegistry.SLATED_SNOW_TILE_SLAB.get(),
                BlockRegistry.SLATED_SNOW_TILE_WALL.get(),
                BlockRegistry.CHISELED_SLATED_SNOW.get(),
                BlockRegistry.ORNATE_SLATED_SNOW.get(),
                BlockRegistry.SLATED_SNOW_PILLAR.get()
        );
    }
}
