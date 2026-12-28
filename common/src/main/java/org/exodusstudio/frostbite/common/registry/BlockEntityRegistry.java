package org.exodusstudio.frostbite.common.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.block.block_entities.*;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredHolder;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;

import java.util.Set;

public class BlockEntityRegistry {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Frostbite.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LodestarBlockEntity>> LODESTAR =
            BLOCK_ENTITY_TYPES.register("lodestar", () -> new BlockEntityType<>
                            (LodestarBlockEntity::new, Set.of(BlockRegistry.LODESTAR.get())));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DecipheringTableBlockEntity>> DECIPHERING_TABLE =
            BLOCK_ENTITY_TYPES.register("deciphering_table", () -> new BlockEntityType<>
                    (DecipheringTableBlockEntity::new, Set.of(BlockRegistry.CONTRACT_TABLE.get())));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RuneBlockEntity>> RUNE =
            BLOCK_ENTITY_TYPES.register("rune", () -> new BlockEntityType<>
                            (RuneBlockEntity::new, Set.of(BlockRegistry.CHALLENGE_RUNE.get(), BlockRegistry.GUARDING_RUNE.get())));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FrostbiteShelfBlockEntity>> FROSTBITE_SHELF =
            BLOCK_ENTITY_TYPES.register("frostbite_shelf", () -> new BlockEntityType<>
                            (FrostbiteShelfBlockEntity::new, Set.of(
                                    BlockRegistry.MISTY_SHELF.get(),
                                    BlockRegistry.CHARM_SHELF.get(),
                                    BlockRegistry.LAVENDER_SHELF.get())));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FrostbiteSignBlockEntity>> FROSTBITE_SIGN =
            BLOCK_ENTITY_TYPES.register("frostbite_sign", () -> new BlockEntityType<>
                            (FrostbiteSignBlockEntity::new, Set.of(
                                    BlockRegistry.MISTY_SIGN.get(),
                                    BlockRegistry.CHARM_SIGN.get(),
                                    BlockRegistry.LAVENDER_SIGN.get(),
                                    BlockRegistry.MISTY_WALL_SIGN.get(),
                                    BlockRegistry.CHARM_WALL_SIGN.get(),
                                    BlockRegistry.LAVENDER_WALL_SIGN.get())));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FrostbiteHangingSignBlockEntity>> FROSTBITE_HANGING_SIGN =
            BLOCK_ENTITY_TYPES.register("frostbite_hanging_sign", () -> new BlockEntityType<>
                            (FrostbiteHangingSignBlockEntity::new, Set.of(
                                    BlockRegistry.MISTY_HANGING_SIGN.get(),
                                    BlockRegistry.CHARM_HANGING_SIGN.get(),
                                    BlockRegistry.LAVENDER_HANGING_SIGN.get(),
                                    BlockRegistry.MISTY_WALL_HANGING_SIGN.get(),
                                    BlockRegistry.CHARM_WALL_HANGING_SIGN.get(),
                                    BlockRegistry.LAVENDER_WALL_HANGING_SIGN.get())));
}
