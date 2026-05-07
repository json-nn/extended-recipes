package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.content.fluids.transfer.FillingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

import java.util.function.Consumer;

public class CERFillingRecipeProvider extends FabricRecipeProvider {
    public CERFillingRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        //overworld
        new ProcessingRecipeBuilder<>(
                FillingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "medium_amethyst_bud_from_small")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SMALL_AMETHYST_BUD)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .output(Items.MEDIUM_AMETHYST_BUD)
                .build(exporter); //medium_amethyst_bud_from_small


        new ProcessingRecipeBuilder<>(
                FillingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "large_amethyst_bud_from_medium")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.MEDIUM_AMETHYST_BUD)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .output(Items.LARGE_AMETHYST_BUD)
                .build(exporter); //large_amethyst_bud_from_medium


        new ProcessingRecipeBuilder<>(
                FillingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "amethyst_cluster_from_large_bud")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.LARGE_AMETHYST_BUD)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .output(Items.AMETHYST_CLUSTER)
                .build(exporter); //amethyst_cluster_from_large_bud


        //nether
        new ProcessingRecipeBuilder<>(
                FillingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "netherrack_from_clay")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CLAY)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,40500))
                .output(Items.NETHERRACK)
                .build(exporter); //netherrack_from_clay


        new ProcessingRecipeBuilder<>(
                FillingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "magma_block_from_netherrack")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.NETHERRACK)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,40500))
                .output(Items.MAGMA_BLOCK)
                .build(exporter); //magma_block_from_netherrack

    }
    @Override
    public String getName() {
        return "CER Filling Recipes";
    }
}
