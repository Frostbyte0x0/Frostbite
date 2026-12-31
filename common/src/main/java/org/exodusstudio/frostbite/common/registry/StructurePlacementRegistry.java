package org.exodusstudio.frostbite.common.registry;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredHolder;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredRegister;
import org.exodusstudio.frostbite.common.structures.OTFStructurePlacement;

public class StructurePlacementRegistry {
    public static DeferredRegister<MapCodec<? extends StructurePlacement>> PLACEMENTS =
            DeferredRegister.create(BuiltInRegistries.STRUCTURE_PLACEMENT, Frostbite.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends StructurePlacement>, MapCodec<OTFStructurePlacement>> OTF =
            PLACEMENTS.register("otf", () -> OTFStructurePlacement.CODEC);
}
