package org.minechestplate.client.utils.datagen;

import com.simibubi.create.content.fluids.transfer.EmptyingRecipe;
import com.simibubi.create.content.kinetics.millstone.MillingRecipe;
import com.simibubi.create.content.kinetics.mixer.CompactingRecipe;
import com.simibubi.create.content.processing.recipe.HeatCondition;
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

public class CERRecipeProvider extends FabricRecipeProvider {
    public CERRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //milling
        new ProcessingRecipeBuilder<>(
                MillingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "nether_wart_from_wart_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.NETHER_WART_BLOCK)
                )
                .output(Items.NETHER_WART)
                .build(exporter); //nether_wart_from_wart_block

        //draining
        new ProcessingRecipeBuilder<>(
                EmptyingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "lava_from_magma_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.MAGMA_BLOCK)
                )
                .output(Items.NETHERRACK)
                .output(Fluids.LAVA, 8100)
                .build(exporter); //lava_from_magma_block

        new ProcessingRecipeBuilder<>(
                EmptyingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "water_from_muddy_mangrove_roots")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.MUDDY_MANGROVE_ROOTS)
                )
                .output(Items.ROOTED_DIRT)
                .output(Fluids.WATER, 40500)
                .build(exporter); //water_from_muddy_mangrove_roots

    }
    @Override
    public String getName() {
        return "CER Misc Recipes";
    }
}
