package org.exodusstudio.frostbite.common.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShelfBlockEntity;
import org.exodusstudio.frostbite.common.block.block_entities.FrostbiteShelfBlockEntity;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredHolder;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.block.block_entities.LodestarBlockEntity;
import org.exodusstudio.frostbite.common.block.block_entities.RuneBlockEntity;
import org.exodusstudio.frostbite.common.block.block_entities.DecipheringTableBlockEntity;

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
}
