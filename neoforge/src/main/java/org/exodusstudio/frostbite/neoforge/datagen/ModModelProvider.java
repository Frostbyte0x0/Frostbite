package org.exodusstudio.frostbite.neoforge.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.registry.BlockRegistry;
import org.exodusstudio.frostbite.common.registry.ItemRegistry;

import java.util.stream.Collectors;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
//        for (Block b : BlockRegistry.BLOCKS.getEntries().stream().toList().stream().map(h -> h.asOptional().orElseThrow()).collect(Collectors.toSet())) {
//            if ((
//                    b.getName().getString().contains("charm") ||
//                    b.getName().getString().contains("lavender") ||
//                    b.getName().getString().contains("misty")
//            )
//                    && !b.getDescriptionId().contains("leaves")
//                    && !b.getDescriptionId().contains("sapling")
//                    && !b.getDescriptionId().equals("block.frostbite.misty_tall_grass")
//                    && !b.getDescriptionId().equals("block.frostbite.frozen_misty_log")
//                    && !b.getDescriptionId().equals("block.frostbite.lavender_berries")
//                    && !b.getDescriptionId().equals("block.frostbite.snowy_misty_grass")
//                    && !b.getDescriptionId().equals("block.frostbite.lavender_berries_plant")
//                    && !b.getDescriptionId().equals("block.frostbite.misty_grass")
//            ) continue;
//            Frostbite.LOGGER.info(b.getName().getString() + ": " + b.getDescriptionId());
//            blockModels.family(b);
//
//        }
//
//        for (Item i : ItemRegistry.ITEMS.getEntries().stream().toList().stream().map(h -> h.asOptional().orElseThrow()).collect(Collectors.toSet())) {
//            if ((
//                    i.getDescriptionId().contains("charm") ||
//                            i.getDescriptionId().contains("lavender") ||
//                            i.getDescriptionId().contains("misty")
//            )
//                    && !i.getDescriptionId().contains("leaves")
//                    && !i.getDescriptionId().contains("sapling")
//                    && !i.getDescriptionId().equals("block.frostbite.misty_tall_grass")
//                    && !i.getDescriptionId().equals("block.frostbite.frozen_misty_log")
//                    && !i.getDescriptionId().equals("block.frostbite.lavender_berries")
//                    && !i.getDescriptionId().equals("block.frostbite.snowy_misty_grass")
//                    && !i.getDescriptionId().equals("block.frostbite.lavender_berries_plant")
//                    && !i.getDescriptionId().equals("block.frostbite.misty_grass")
//            ) continue;
//            itemModels.generateFlatItem(i, ModelTemplates.FLAT_ITEM);
//        }
//
//        blockModels.family(BlockRegistry.MISTY_PLANKS.get())
//                .fullBlock(BlockRegistry.MISTY_LOG.get(), ModelTemplates.CUBE_COLUMN)
//                .fullBlock(BlockRegistry.MISTY_WOOD.get(), ModelTemplates.CUBE_ALL)
//                .fullBlock(BlockRegistry.STRIPPED_MISTY_LOG.get(), ModelTemplates.CUBE_COLUMN)
//                .fullBlock(BlockRegistry.STRIPPED_MISTY_WOOD.get(), ModelTemplates.CUBE_ALL)
//                .stairs(BlockRegistry.MISTY_STAIRS.get())
//                .slab(BlockRegistry.MISTY_SLAB.get())
//                .fence(BlockRegistry.MISTY_FENCE.get())
//                .fenceGate(BlockRegistry.MISTY_FENCE_GATE.get())
//                .door(BlockRegistry.MISTY_DOOR.get())
//                .pressurePlate(BlockRegistry.MISTY_PRESSURE_PLATE.get())
//                .button(BlockRegistry.MISTY_BUTTON.get())
//                .sign(BlockRegistry.MISTY_SIGN.get())
//                .hangingSign(BlockRegistry.MISTY_HANGING_SIGN.get())
//                .trapdoor(BlockRegistry.MISTY_TRAPDOOR.get());
//
//        blockModels.createShelf(BlockRegistry.MISTY_SHELF.get(), BlockRegistry.MISTY_SHELF.get());
//        makeSign(BlockRegistry.MISTY_SIGN.get(), BlockRegistry.MISTY_WALL_SIGN.get(), BlockRegistry.MISTY_WOOD.get(), blockModels);
//        makeHangingSign(BlockRegistry.MISTY_HANGING_SIGN.get(), BlockRegistry.MISTY_WALL_HANGING_SIGN.get(), BlockRegistry.MISTY_WOOD.get(), blockModels);
//
//        blockModels.family(BlockRegistry.CHARM_PLANKS.get())
//                .fullBlock(BlockRegistry.CHARM_LOG.get(), ModelTemplates.CUBE_COLUMN)
//                .fullBlock(BlockRegistry.CHARM_WOOD.get(), ModelTemplates.CUBE_ALL)
//                .fullBlock(BlockRegistry.STRIPPED_CHARM_LOG.get(), ModelTemplates.CUBE_COLUMN)
//                .fullBlock(BlockRegistry.STRIPPED_CHARM_WOOD.get(), ModelTemplates.CUBE_ALL)
////                .fullBlock(BlockRegistry.CHARM_PLANKS.get(), ModelTemplates.CUBE_ALL)
//                .stairs(BlockRegistry.CHARM_STAIRS.get())
//                .slab(BlockRegistry.CHARM_SLAB.get())
//                .fence(BlockRegistry.CHARM_FENCE.get())
//                .fenceGate(BlockRegistry.CHARM_FENCE_GATE.get())
//                .door(BlockRegistry.CHARM_DOOR.get())
//                .pressurePlate(BlockRegistry.CHARM_PRESSURE_PLATE.get())
//                .button(BlockRegistry.CHARM_BUTTON.get())
////                .sign(BlockRegistry.CHARM_SIGN.get())
////                .hangingSign(BlockRegistry.CHARM_HANGING_SIGN.get())
//                .trapdoor(BlockRegistry.CHARM_TRAPDOOR.get());
//
//        blockModels.createShelf(BlockRegistry.CHARM_SHELF.get(), BlockRegistry.CHARM_SHELF.get());
//        makeSign(BlockRegistry.CHARM_SIGN.get(), BlockRegistry.CHARM_WALL_SIGN.get(), BlockRegistry.CHARM_WOOD.get(), blockModels);
//        makeHangingSign(BlockRegistry.CHARM_HANGING_SIGN.get(), BlockRegistry.CHARM_WALL_HANGING_SIGN.get(), BlockRegistry.CHARM_WOOD.get(), blockModels);
//
//        blockModels.family(BlockRegistry.LAVENDER_PLANKS.get())
//                .fullBlock(BlockRegistry.LAVENDER_LOG.get(), ModelTemplates.CUBE_COLUMN)
//                .fullBlock(BlockRegistry.LAVENDER_WOOD.get(), ModelTemplates.CUBE_ALL)
//                .fullBlock(BlockRegistry.STRIPPED_LAVENDER_LOG.get(), ModelTemplates.CUBE_COLUMN)
//                .fullBlock(BlockRegistry.STRIPPED_LAVENDER_WOOD.get(), ModelTemplates.CUBE_ALL)
////                .fullBlock(BlockRegistry.LAVENDER_PLANKS.get(), ModelTemplates.CUBE_ALL)
//                .stairs(BlockRegistry.LAVENDER_STAIRS.get())
//                .slab(BlockRegistry.LAVENDER_SLAB.get())
//                .fence(BlockRegistry.LAVENDER_FENCE.get())
//                .fenceGate(BlockRegistry.LAVENDER_FENCE_GATE.get())
//                .door(BlockRegistry.LAVENDER_DOOR.get())
//                .pressurePlate(BlockRegistry.LAVENDER_PRESSURE_PLATE.get())
//                .button(BlockRegistry.LAVENDER_BUTTON.get())
////                .sign(BlockRegistry.LAVENDER_SIGN.get())
////                .hangingSign(BlockRegistry.LAVENDER_HANGING_SIGN.get())
//                .trapdoor(BlockRegistry.LAVENDER_TRAPDOOR.get());
//
//        blockModels.createShelf(BlockRegistry.LAVENDER_SHELF.get(), BlockRegistry.LAVENDER_SHELF.get());
//        makeSign(BlockRegistry.LAVENDER_SIGN.get(), BlockRegistry.LAVENDER_WALL_SIGN.get(), BlockRegistry.LAVENDER_WOOD.get(), blockModels);
//        makeHangingSign(BlockRegistry.LAVENDER_HANGING_SIGN.get(), BlockRegistry.LAVENDER_WALL_HANGING_SIGN.get(), BlockRegistry.LAVENDER_WOOD.get(), blockModels);



//        for (Item i : ItemRegistry.ITEMS.getEntries().stream().toList().stream().map(h -> h.asOptional().orElseThrow()).collect(Collectors.toSet())) {
//            if ((i.getDescriptionId().contains("charm") || i.getDescriptionId().contains("lavender") || i.getDescriptionId().contains("misty"))
//                    && !i.getDescriptionId().equals("item.misty_tall_grass")
//            ) continue;
//            itemModels.generateFlatItem(i, ModelTemplates.FLAT_ITEM);
//        }
//
//
//        for (Block b : BlockRegistry.BLOCKS.getEntries().stream().toList().stream().map(h -> h.asOptional().orElseThrow()).collect(Collectors.toSet())) {
//            if (b.getName().getString().contains("charm") || b.getName().getString().contains("lavender") || b.getName().getString().contains("misty")
//                    && !b.getDescriptionId().equals("block.frostbite.misty_tall_grass")
//            ) continue;
//            Identifier modelLoc = TexturedModel.CUBE.create(b, blockModels.modelOutput);
//
//
//            blockModels.blockStateOutput.accept(
//                    MultiVariantGenerator.dispatch(
//                            b,
//                            new MultiVariant(
//                                    WeightedList.of(
//                                            new Weighted<>(
//                                                    // Set model
//                                                    new Variant(modelLoc)
//                                                            // Set rotations around the x and y axes
//                                                            .with(VariantMutator.X_ROT.withValue(Quadrant.R90))
//                                                            .with(VariantMutator.Y_ROT.withValue(Quadrant.R180))
//                                                            // Set a uvlock
//                                                            .with(VariantMutator.UV_LOCK.withValue(true)),
//                                                    // Set a weight
//                                                    5
//                                            ).value()
//                                    )
//                            )
//                    )
//            );
//        }

//
//        // Add one or multiple models based on the block state properties
//        blockModels.blockStateOutput.accept(
//                MultiVariantGenerator.dispatch(
//                        slatedSnowBricks,
//                        // Create the basic multi-variant
//                        BlockModelGenerators.variant(variant)
//                ).with(
//                        // Apply a property dispatch
//                        // Will mutate the variant based on the provided mutators
//                        PropertyDispatch.modify(BlockStateProperties.AXIS)
//                                .select(Direction.Axis.Y, BlockModelGenerators.NOP)
//                                .select(Direction.Axis.Z, BlockModelGenerators.X_ROT_90)
//                                .select(Direction.Axis.X, BlockModelGenerators.X_ROT_90.then(BlockModelGenerators.Y_ROT_90))
//                )
//        );
//
//        // Generate a multipart
//        blockModels.blockStateOutput.accept(
//                MultiPartGenerator.multiPart(slatedSnowBricks)
//                        // Provide the base model
//                        .with(BlockModelGenerators.variant(variant))
//                        // Add conditions for variant to appear
//                        .with(
//                                // Add conditions to apply
//                                new CombinedCondition(
//                                        CombinedCondition.Operation.OR,
//                                        List.of(
//                                                // Where at least one of the conditions are true
//                                                BlockModelGenerators.condition().term(BlockStateProperties.FACING, Direction.NORTH, Direction.SOUTH),
//                                                // Can nest as many conditions or groups as necessary
//        new CombinedCondition(
//                CombinedCondition.Operation.AND,
//                List.of(
//                        BlockModelGenerators.condition().term(BlockStateProperties.FACING, Direction.NORTH)
//                )
//        )
//                        )
//                    ),
//        // Supply variant to mutate
//        BlockModelGenerators.variant(variant)
//                )
//        );
    }

    public static void makeHangingSign(Block hangingSign, Block wallSign, Block baseBlock, BlockModelGenerators blockModels) {
        TextureMapping mapping = (new TextureMapping()).put(TextureSlot.ALL, TextureMapping.getBlockTexture(hangingSign)).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(baseBlock));
        blockModels.blockStateOutput.accept(BlockModelGenerators.createHangingSign(hangingSign, BlockModelGenerators.plainVariant(ModelTemplates.HANGING_SIGN_ROT_0.create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_0"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.HANGING_SIGN_ROT_1.create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_1"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.HANGING_SIGN_ROT_2.create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_2"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.HANGING_SIGN_ROT_3.create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_3"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.ATTACHED_HANGING_SIGN_ROT_0.create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_0"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.ATTACHED_HANGING_SIGN_ROT_1.create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_1"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.ATTACHED_HANGING_SIGN_ROT_2.create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_2"), mapping, blockModels.modelOutput)), BlockModelGenerators.plainVariant(ModelTemplates.ATTACHED_HANGING_SIGN_ROT_3.create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_3"), mapping, blockModels.modelOutput))));
        MultiVariant wallModel = BlockModelGenerators.plainVariant(ModelTemplates.WALL_HANGING_SIGN.create(wallSign, mapping, blockModels.modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(wallSign, wallModel).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));
        blockModels.registerSimpleFlatItemModel(hangingSign.asItem());
    }

    public static void makeSign(Block sign, Block wallSign, Block baseBlock, BlockModelGenerators blockModels) {
        TextureMapping mapping = (new TextureMapping()).put(TextureSlot.ALL, TextureMapping.getBlockTexture(sign)).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(baseBlock));
        MultiVariant standingRot0 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_0.create(ModelLocationUtils.getModelLocation(sign, "_rot_0"), mapping, blockModels.modelOutput));
        MultiVariant standingRot1 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_1.create(ModelLocationUtils.getModelLocation(sign, "_rot_1"), mapping, blockModels.modelOutput));
        MultiVariant standingRot2 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_2.create(ModelLocationUtils.getModelLocation(sign, "_rot_2"), mapping, blockModels.modelOutput));
        MultiVariant standingRot3 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_3.create(ModelLocationUtils.getModelLocation(sign, "_rot_3"), mapping, blockModels.modelOutput));
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSign(sign, standingRot0, standingRot1, standingRot2, standingRot3));
        MultiVariant wallModel = BlockModelGenerators.plainVariant(ModelTemplates.WALL_SIGN.create(wallSign, mapping, blockModels.modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(wallSign, wallModel).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));
        blockModels.registerSimpleFlatItemModel(sign.asItem());
    }
}
