package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.content.kinetics.fan.processing.HauntingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

import java.util.function.Consumer;

public class CERFanRecipeProvider extends FabricRecipeProvider {
    public CERFanRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //haunting
        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "leather_from_flesh")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.ROTTEN_FLESH)
                )
                .output(Items.LEATHER)
                .build(exporter); //leather from flesh

    }
    @Override
    public String getName() {
        return "CER Fan Recipes";
    }
}
