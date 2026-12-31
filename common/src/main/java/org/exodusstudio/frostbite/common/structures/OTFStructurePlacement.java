package org.exodusstudio.frostbite.common.structures;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.util.Util;

import java.util.Optional;

public class OTFStructurePlacement extends AbstractSpreadingStructurePlacement {
    public static final MapCodec<OTFStructurePlacement> CODEC = RecordCodecBuilder.<OTFStructurePlacement>mapCodec(
                    i -> placementCodec(i)
                            .and(
                                    i.group(
                                            Codec.intRange(0, 4096).fieldOf("min_chunks").forGetter(p -> p.minChunks),
                                            Codec.intRange(0, 4096).fieldOf("max_chunks").forGetter(p -> p.maxChunks)
                                    )
                            )
                            .apply(i, OTFStructurePlacement::new)
            )
            .validate(OTFStructurePlacement::validate);
    private final int minChunks;
    private final int maxChunks;
    public static ChunkPos structurePos;

    private static DataResult<OTFStructurePlacement> validate(final OTFStructurePlacement c) {
        return c.minChunks > c.maxChunks ? DataResult.error(() -> "Max chunks has to be larger than min chunks") : DataResult.success(c);
    }
    
    public OTFStructurePlacement(
            Vec3i locateOffset,
            FrequencyReductionMethod frequencyReductionMethod,
            float frequency,
            int salt,
            Optional<ExclusionZone> exclusionZone,
            int minChunks,
            int maxChunks) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
        this.minChunks = minChunks;
        this.maxChunks = maxChunks;
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int sourceX, int sourceZ) {
        getStructurePos(state);
        return structurePos.x() == sourceX && structurePos.z() == sourceZ;
    }

    public static ChunkPos getStructurePos(ChunkGeneratorStructureState state) {
        if (structurePos == null)
            structurePos = getUniqueSpawnChunk(state.getLevelSeed(), state.biomeSource, state.randomState(), Util.getLevel(Level.OVERWORLD).orElseThrow());
        return structurePos;
    }

    public static ChunkPos getStructurePos(long seed, BiomeSource source, RandomState state) {
        if (structurePos == null)
            structurePos = getUniqueSpawnChunk(seed, source, state, Util.getLevel(Level.OVERWORLD).orElseThrow());
        return structurePos;
    }

    static ChunkPos getUniqueSpawnChunk(long worldSeed, BiomeSource source, RandomState state, LevelReader reader) {
        RandomSource random = RandomSource.create(worldSeed);

        Pair<BlockPos, Holder<Biome>> biome =
                source.findClosestBiome3d(BlockPos.ZERO, 6400, 32, 64, b -> b.is(Biomes.ICE_CAVES), state, reader);

        if (biome.getFirst() == null) {
            Frostbite.LOGGER.warn("Couldn't generate an entry portal for Frostbite, no Ice Cave biome found less than 6400 blocks from (0, 0, 0) ...");
            Frostbite.LOGGER.info("Generating Frostbite entry portal randomly in world");

            int minChunks = 32;
            int maxChunks = 96;
            int distance = minChunks + random.nextInt(maxChunks - minChunks + 1);
            double angle = random.nextDouble() * Math.PI * 2.0;
            int chunkX = (int) Math.round(Math.cos(angle) * distance);
            int chunkZ = (int) Math.round(Math.sin(angle) * distance);
            return new ChunkPos(chunkX, chunkZ);
        }

        return new ChunkPos(biome.getFirst().getX() / 16, biome.getFirst().getZ() / 16);
    }

    @Override
    public MapCodec<OTFStructurePlacement> codec() {
        return CODEC;
    }
}
