package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.decoration.palettes.AllPaletteStoneTypes;
import com.simibubi.create.content.fluids.transfer.EmptyingRecipe;
import com.simibubi.create.content.kinetics.crusher.CrushingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

import java.util.function.Consumer;

public class CERCrushingRecipeProvider extends FabricRecipeProvider {
    public CERCrushingRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //overworld
        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mushrooms_from_mushroom_stem")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.MUSHROOM_STEM)
                )
                .output(Items.BROWN_MUSHROOM)
                .output(25, Items.BROWN_MUSHROOM)
                .output(Items.RED_MUSHROOM)
                .output(25, Items.RED_MUSHROOM)
                .build(exporter); //mushrooms_from_mushroom_stem

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mushrooms_from_brown_mushroom_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BROWN_MUSHROOM_BLOCK)
                )
                .output(Items.BROWN_MUSHROOM)
                .output(Items.BROWN_MUSHROOM)
                .output(Items.BROWN_MUSHROOM)
                .output(35, Items.BROWN_MUSHROOM)
                .output(15, Items.RED_MUSHROOM)
                .build(exporter); //mushrooms_from_brown_mushroom_block

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mushrooms_from_red_mushroom_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.RED_MUSHROOM_BLOCK)
                )
                .output(Items.RED_MUSHROOM)
                .output(Items.RED_MUSHROOM)
                .output(Items.RED_MUSHROOM)
                .output(35, Items.RED_MUSHROOM)
                .output(15, Items.BROWN_MUSHROOM)
                .build(exporter); //mushrooms_from_red_mushroom_block

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "sand_from_chiseled_sandstone")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CHISELED_SANDSTONE)
                )
                .output(Items.SAND)
                .output(70, Items.SAND)
                .output(5, Items.CREEPER_HEAD)
                .build(exporter); //sand_from_chiseled_sandstone

        //mether
        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "nether_brick_from_nether_bricks")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.NETHER_BRICKS)
                )
                .output(Items.NETHER_BRICK)
                .output(1, Items.NETHERITE_SCRAP)
                .build(exporter); //nether_brick_from_nether_bricks

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "blaze_powder_from_scoria")
        )
                .withItemIngredients(
                        Ingredient.ofItems(AllPaletteStoneTypes.SCORIA.getBaseBlock().get())
                )
                .output(60,Items.BLAZE_POWDER)
                .build(exporter); //blaze_powder_from_scoria

    }
    @Override
    public String getName() {
        return "CER Crushing Recipes";
    }
}
