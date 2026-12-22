package org.exodusstudio.frostbite.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.PushReaction;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredBlock;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.block.*;
import org.exodusstudio.frostbite.common.worldgen.tree.TreeGrowers;

import java.util.function.Supplier;

public class BlockRegistry {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Frostbite.MOD_ID);

    public static final DeferredBlock<Block> REINFORCED_BLACK_ICE = registerBlock("reinforced_black_ice",
            () -> new Block(BlockBehaviour.Properties.of().strength(-1f)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "reinforced_black_ice")))));
    public static final DeferredBlock<Block> REINFORCED_BLACK_ICE_RECEPTACLE = registerBlock("reinforced_black_ice_receptacle",
            () -> new ReinforcedBlackIceReceptacleBlock(BlockBehaviour.Properties.of().strength(-1f)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "reinforced_black_ice_receptacle")))));
    public static final DeferredBlock<Block> FROSTBITE_PORTAL = registerBlock("frostbite_portal",
            () -> new FrostbitePortalBlock(BlockBehaviour.Properties.of()
                    .noCollision()
                    .randomTicks()
                    .strength(-1.0F)
                    .sound(BlockSoundSets.GLASS)
                    .lightLevel(_ -> 11)
                    .pushReaction(PushReaction.IMMOVEABLE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "frostbite_portal")))));

    public static final DeferredBlock<Block> CRYSTALLITE_ORE = registerBlock("crystallite_ore",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.ANCIENT_DEBRIS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "crystallite_ore")))));

    public static final DeferredBlock<Block> SLATED_ICE = registerBlock("slated_ice",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice")))));

    public static final DeferredBlock<Block> COBBLED_SLATED_ICE = registerBlock("cobbled_slated_ice",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_ice")))));
    public static final DeferredBlock<Block> COBBLED_SLATED_ICE_STAIRS = registerBlock("cobbled_slated_ice_stairs",
            () -> new SnowableStairBlock(COBBLED_SLATED_ICE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_ice_stairs")))));
    public static final DeferredBlock<Block> COBBLED_SLATED_ICE_SLAB = registerBlock("cobbled_slated_ice_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_ice_slab")))));
    public static final DeferredBlock<Block> COBBLED_SLATED_ICE_WALL = registerBlock("cobbled_slated_ice_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_ice_wall")))));

    public static final DeferredBlock<Block> POLISHED_SLATED_ICE = registerBlock("polished_slated_ice",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_ice")))));
    public static final DeferredBlock<Block> POLISHED_SLATED_ICE_STAIRS = registerBlock("polished_slated_ice_stairs",
            () -> new SnowableStairBlock(POLISHED_SLATED_ICE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_ice_stairs")))));
    public static final DeferredBlock<Block> POLISHED_SLATED_ICE_SLAB = registerBlock("polished_slated_ice_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_ice_slab")))));
    public static final DeferredBlock<Block> POLISHED_SLATED_ICE_WALL = registerBlock("polished_slated_ice_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_ice_wall")))));

    public static final DeferredBlock<Block> SLATED_ICE_BRICKS = registerBlock("slated_ice_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_bricks")))));
    public static final DeferredBlock<Block> SLATED_ICE_BRICK_STAIRS = registerBlock("slated_ice_brick_stairs",
            () -> new SnowableStairBlock(SLATED_ICE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_brick_stairs")))));
    public static final DeferredBlock<Block> SLATED_ICE_BRICK_SLAB = registerBlock("slated_ice_brick_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_brick_slab")))));
    public static final DeferredBlock<Block> SLATED_ICE_BRICK_WALL = registerBlock("slated_ice_brick_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_brick_wall")))));

    public static final DeferredBlock<Block> SLATED_ICE_TILES = registerBlock("slated_ice_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_tiles")))));
    public static final DeferredBlock<Block> SLATED_ICE_TILE_STAIRS = registerBlock("slated_ice_tile_stairs",
            () -> new SnowableStairBlock(SLATED_ICE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_tile_stairs")))));
    public static final DeferredBlock<Block> SLATED_ICE_TILE_SLAB = registerBlock("slated_ice_tile_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_tile_slab")))));
    public static final DeferredBlock<Block> SLATED_ICE_TILE_WALL = registerBlock("slated_ice_tile_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_tile_wall")))));

    public static final DeferredBlock<Block> CHISELED_SLATED_ICE = registerBlock("chiseled_slated_ice",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "chiseled_slated_ice")))));
    public static final DeferredBlock<Block> ORNATE_SLATED_ICE = registerBlock("ornate_slated_ice",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "ornate_slated_ice")))));
    public static final DeferredBlock<Block> SLATED_ICE_PILLAR = registerBlock("slated_ice_pillar",
            () -> new PillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_DEEPSLATE).forceSolidOn()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_ice_pillar")))));

    public static final DeferredBlock<Block> SLATED_SNOW = registerBlock("slated_snow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow")))));

    public static final DeferredBlock<Block> COBBLED_SLATED_SNOW = registerBlock("cobbled_slated_snow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_snow")))));
    public static final DeferredBlock<Block> COBBLED_SLATED_SNOW_STAIRS = registerBlock("cobbled_slated_snow_stairs",
            () -> new SnowableStairBlock(COBBLED_SLATED_SNOW.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_snow_stairs")))));
    public static final DeferredBlock<Block> COBBLED_SLATED_SNOW_SLAB = registerBlock("cobbled_slated_snow_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_snow_slab")))));
    public static final DeferredBlock<Block> COBBLED_SLATED_SNOW_WALL = registerBlock("cobbled_slated_snow_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "cobbled_slated_snow_wall")))));

    public static final DeferredBlock<Block> POLISHED_SLATED_SNOW = registerBlock("polished_slated_snow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_snow")))));
    public static final DeferredBlock<Block> POLISHED_SLATED_SNOW_STAIRS = registerBlock("polished_slated_snow_stairs",
            () -> new SnowableStairBlock(POLISHED_SLATED_SNOW.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_snow_stairs")))));
    public static final DeferredBlock<Block> POLISHED_SLATED_SNOW_SLAB = registerBlock("polished_slated_snow_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_snow_slab")))));
    public static final DeferredBlock<Block> POLISHED_SLATED_SNOW_WALL = registerBlock("polished_slated_snow_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "polished_slated_snow_wall")))));

    public static final DeferredBlock<Block> SLATED_SNOW_BRICKS = registerBlock("slated_snow_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_bricks")))));
    public static final DeferredBlock<Block> SLATED_SNOW_BRICK_STAIRS = registerBlock("slated_snow_brick_stairs",
            () -> new SnowableStairBlock(SLATED_SNOW_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_brick_stairs")))));
    public static final DeferredBlock<Block> SLATED_SNOW_BRICK_SLAB = registerBlock("slated_snow_brick_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_brick_slab")))));
    public static final DeferredBlock<Block> SLATED_SNOW_BRICK_WALL = registerBlock("slated_snow_brick_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_brick_wall")))));

    public static final DeferredBlock<Block> SLATED_SNOW_TILES = registerBlock("slated_snow_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_tiles")))));
    public static final DeferredBlock<Block> SLATED_SNOW_TILE_STAIRS = registerBlock("slated_snow_tile_stairs",
            () -> new SnowableStairBlock(SLATED_SNOW_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_tile_stairs")))));
    public static final DeferredBlock<Block> SLATED_SNOW_TILE_SLAB = registerBlock("slated_snow_tile_slab",
            () -> new SnowableSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_tile_slab")))));
    public static final DeferredBlock<Block> SLATED_SNOW_TILE_WALL = registerBlock("slated_snow_tile_wall",
            () -> new SnowableWallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_tile_wall")))));

    public static final DeferredBlock<Block> CHISELED_SLATED_SNOW = registerBlock("chiseled_slated_snow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "chiseled_slated_snow")))));
    public static final DeferredBlock<Block> ORNATE_SLATED_SNOW = registerBlock("ornate_slated_snow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_DEEPSLATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "ornate_slated_snow")))));
    public static final DeferredBlock<Block> SLATED_SNOW_PILLAR = registerBlock("slated_snow_pillar",
            () -> new PillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_DEEPSLATE).forceSolidOn()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "slated_snow_pillar")))));


    public static final DeferredBlock<Block> MARBLE = registerBlock("marble",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "marble")))));
    public static final DeferredBlock<Block> CHISELED_MARBLE = registerBlock("chiseled_marble",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_QUARTZ_BLOCK)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "chiseled_marble")))));
    public static final DeferredBlock<Block> MARBLE_BRICKS = registerBlock("marble_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "marble_bricks")))));
    public static final DeferredBlock<Block> MARBLE_PILLAR = registerBlock("marble_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "marble_pillar")))));


    // MISTY WOOD
    public static final DeferredBlock<Block> MISTY_LOG = registerBlock("misty_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_log")))));
    public static final DeferredBlock<Block> FROZEN_MISTY_LOG = registerBlock("frozen_misty_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "frozen_misty_log")))));
    public static final DeferredBlock<Block> MISTY_WOOD = registerBlock("misty_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_wood")))));
    public static final DeferredBlock<Block> STRIPPED_MISTY_LOG = registerBlock("stripped_misty_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_misty_log")))));
    public static final DeferredBlock<Block> STRIPPED_MISTY_WOOD = registerBlock("stripped_misty_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_misty_wood")))));
    public static final DeferredBlock<Block> MISTY_PLANKS = registerBlock("misty_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_planks")))));
    public static final DeferredBlock<Block> MISTY_STAIRS = registerBlock("misty_stairs",
            () -> new StairBlock(MISTY_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_stairs")))));
    public static final DeferredBlock<Block> MISTY_SLAB = registerBlock("misty_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_slab")))));
    public static final DeferredBlock<Block> MISTY_FENCE = registerBlock("misty_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_fence")))));
    public static final DeferredBlock<Block> MISTY_FENCE_GATE = registerBlock("misty_fence_gate",
            () -> new FenceGateBlock(WoodType.ACACIA, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_fence_gate")))));
    public static final DeferredBlock<Block> MISTY_DOOR = registerBlock("misty_door",
            () -> new DoorBlock(BlockSetType.DEFAULT_WOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_door")))));
    public static final DeferredBlock<Block> MISTY_TRAPDOOR = registerBlock("misty_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.DEFAULT_WOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_trapdoor")))));
    public static final DeferredBlock<Block> MISTY_BUTTON = registerBlock("misty_button",
            () -> new ButtonBlock(BlockSetType.DEFAULT_WOOD, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_button")))));
    public static final DeferredBlock<Block> MISTY_LEAVES = registerBlock("misty_leaves",
            () -> new RangedLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_leaves")))));
    public static final DeferredBlock<Block> MISTY_BERRY_LEAVES = registerBlock("misty_berry_leaves",
            () -> new MistyBerryLeaves(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_berry_leaves")))));
    public static final DeferredBlock<Block> MISTY_SAPLING = registerBlock("misty_sapling",
            () -> new MistySaplingBlock(TreeGrowers.MISTY, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_sapling")))));
    public static final DeferredBlock<Block> MISTY_SIGN = registerBlock("misty_sign",
            () -> new StandingSignBlock(WoodType.ACACIA, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_sign")))));
    public static final DeferredBlock<Block> MISTY_HANGING_SIGN = registerBlock("misty_hanging_sign",
            () -> new WallHangingSignBlock(WoodType.ACACIA, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_hanging_sign")))));
    public static final DeferredBlock<Block> MISTY_GRASS = registerBlock("misty_grass",
            () -> new MistyGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_grass")))));
    public static final DeferredBlock<Block> FROZEN_DIRT = registerBlock("frozen_dirt",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "frozen_dirt")))));
    public static final DeferredBlock<Block> SNOWY_MISTY_GRASS = registerBlock("snowy_misty_grass",
            () -> new MistyGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)
                    .sound(BlockSoundSets.SNOW)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "snowy_misty_grass")))));

    // DIM WOOD
    public static final DeferredBlock<Block> DIM_LOG = registerBlock("dim_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "dim_log")))));
    public static final DeferredBlock<Block> DIM_WOOD = registerBlock("dim_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "dim_wood")))));
    public static final DeferredBlock<Block> STRIPPED_DIM_LOG = registerBlock("stripped_dim_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_dim_log")))));
    public static final DeferredBlock<Block> STRIPPED_DIM_WOOD = registerBlock("stripped_dim_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_dim_wood")))));
    public static final DeferredBlock<Block> DIM_PLANKS = registerBlock("dim_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "dim_planks")))));
    public static final DeferredBlock<Block> DIM_LEAVES = registerBlock("dim_leaves",
            () -> new RangedLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "dim_leaves")))));
    public static final DeferredBlock<Block> DIM_SAPLING = registerBlock("dim_sapling",
            () -> new SaplingBlock(TreeGrowers.DIM, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "dim_sapling")))));

    // SILVER WOOD
    public static final DeferredBlock<Block> SILVER_LOG = registerBlock("silver_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "silver_log")))));
    public static final DeferredBlock<Block> SILVER_WOOD = registerBlock("silver_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "silver_wood")))));
    public static final DeferredBlock<Block> STRIPPED_SILVER_LOG = registerBlock("stripped_silver_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_silver_log")))));
    public static final DeferredBlock<Block> STRIPPED_SILVER_WOOD = registerBlock("stripped_silver_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_silver_wood")))));
    public static final DeferredBlock<Block> SILVER_PLANKS = registerBlock("silver_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "silver_planks")))));
    public static final DeferredBlock<Block> SILVER_LEAVES = registerBlock("silver_leaves",
            () -> new RangedLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "silver_leaves")))));
    public static final DeferredBlock<Block> SILVER_SAPLING = registerBlock("silver_sapling",
            () -> new SaplingBlock(TreeGrowers.SILVER, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "silver_sapling")))));

    // CHARM WOOD
    public static final DeferredBlock<Block> CHARM_LOG = registerBlock("charm_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "charm_log")))));
    public static final DeferredBlock<Block> CHARM_WOOD = registerBlock("charm_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "charm_wood")))));
    public static final DeferredBlock<Block> STRIPPED_CHARM_LOG = registerBlock("stripped_charm_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_charm_log")))));
    public static final DeferredBlock<Block> STRIPPED_CHARM_WOOD = registerBlock("stripped_charm_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_charm_wood")))));
    public static final DeferredBlock<Block> CHARM_PLANKS = registerBlock("charm_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "charm_planks")))));
    public static final DeferredBlock<Block> CHARM_LEAVES = registerBlock("charm_leaves",
            () -> new RangedLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "charm_leaves")))));
    public static final DeferredBlock<Block> FLOWERING_CHARM_LEAVES = registerBlock("flowering_charm_leaves",
            () -> new RangedLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "flowering_charm_leaves")))));
    public static final DeferredBlock<Block> CHARM_SAPLING = registerBlock("charm_sapling",
            () -> new SaplingBlock(TreeGrowers.CHARM, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "charm_sapling")))));

    // MOSSY CHARM WOOD
    public static final DeferredBlock<Block> MOSSY_CHARM_LOG = registerBlock("mossy_charm_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "mossy_charm_log")))));
    public static final DeferredBlock<Block> MOSSY_CHARM_WOOD = registerBlock("mossy_charm_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "mossy_charm_wood")))));
    public static final DeferredBlock<Block> MOSSY_STRIPPED_CHARM_LOG = registerBlock("mossy_stripped_charm_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "mossy_stripped_charm_log")))));
    public static final DeferredBlock<Block> MOSSY_STRIPPED_CHARM_WOOD = registerBlock("mossy_stripped_charm_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "mossy_stripped_charm_wood")))));
    public static final DeferredBlock<Block> MOSSY_CHARM_PLANKS = registerBlock("mossy_charm_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "mossy_charm_planks")))));

    // LAVENDER WOOD
    public static final DeferredBlock<Block> LAVENDER_LOG = registerBlock("lavender_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_log")))));
    public static final DeferredBlock<Block> LAVENDER_WOOD = registerBlock("lavender_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_wood")))));
    public static final DeferredBlock<Block> STRIPPED_LAVENDER_LOG = registerBlock("stripped_lavender_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_lavender_log")))));
    public static final DeferredBlock<Block> STRIPPED_LAVENDER_WOOD = registerBlock("stripped_lavender_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_lavender_wood")))));
    public static final DeferredBlock<Block> LAVENDER_PLANKS = registerBlock("lavender_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_planks")))));
    public static final DeferredBlock<Block> LAVENDER_LEAVES = registerBlock("lavender_leaves",
            () -> new LavenderLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_leaves")))));
    public static final DeferredBlock<Block> LAVENDER_BERRIES = registerFoodBlock("lavender_berries",
            () -> new LavenderBerriesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAVE_VINES)
                    .lightLevel(CaveVines.emission(10))
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_berries")))),
            FoodRegistry.LAVENDER_BERRIES);
    public static final DeferredBlock<Block> LAVENDER_BERRIES_PLANT = BLOCKS.register("lavender_berries_plant",
            () -> new LavenderBerriesPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAVE_VINES_PLANT)
                    .lightLevel(CaveVines.emission(10))
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_berries_plant")))));
    public static final DeferredBlock<Block> LAVENDER_SAPLING = registerBlock("lavender_sapling",
            () -> new SaplingBlock(TreeGrowers.LAVENDER, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lavender_sapling")))));

    // SHINNING CEDAR WOOD
    public static final DeferredBlock<Block> SHINNING_CEDAR_LOG = registerBlock("shinning_cedar_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "shinning_cedar_log")))));
    public static final DeferredBlock<Block> SHINNING_CEDAR_WOOD = registerBlock("shinning_cedar_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "shinning_cedar_wood")))));
    public static final DeferredBlock<Block> STRIPPED_SHINNING_CEDAR_LOG = registerBlock("stripped_shinning_cedar_log",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_shinning_cedar_log")))));
    public static final DeferredBlock<Block> STRIPPED_SHINNING_CEDAR_WOOD = registerBlock("stripped_shinning_cedar_wood",
            () -> new FrostbiteWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stripped_shinning_cedar_wood")))));
    public static final DeferredBlock<Block> SHINNING_CEDAR_PLANKS = registerBlock("shinning_cedar_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "shinning_cedar_planks")))));
    public static final DeferredBlock<Block> SHINNING_CEDAR_LEAVES = registerBlock("shinning_cedar_leaves",
            () -> new RangedLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).lightLevel(_ -> 10)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "shinning_cedar_leaves")))));
    public static final DeferredBlock<Block> SHINNING_CEDAR_SAPLING = registerBlock("shinning_cedar_sapling",
            () -> new SaplingBlock(TreeGrowers.CHARM, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "shinning_cedar_sapling")))));

    public static final DeferredBlock<HorizontalDirectionalBlock> WEAVING_TABLE = registerBlock("weaving_table",
            () -> new WeavingTable(BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "weaving_table")))));
    public static final DeferredBlock<HorizontalDirectionalBlock> CONTRACT_TABLE = registerBlock("contract_table",
            () -> new ContractTable(BlockBehaviour.Properties.of().strength(10f)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "contract_table")))));


    public static final DeferredBlock<Block> SMALL_HEATER_BLOCK = registerBlock("small_heater",
            () -> new HeaterBlock(BlockBehaviour.Properties.of()
                    .strength(10f)
                    .lightLevel(_ -> 5)
                    .setId(ResourceKey.create(Registries.BLOCK,
                            Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "small_heater"))), 6, 5));
    public static final DeferredBlock<Block> MEDIUM_HEATER_BLOCK = registerBlock("medium_heater",
            () -> new HeaterBlock(BlockBehaviour.Properties.of()
                    .strength(10f)
                    .lightLevel(_ -> 10)
                    .setId(ResourceKey.create(Registries.BLOCK,
                            Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "medium_heater"))), 12, 10));
    public static final DeferredBlock<Block> BIG_HEATER_BLOCK = registerBlock("big_heater",
            () -> new HeaterBlock(BlockBehaviour.Properties.of()
                    .strength(10f)
                    .lightLevel(_ -> 15)
                    .setId(ResourceKey.create(Registries.BLOCK,
                            Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "big_heater"))), 20, 10));

    public static final DeferredBlock<Block> LODESTAR = registerBlock("lodestar",
            () -> new LodestarBlock(BlockBehaviour.Properties.of().strength(10f)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "lodestar"))).noOcclusion()));

    public static final DeferredBlock<Block> STONE_LANTERN = registerBlock("stone_lantern",
            () -> new StoneLantern(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL)
                    .lightLevel((_) -> 7)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "stone_lantern")))));
    public static final DeferredBlock<Block> FROZEN_STONE_LANTERN = registerBlock("frozen_stone_lantern",
            () -> new StoneLantern(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL)
                    .lightLevel((_) -> 7)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "frozen_stone_lantern")))));

    public static final DeferredBlock<Block> GIANT_REED = registerBlock("giant_reed",
            () -> new TallFlowerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ROSE_BUSH).noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "giant_reed")))));
    public static final DeferredBlock<Block> CHILLI_PEPPER_PLANT = registerBlock("chilli_pepper_plant",
            () -> new ChilliPepperPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)
                    .randomTicks()
                    .noCollision()
                    .sound(BlockSoundSets.SWEET_BERRY_BUSH)
                    .pushReaction(PushReaction.POPPED)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "chilli_pepper_plant")))));


    public static final DeferredBlock<Block> MISTY_TALL_GRASS = registerBlock("misty_tall_grass",
            () -> new FrostbiteTallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "misty_tall_grass")))));
    public static final DeferredBlock<Block> GLIMMERING_BUSH = registerBlock("glimmering_bush",
            () -> new FrostbiteTallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "glimmering_bush")))));
    public static final DeferredBlock<Block> GRASSY_GLIMMERING_BUSH = registerBlock("grassy_glimmering_bush",
            () -> new FrostbiteTallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "grassy_glimmering_bush")))));
    public static final DeferredBlock<Block> SNOWY_FERN = registerBlock("snowy_fern",
            () -> new FrostbiteTallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "snowy_fern")))));

    public static final DeferredBlock<Block> ICE_CORE = registerBlock("ice_core",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "ice_core")))));

    public static final DeferredBlock<Block> GUARDING_RUNE = registerBlock("guarding_rune",
            () -> new GuardingRuneBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)
                    .strength(-1, 1200)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "guarding_rune")))));
    public static final DeferredBlock<Block> CHALLENGE_RUNE = registerBlock("challenge_rune",
            () -> new ChallengeRuneBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)
                    .strength(-1, 1200)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "challenge_rune")))));

    public static final DeferredBlock<Block> BRAZIER = registerBlock("brazier",
            () -> new BrazierBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)
                    .lightLevel((b) -> b.getValue(BlockStateProperties.LIT) ? 15 : 0)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "brazier"))), 3));
    public static final DeferredBlock<Block> SOUL_BRAZIER = registerBlock("soul_brazier",
            () -> new BrazierBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)
                    .lightLevel((b) -> b.getValue(BlockStateProperties.LIT) ? 15 : 0)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "soul_brazier"))), 3));

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static <T extends Block> DeferredBlock<T> registerFoodBlock(String name, Supplier<T> block, net.minecraft.world.food.FoodProperties food) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        ItemRegistry.ITEMS.register(name, id -> new BlockItem(toReturn.get(), new Item.Properties()
                .food(food)
                .setId(ResourceKey.create(Registries.ITEM, id))));
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ItemRegistry.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, name)))));
    }
}
