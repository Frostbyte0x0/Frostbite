package org.exodusstudio.frostbite.mixin;

import com.mojang.datafixers.util.Pair;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.exodusstudio.frostbite.common.registry.StructureRegistry;
import org.exodusstudio.frostbite.common.structures.OTFStructurePlacement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChunkGenerator.class)
public class ChunkGeneratorMixin {
    @Inject(at = @At("HEAD"), method = "findNearestMapStructure", cancellable = true)
    private void findNearestMapStructure(ServerLevel level, HolderSet<Structure> wantedStructures, BlockPos pos, int maxSearchRadius, boolean createReference, CallbackInfoReturnable<Pair<BlockPos, Holder<Structure>>> cir) {
        if (SharedConstants.DEBUG_DISABLE_FEATURES || !level.getServer().getWorldGenSettings().options().generateStructures()) {
            cir.setReturnValue(null);
            return;
        }

        if (!wantedStructures.stream().allMatch(s -> s.is(StructureRegistry.OTF_PORTAL.getId()))) return;
        Holder<Structure> structureHolder = wantedStructures.get(0);

        ChunkPos position = OTFStructurePlacement.getStructurePos(level.getSeed(), level.getChunkSource().getGenerator().getBiomeSource(), level.getChunkSource().randomState());
        BlockPos blockPos = position.getWorldPosition();

        cir.setReturnValue(Pair.of(blockPos, structureHolder));
    }
}
