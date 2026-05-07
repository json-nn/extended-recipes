package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.content.kinetics.fan.processing.HauntingRecipe;
import com.simibubi.create.content.kinetics.fan.processing.SplashingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

import java.util.List;
import java.util.function.Consumer;

public class CERFanRecipeProvider extends FabricRecipeProvider {
    public CERFanRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //overworld
        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "leather_from_flesh")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.ROTTEN_FLESH)
                )
                .output(Items.LEATHER)
                .build(exporter); //leather from flesh


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "fermented_spider_eye_from_eye")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SPIDER_EYE)
                )
                .output(0.55f, Items.FERMENTED_SPIDER_EYE)
                .build(exporter); //fermented_spider_eye_from_eye


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "crying_obsidian_from_obsidian")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.OBSIDIAN)
                )
                .output(Items.CRYING_OBSIDIAN)
                .build(exporter); //crying_obsidian_from_obsidian


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "rabbit_foot_from_leather_boots")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.LEATHER_BOOTS)
                )
                .output(0.85f, Items.RABBIT_FOOT)
                .build(exporter); //rabbit_foot_from_leather_boots


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "echo_shard_from_amethyst_shard")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.AMETHYST_SHARD)
                )
                .output(0.65f, Items.ECHO_SHARD)
                .build(exporter); //echo_shard_from_amethyst_shard


        new ProcessingRecipeBuilder<>(
                SplashingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "bamboo_from_stick")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.STICK)
                )
                .output(0.45f, Items.BAMBOO)
                .build(exporter); //bamboo_from_stick


        new ProcessingRecipeBuilder<>(
                SplashingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "blue_ice_from_packed_ice")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.PACKED_ICE)
                )
                .output(Items.BLUE_ICE)
                .build(exporter); //blue_ice_from_packed_ice

        //nether
        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "warped_fungus_from_brown_mushroom")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BROWN_MUSHROOM)
                )
                .output(Items.WARPED_FUNGUS)
                .build(exporter); //warped_fungus_from_brown_mushroom


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "crimson_fungus_from_red_mushroom")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.RED_MUSHROOM)
                )
                .output(Items.CRIMSON_FUNGUS)
                .build(exporter); //crimson_fungus_from_red_mushroom


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "wither_rose_from_poppy")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.POPPY)
                )
                .output(0.6f, Items.WITHER_ROSE)
                .build(exporter); //wither_rose_from_poppy


        //end
        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "ender_pearl_from_slime_ball")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SLIME_BALL)
                )
                .output(0.4f, Items.ENDER_PEARL)
                .build(exporter); //ender_pearl_from_slime_ball


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "chorus_fruit_from_apple")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.APPLE)
                )
                .output(0.35f, Items.CHORUS_FRUIT)
                .build(exporter); //chorus_fruit_from_apple


        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "shulker_shell_from_nautilus_shell")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.NAUTILUS_SHELL)
                )
                .output(0.25f, Items.SHULKER_SHELL)
                .build(exporter); //shulker_shell_from_nautilus_shell



        offerBlasting(exporter,
                List.of(Items.SLIME_BALL),
                RecipeCategory.MISC,
                Items.MAGMA_CREAM,
                0.7f,
                100,
                "extended_recipes"
        ); //magma_cream_from_slime_ball

    }
    @Override
    public String getName() {
        return "CER Fan Recipes";
    }
}
