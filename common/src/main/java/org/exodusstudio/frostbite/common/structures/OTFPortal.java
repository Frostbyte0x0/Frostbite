package org.exodusstudio.frostbite.common.structures;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.registry.StructureRegistry;
import org.exodusstudio.frostbite.common.util.Util;
import org.exodusstudio.frostbite.common.util.helpers.DataHelper;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class OTFPortal extends Structure {
    public static final MapCodec<OTFPortal> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(OTFPortal.settingsCodec(instance),
                    StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(structure -> structure.startPool),
                    Identifier.CODEC.optionalFieldOf("start_jigsaw_name").forGetter(structure -> structure.startJigsawName),
                    Codec.intRange(0, 30).fieldOf("size").forGetter(structure -> structure.size),
                    HeightProvider.CODEC.fieldOf("start_height").forGetter(structure -> structure.startHeight),
                    Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> structure.projectStartToHeightmap),
                    JigsawStructure.MaxDistance.CODEC.fieldOf("max_distance_from_center").forGetter(p_432727_ -> p_432727_.maxDistanceFromCenter),
                    DimensionPadding.CODEC.optionalFieldOf("dimension_padding", JigsawStructure.DEFAULT_DIMENSION_PADDING).forGetter(structure -> structure.dimensionPadding),
                    LiquidSettings.CODEC.optionalFieldOf("liquid_settings", JigsawStructure.DEFAULT_LIQUID_SETTINGS).forGetter(structure -> structure.liquidSettings)
            ).apply(instance, OTFPortal::new));

    private final Holder<StructureTemplatePool> startPool;
    private final Optional<Identifier> startJigsawName;
    private final int size;
    private final HeightProvider startHeight;
    private final Optional<Heightmap.Types> projectStartToHeightmap;
    private final JigsawStructure.MaxDistance maxDistanceFromCenter;
    private final DimensionPadding dimensionPadding;
    private final LiquidSettings liquidSettings;



    public OTFPortal(Structure.StructureSettings config,
                         Holder<StructureTemplatePool> startPool,
                         Optional<Identifier> startJigsawName,
                         int size,
                         HeightProvider startHeight,
                         Optional<Heightmap.Types> projectStartToHeightmap,
                         JigsawStructure.MaxDistance maxDistanceFromCenter,
                         DimensionPadding dimensionPadding,
                         LiquidSettings liquidSettings)
    {
        super(config);
        this.startPool = startPool;
        this.startJigsawName = startJigsawName;
        this.size = size;
        this.startHeight = startHeight;
        this.projectStartToHeightmap = projectStartToHeightmap;
        this.maxDistanceFromCenter = maxDistanceFromCenter;
        this.dimensionPadding = dimensionPadding;
        this.liquidSettings = liquidSettings;
    }

    @Override
    public StructureStart generate(Holder<Structure> structure, ResourceKey<Level> level, HolderGetter.Provider registryAccess, ChunkGenerator chunkGenerator, BiomeSource biomeSource, Climate.Sampler climateSampler, RandomState randomState, StructureTemplateManager structureTemplateManager, long seed, ChunkPos chunkPos, LevelHeightAccessor heightAccessor, Predicate<Holder<Biome>> validBiome) {
        StructureStart structureStart = null;

        GenerationContext context = new GenerationContext(registryAccess, chunkGenerator, biomeSource, climateSampler, randomState, structureTemplateManager, seed, chunkPos, heightAccessor, validBiome);
        Optional<GenerationStub> generation = this.findValidGenerationPoint(context);
        if (generation.isPresent()) {
            StructurePiecesBuilder builder = generation.get().getPiecesBuilder();
            PiecesContainer pieces = builder.build();
            if (pieces != null) {
                structureStart = new StructureStart(this, chunkPos, 0, pieces);
            }
        }

        Frostbite.LOGGER.info("Trying to generate: " + (structureStart == null));
        if (structureStart != null) {
            structureStart.getPieces().forEach(p -> {
//                p.setOrientation(Direction.EAST);
                p.move(0, -4, 0);
            });
            Frostbite.LOGGER.info("Generated! : " + structureStart.getPieces().getFirst().getLocatorPosition());
            Optional<Level> l = Util.getLevel(Level.OVERWORLD);
            if (l.isEmpty()) throw new IllegalStateException("Overworld level can't be accessed");
            DataHelper.setData(l.get(), "overworld_spawn_point", structureStart.getPieces().getFirst().getLocatorPosition());
            return structureStart;
        }
        return null;
    }

    @Override
    public Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context) {
//        if (!OTFPortal.extraSpawningChecks(context)) {
//            return Optional.empty();
//        }
//
//        int startY = this.startHeight.sample(context.random(), VerticalAnchor.Context.from(context.chunkGenerator(), context.heightAccessor()));
//
//        ChunkPos chunkPos = context.chunkPos();
//
//        return JigsawPlacement.addPieces(
//                context,
//                this.startPool,
//                this.startJigsawName,
//                this.size,
//                blockPos,
//                false,
//                this.projectStartToHeightmap,
//                this.maxDistanceFromCenter,
//                PoolAliasLookup.EMPTY,
//                this.dimensionPadding,
//                this.liquidSettings);


        ChunkPos currentChunk = context.chunkPos();

//        if (!currentChunk.equals(structurePos)) {
//            return Optional.empty();
//        }

        BlockPos blockPos = new BlockPos(
                currentChunk.getMinBlockX(),
                this.startHeight.sample(context.random(), VerticalAnchor.Context.from(context.chunkGenerator(), context.heightAccessor())),
                currentChunk.getMinBlockZ());

        Frostbite.LOGGER.info("Found generation point: " + blockPos);

        Optional<Structure.GenerationStub> stub = onTopOfChunkCenterWithoutBiomeCheck(context, Heightmap.Types.WORLD_SURFACE_WG, b -> {
            List<StructurePiece> pieces = JigsawPlacement.addPieces(
                    context,
                    this.startPool,
                    this.startJigsawName,
                    this.size,
                    blockPos,
                    false,
                    this.projectStartToHeightmap,
                    this.maxDistanceFromCenter,
                    PoolAliasLookup.EMPTY,
                    this.dimensionPadding,
                    this.liquidSettings).orElseThrow().getPiecesBuilder().build().pieces();
            for (StructurePiece piece : pieces) {
                b.addPiece(piece);
            }
        });

        return stub;
    }

    @Override
    public StructureType<?> type() {
        return StructureRegistry.OTF_PORTAL.get();
    }
}
