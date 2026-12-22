package org.exodusstudio.frostbite.common.registry;


import com.mojang.serialization.Codec;
import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredHolder;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;
import org.exodusstudio.frostbite.Frostbite;

public class GameRuleRegistry {
    public static final DeferredRegister<GameRule<?>> GAME_RULES =
            DeferredRegister.create(BuiltInRegistries.GAME_RULE, Frostbite.MOD_ID);

    public static DeferredHolder<GameRule<?>, GameRule<Boolean>> SPAWN_FROZEN_REMNANTS =
            GAME_RULES.register("spawn_frozen_remnants_if_not_keep_inventory", () -> new GameRule<>(
                GameRuleCategory.PLAYER,
                GameRuleType.BOOL,
                BooleanArgument.INSTANCE,
                GameRuleTypeVisitor::visitBoolean,
                Codec.BOOL,
                (p_460985_) -> p_460985_ ? 1 : 0,
                true,
                FeatureFlagSet.of()
            ));
    public static DeferredHolder<GameRule<?>, GameRule<Integer>> MAX_FROSTBITE_ANIMAL_NATURAL_SPAWN_COUNT =
            GAME_RULES.register("max_frostbite_animal_natural_spawn_count", () -> new GameRule<>(
                GameRuleCategory.PLAYER,
                GameRuleType.INT,
                new IntegerArgument(MinMaxBounds.Bounds.between(-1, 10000)),
                GameRuleTypeVisitor::visitInteger,
                Codec.INT,
                i -> i,
                64,
                FeatureFlagSet.of()
            ));
}
