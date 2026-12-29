package org.exodusstudio.frostbite.neoforge.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import org.exodusstudio.frostbite.common.registry.BlockRegistry;
import org.exodusstudio.frostbite.common.registry.deferred.DeferredBlock;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
//        this.stairBuilder(BlockRegistry.COBBLED_SLATED_ICE_STAIRS.get(), Ingredient.of(BlockRegistry.COBBLED_SLATED_ICE.get()))
//                .unlockedBy("has_cobbled_slated_ice", this.has(BlockRegistry.COBBLED_SLATED_ICE)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_ICE_SLAB.get(), BlockRegistry.COBBLED_SLATED_ICE.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_ICE_WALL.get(), BlockRegistry.COBBLED_SLATED_ICE.get());
//
//        this.stairBuilder(BlockRegistry.POLISHED_SLATED_ICE_STAIRS.get(), Ingredient.of(BlockRegistry.POLISHED_SLATED_ICE.get()))
//                .unlockedBy("has_polished_slated_ice", this.has(BlockRegistry.POLISHED_SLATED_ICE)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_ICE_SLAB.get(), BlockRegistry.POLISHED_SLATED_ICE.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_ICE_WALL.get(), BlockRegistry.POLISHED_SLATED_ICE.get());
//
//        this.stairBuilder(BlockRegistry.SLATED_ICE_BRICK_STAIRS.get(), Ingredient.of(BlockRegistry.SLATED_ICE_BRICKS.get()))
//                .unlockedBy("has_slated_ice_bricks", this.has(BlockRegistry.SLATED_ICE_BRICKS)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_BRICK_SLAB.get(), BlockRegistry.SLATED_ICE_BRICKS.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_BRICK_WALL.get(), BlockRegistry.SLATED_ICE_BRICKS.get());
//
//        this.stairBuilder(BlockRegistry.SLATED_ICE_TILE_STAIRS.get(), Ingredient.of(BlockRegistry.SLATED_ICE_TILES.get()))
//                .unlockedBy("has_slated_ice_TILES", this.has(BlockRegistry.SLATED_ICE_TILES)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_TILE_SLAB.get(), BlockRegistry.SLATED_ICE_TILES.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_TILE_WALL.get(), BlockRegistry.SLATED_ICE_TILES.get());
//
//        this.chiseled(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.CHISELED_SLATED_ICE.get(), BlockRegistry.COBBLED_SLATED_ICE_SLAB.get());
//        this.shaped(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.ORNATE_SLATED_ICE.get()).define('#', BlockRegistry.COBBLED_SLATED_ICE_SLAB.get())
//                .pattern("##").unlockedBy("has_cobbled_slated_ice_slab", this.has(BlockRegistry.COBBLED_SLATED_ICE_SLAB.get())).save(this.output);
//        this.shaped(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_PILLAR.get(), 2).define('#', BlockRegistry.COBBLED_SLATED_ICE.get())
//                .pattern("#")
//                .pattern("#").unlockedBy("has_cobbled_slated_ice", this.has(BlockRegistry.COBBLED_SLATED_ICE.get())).save(this.output);

        cobbledIceSet(BlockRegistry.SLATED_ICE, true);
        polishedIceSet(BlockRegistry.SLATED_ICE, true);
        brickIceSet(BlockRegistry.SLATED_ICE, true);
        tileIceSet(BlockRegistry.SLATED_ICE, true);
        extraIceSet(BlockRegistry.SLATED_ICE);

        cobbledIceSet(BlockRegistry.COBBLED_SLATED_ICE, false);
        polishedIceSet(BlockRegistry.COBBLED_SLATED_ICE, true);
        brickIceSet(BlockRegistry.COBBLED_SLATED_ICE, true);
        tileIceSet(BlockRegistry.COBBLED_SLATED_ICE, true);
        extraIceSet(BlockRegistry.COBBLED_SLATED_ICE);

        polishedIceSet(BlockRegistry.POLISHED_SLATED_ICE, false);
        brickIceSet(BlockRegistry.POLISHED_SLATED_ICE, true);
        tileIceSet(BlockRegistry.POLISHED_SLATED_ICE, true);

        brickIceSet(BlockRegistry.SLATED_ICE_BRICKS, false);
        tileIceSet(BlockRegistry.SLATED_ICE_BRICKS, true);

        tileIceSet(BlockRegistry.SLATED_ICE_TILES, false);




//        this.stairBuilder(BlockRegistry.COBBLED_SLATED_SNOW_STAIRS.get(), Ingredient.of(BlockRegistry.COBBLED_SLATED_SNOW.get()))
//                .unlockedBy("has_cobbled_slated_snow", this.has(BlockRegistry.COBBLED_SLATED_SNOW)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get(), BlockRegistry.COBBLED_SLATED_SNOW.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_SNOW_WALL.get(), BlockRegistry.COBBLED_SLATED_SNOW.get());
//
//        this.stairBuilder(BlockRegistry.POLISHED_SLATED_SNOW_STAIRS.get(), Ingredient.of(BlockRegistry.POLISHED_SLATED_SNOW.get()))
//                .unlockedBy("has_polished_slated_snow", this.has(BlockRegistry.POLISHED_SLATED_SNOW)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_SNOW_SLAB.get(), BlockRegistry.POLISHED_SLATED_SNOW.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_SNOW_WALL.get(), BlockRegistry.POLISHED_SLATED_SNOW.get());
//
//        this.stairBuilder(BlockRegistry.SLATED_SNOW_BRICK_STAIRS.get(), Ingredient.of(BlockRegistry.SLATED_SNOW_BRICKS.get()))
//                .unlockedBy("has_slated_snow_bricks", this.has(BlockRegistry.SLATED_SNOW_BRICKS)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_BRICK_SLAB.get(), BlockRegistry.SLATED_SNOW_BRICKS.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_BRICK_WALL.get(), BlockRegistry.SLATED_SNOW_BRICKS.get());
//
//        this.stairBuilder(BlockRegistry.SLATED_SNOW_TILE_STAIRS.get(), Ingredient.of(BlockRegistry.SLATED_SNOW_TILES.get()))
//                .unlockedBy("has_slated_snow_TILES", this.has(BlockRegistry.SLATED_SNOW_TILES)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_TILE_SLAB.get(), BlockRegistry.SLATED_SNOW_TILES.get());
//        this.wall(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_TILE_WALL.get(), BlockRegistry.SLATED_SNOW_TILES.get());
//
//        this.chiseled(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.CHISELED_SLATED_SNOW.get(), BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get());
//        this.shaped(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.ORNATE_SLATED_SNOW.get()).define('#', BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get())
//                .pattern("##").unlockedBy("has_cobbled_slated_snow_slab", this.has(BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get())).save(this.output);
//        this.shaped(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_PILLAR.get(), 2).define('#', BlockRegistry.COBBLED_SLATED_SNOW.get())
//                .pattern("#")
//                .pattern("#").unlockedBy("has_cobbled_slated_snow", this.has(BlockRegistry.COBBLED_SLATED_SNOW.get())).save(this.output);


        cobbledSnowSet(BlockRegistry.SLATED_SNOW, true);
        polishedSnowSet(BlockRegistry.SLATED_SNOW, true);
        brickSnowSet(BlockRegistry.SLATED_SNOW, true);
        tileSnowSet(BlockRegistry.SLATED_SNOW, true);
        extraSnowSet(BlockRegistry.SLATED_SNOW);

        cobbledSnowSet(BlockRegistry.COBBLED_SLATED_SNOW, false);
        polishedSnowSet(BlockRegistry.COBBLED_SLATED_SNOW, true);
        brickSnowSet(BlockRegistry.COBBLED_SLATED_SNOW, true);
        tileSnowSet(BlockRegistry.COBBLED_SLATED_SNOW, true);
        extraSnowSet(BlockRegistry.COBBLED_SLATED_SNOW);

        polishedSnowSet(BlockRegistry.POLISHED_SLATED_SNOW, false);
        brickSnowSet(BlockRegistry.POLISHED_SLATED_SNOW, true);
        tileSnowSet(BlockRegistry.POLISHED_SLATED_SNOW, true);

        brickSnowSet(BlockRegistry.SLATED_SNOW_BRICKS, false);
        tileSnowSet(BlockRegistry.SLATED_SNOW_BRICKS, true);

        tileSnowSet(BlockRegistry.SLATED_SNOW_TILES, false);
    }

    @Override
    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike base, int count) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), category, result, count).unlockedBy(getHasName(base), this.has(base))
                .save(this.output, ResourceKey.create(
                        Registries.RECIPE,
                        Identifier.fromNamespaceAndPath("frostbite", getConversionRecipeName(result, base) + "_stonecutting")
                ));
    }

    public void cobbledIceSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_ICE.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_ICE_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_ICE_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_ICE_WALL.get(), base.get());
    }

    public void polishedIceSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_ICE.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_ICE_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_ICE_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_ICE_WALL.get(), base.get());
    }

    public void brickIceSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_BRICKS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_BRICK_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_BRICK_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_BRICK_WALL.get(), base.get());
    }

    public void tileIceSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_TILES.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_TILE_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_TILE_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_TILE_WALL.get(), base.get());
    }

    public void extraIceSet(DeferredBlock<Block> base) {
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.CHISELED_SLATED_ICE.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.ORNATE_SLATED_ICE.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_ICE_PILLAR.get(), base.get());
    }

    public void cobbledSnowSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_SNOW.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_SNOW_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_SNOW_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.COBBLED_SLATED_SNOW_WALL.get(), base.get());
    }

    public void polishedSnowSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_SNOW.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_SNOW_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_SNOW_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.POLISHED_SLATED_SNOW_WALL.get(), base.get());
    }

    public void brickSnowSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_BRICKS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_BRICK_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_BRICK_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_BRICK_WALL.get(), base.get());
    }

    public void tileSnowSet(DeferredBlock<Block> base, boolean inclusive) {
        if (inclusive)
            this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_TILES.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_TILE_STAIRS.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_TILE_SLAB.get(), base.get(), 2);
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_TILE_WALL.get(), base.get());
    }

    public void extraSnowSet(DeferredBlock<Block> base) {
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.CHISELED_SLATED_SNOW.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.ORNATE_SLATED_SNOW.get(), base.get());
        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.SLATED_SNOW_PILLAR.get(), base.get());
    }
}
