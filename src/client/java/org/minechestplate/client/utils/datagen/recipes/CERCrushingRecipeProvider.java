package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.AllItems;
import com.simibubi.create.content.decoration.palettes.AllPaletteStoneTypes;
import com.simibubi.create.content.kinetics.crusher.CrushingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.item.ItemStack;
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
                .output(0.25f, Items.BROWN_MUSHROOM)
                .output(Items.RED_MUSHROOM)
                .output(0.25f, Items.RED_MUSHROOM)
                .build(exporter); //mushrooms_from_mushroom_stem

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mushrooms_from_brown_mushroom_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BROWN_MUSHROOM_BLOCK)
                )
                .output(new ItemStack(Items.BROWN_MUSHROOM, 3))
                .output(0.35f, Items.BROWN_MUSHROOM)
                .output(0.15f, Items.RED_MUSHROOM)
                .build(exporter); //mushrooms_from_brown_mushroom_block

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mushrooms_from_red_mushroom_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.RED_MUSHROOM_BLOCK)
                )
                .output(Items.RED_MUSHROOM, 3)
                .output(0.35f, Items.RED_MUSHROOM)
                .output(0.15f, Items.BROWN_MUSHROOM)
                .build(exporter); //mushrooms_from_red_mushroom_block

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "sand_from_chiseled_sandstone")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CHISELED_SANDSTONE)
                )
                .output(Items.SAND)
                .output(0.70f, Items.SAND)
                .output(0.1f, Items.CREEPER_HEAD)
                .build(exporter); //sand_from_chiseled_sandstone

        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "gravel_from_limestone")
        )
                .withItemIngredients(
                        Ingredient.ofItems(AllPaletteStoneTypes.LIMESTONE.getBaseBlock().get())
                )
                .output(Items.GRAVEL)
                .output(0.55f, Items.SAND)
                .output(0.05f, Items.WHITE_DYE)
                .output(0.15f, Items.LIGHT_GRAY_DYE)
                .build(exporter); //gravel_from_limestone

        //mether
        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "nether_brick_from_cracked_nether_bricks")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CRACKED_NETHER_BRICKS)
                )
                .output(0.6f, Items.NETHER_BRICK)
                .output(0.01f, Items.NETHERITE_SCRAP)
                .build(exporter); //nether_brick_from_nether_bricks


        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "blaze_powder_from_scoria")
        )
                .withItemIngredients(
                        Ingredient.ofItems(AllPaletteStoneTypes.SCORIA.getBaseBlock().get())
                )
                .output(0.4f,Items.BLAZE_POWDER)
                .build(exporter); //blaze_powder_from_scoria


        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "exp_from_quartz")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.QUARTZ)
                )
                .output(0.5f,AllItems.EXP_NUGGET)
                .output(0.1f,Items.QUARTZ)
                .build(exporter); //exp_from_quartz


        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "coal_from_scorchia")
        )
                .withItemIngredients(
                        Ingredient.ofItems(AllPaletteStoneTypes.SCORCHIA.getBaseBlock().get())
                )
                .output(0.5f,Items.COAL)
                .build(exporter); //coal_from_scorchia


        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "powdered_obsidian_from_crying_obsidian")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CRYING_OBSIDIAN)
                )
                .output(0.7f, AllItems.POWDERED_OBSIDIAN)
                .output(0.1f, AllItems.POWDERED_OBSIDIAN)
                .output(0.2f, Items.AMETHYST_SHARD)
                .build(exporter); //powdered_obsidian_from_crying_obsidian


        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "nether_brick_from_chiseled_nether_bricks")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CHISELED_NETHER_BRICKS)
                )
                .output(0.9f, Items.NETHER_BRICK)
                .output(0.1f, Items.WITHER_SKELETON_SKULL)
                .build(exporter); //nether_brick_from_chiseled_nether_bricks

        //end
        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "ender_pearl_from_end_stone")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.END_STONE)
                )
                .output(0.1f, Items.ENDER_PEARL)
                .output(0.2f, Items.END_STONE)
                .build(exporter); //ender_pearl_from_end_stone

    }
    @Override
    public String getName() {
        return "CER Crushing Recipes";
    }
}
