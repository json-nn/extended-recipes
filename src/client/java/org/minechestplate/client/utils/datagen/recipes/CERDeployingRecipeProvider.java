package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.content.fluids.transfer.EmptyingRecipe;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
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

public class CERDeployingRecipeProvider extends FabricRecipeProvider {
    public CERDeployingRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //nether
        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "warped_nylium_from_crimson_fungus")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.WARPED_FUNGUS),
                        Ingredient.ofItems(Items.NETHERRACK)
                )
                .output(Items.WARPED_NYLIUM)
                .build(exporter); //warped_nylium_from_crimson_fungus


        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "crimson_nylium_from_crimson_fungus")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CRIMSON_FUNGUS),
                        Ingredient.ofItems(Items.NETHERRACK)
                )
                .output(Items.CRIMSON_NYLIUM)
                .build(exporter); //crimson_nylium_from_crimson_fungus

        //overworld
        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "sniffer_egg_from_turtle_egg")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.TURTLE_EGG), //depo
                        Ingredient.ofItems(Items.MOSS_BLOCK) //deployer
                )
                .output(Items.SNIFFER_EGG)
                .build(exporter); //sniffer_egg_from_turtle_egg


        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mycelium_from_brown_mushroom")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BROWN_MUSHROOM),
                        Ingredient.ofItems(Items.ROOTED_DIRT)
                )
                .output(Items.MYCELIUM)
                .build(exporter); //mycelium_from_brown_mushroom


        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mycelium_from_red_mushroom")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.RED_MUSHROOM),
                        Ingredient.ofItems(Items.ROOTED_DIRT)
                )
                .output(Items.MYCELIUM)
                .build(exporter); //mycelium_from_red_mushroom


        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "rooted_dirt_from_hanging_roots")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.HANGING_ROOTS),
                        Ingredient.ofItems(Items.DIRT)
                )
                .output(Items.ROOTED_DIRT)
                .build(exporter); //rooted_dirt_from_hanging_roots

        new ProcessingRecipeBuilder<>(
                DeployerApplicationRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "muddy_mangrove_roots_from_mangrove_roots")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.MANGROVE_ROOTS),
                        Ingredient.ofItems(Items.MUD)
                )
                .output(Items.MUDDY_MANGROVE_ROOTS)
                .build(exporter); //muddy_mangrove_roots_from_mangrove_roots
    }
    @Override
    public String getName() {
        return "CER Deploying Recipes";
    }
}
