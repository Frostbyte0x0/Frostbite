package org.exodusstudio.frostbite.neoforge.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import org.exodusstudio.frostbite.common.registry.BlockRegistry;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {



//        this.planksFromLog(BlockRegistry.MISTY_PLANKS.get(), BlockItemTagId.create("misty_logs").item(), 4);
//        this.stairBuilder(BlockRegistry.MISTY_STAIRS.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.MISTY_SLAB.get(), BlockRegistry.MISTY_PLANKS.get());
//        this.fenceBuilder(BlockRegistry.MISTY_FENCE.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.fenceGateBuilder(BlockRegistry.MISTY_FENCE_GATE.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.doorBuilder(BlockRegistry.MISTY_DOOR.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.trapdoorBuilder(BlockRegistry.MISTY_TRAPDOOR.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.pressurePlate(BlockRegistry.MISTY_PRESSURE_PLATE.get(), BlockRegistry.MISTY_PLANKS.get());
//        this.buttonBuilder(BlockRegistry.MISTY_BUTTON.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.signBuilder(BlockRegistry.MISTY_SIGN.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.hangingSignBuilder(BlockRegistry.MISTY_HANGING_SIGN.get(), Ingredient.of(BlockRegistry.MISTY_PLANKS.get()))
//                .unlockedBy("has_misty_planks", this.has(BlockRegistry.MISTY_PLANKS)).save(this.output);
//        this.shelf(BlockRegistry.MISTY_SHELF.get(), BlockRegistry.MISTY_PLANKS.get());
//
//        this.planksFromLog(BlockRegistry.CHARM_PLANKS.get(), BlockItemTagId.create("charm_logs").item(), 4);
//        this.stairBuilder(BlockRegistry.CHARM_STAIRS.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.CHARM_SLAB.get(), BlockRegistry.CHARM_PLANKS.get());
//        this.fenceBuilder(BlockRegistry.CHARM_FENCE.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.fenceGateBuilder(BlockRegistry.CHARM_FENCE_GATE.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.doorBuilder(BlockRegistry.CHARM_DOOR.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.trapdoorBuilder(BlockRegistry.CHARM_TRAPDOOR.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.pressurePlate(BlockRegistry.CHARM_PRESSURE_PLATE.get(), BlockRegistry.CHARM_PLANKS.get());
//        this.buttonBuilder(BlockRegistry.CHARM_BUTTON.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.signBuilder(BlockRegistry.CHARM_SIGN.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.hangingSignBuilder(BlockRegistry.CHARM_HANGING_SIGN.get(), Ingredient.of(BlockRegistry.CHARM_PLANKS.get()))
//                .unlockedBy("has_charm_planks", this.has(BlockRegistry.CHARM_PLANKS)).save(this.output);
//        this.shelf(BlockRegistry.CHARM_SHELF.get(), BlockRegistry.CHARM_PLANKS.get());
//
//        this.planksFromLog(BlockRegistry.LAVENDER_PLANKS.get(), BlockItemTagId.create("lavender_logs").item(), 4);
//        this.stairBuilder(BlockRegistry.LAVENDER_STAIRS.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.slab(RecipeCategory.BUILDING_BLOCKS, BlockRegistry.LAVENDER_SLAB.get(), BlockRegistry.LAVENDER_PLANKS.get());
//        this.fenceBuilder(BlockRegistry.LAVENDER_FENCE.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.fenceGateBuilder(BlockRegistry.LAVENDER_FENCE_GATE.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.doorBuilder(BlockRegistry.LAVENDER_DOOR.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.trapdoorBuilder(BlockRegistry.LAVENDER_TRAPDOOR.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.pressurePlate(BlockRegistry.LAVENDER_PRESSURE_PLATE.get(), BlockRegistry.LAVENDER_PLANKS.get());
//        this.buttonBuilder(BlockRegistry.LAVENDER_BUTTON.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.signBuilder(BlockRegistry.LAVENDER_SIGN.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.hangingSignBuilder(BlockRegistry.LAVENDER_HANGING_SIGN.get(), Ingredient.of(BlockRegistry.LAVENDER_PLANKS.get()))
//                .unlockedBy("has_lavender_planks", this.has(BlockRegistry.LAVENDER_PLANKS)).save(this.output);
//        this.shelf(BlockRegistry.LAVENDER_SHELF.get(), BlockRegistry.LAVENDER_PLANKS.get());
    }
}
