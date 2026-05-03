package org.minechestplate.client.utils.datagen;

import com.simibubi.create.AllFluids;
import com.simibubi.create.content.kinetics.crusher.CrushingRecipe;
import com.simibubi.create.content.kinetics.fan.processing.HauntingRecipe;
import com.simibubi.create.content.kinetics.mixer.CompactingRecipe;
import com.simibubi.create.content.kinetics.mixer.MixingRecipe;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Items;
import net.minecraft.recipe.CuttingRecipe;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;
import org.minechestplate.items.CERItems;

import java.util.function.Consumer;

public class CERRecipeProvider extends FabricRecipeProvider {
    public CERRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //pressing
        new ProcessingRecipeBuilder<>(
                PressingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "pressing/calcite_dust_to_bone")
        )
                .withItemIngredients(Ingredient.ofItems(CERItems.CALCITE_DUST))
                .output(Items.BONE, 1)
                .build(exporter); //calcite dust to bone

        new ProcessingRecipeBuilder<>(
                PressingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "pressing/raw_slime_ball_to_slime_ball")
        )
                .withItemIngredients(Ingredient.ofItems(CERItems.RAW_SLIME_BALL))
                .output(Items.SLIME_BALL, 1)
                .build(exporter); //raw slime_ball to slime_ball

        new ProcessingRecipeBuilder<>(
                PressingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "pressing/sugar_cane_to_paper")
        )
                .withItemIngredients(Ingredient.ofItems(Items.SUGAR_CANE))
                .output(Items.PAPER, 1)
                .build(exporter); //sugar cane to paper


        //crushing
        new ProcessingRecipeBuilder<>(
                CrushingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "crushing/calcite_to_calcite_dust")
        )
                .withItemIngredients(Ingredient.ofItems(Items.CALCITE))
                .output(0.6f, CERItems.CALCITE_DUST, 1)
                .output(0.4f, CERItems.CALCITE_DUST, 1)
                .duration(1000)
                .build(exporter); //calcite to bone dust


        //compacting
        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "compacting/raw_slime_ball")
        )
                .withItemIngredients(
                        Ingredient.ofItems(CERItems.CALCITE_DUST),
                        Ingredient.ofItems(Items.GREEN_DYE)
                )
                .withFluidIngredients(
                        FluidIngredient.fromFluid(Fluids.WATER, 20250)
                )
                .output(CERItems.RAW_SLIME_BALL, 1)
                .build(exporter); //calcite dust to raw slimeball

        //mixing
        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mixing/diorite_to_calcite")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.DIORITE),
                        Ingredient.ofItems(Items.WHITE_DYE)
                )
                .withFluidIngredients(
                        FluidIngredient.fromFluid(Fluids.WATER, 81000)
                )
                .output(Items.CALCITE, 1)
                .build(exporter); //diorite to calcite

        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "mixing/sugar_to_honey")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SUGAR),
                        Ingredient.ofItems(Items.SUGAR),
                        Ingredient.ofItems(Items.SUGAR),
                        Ingredient.ofItems(Items.ORANGE_DYE)
                )
                .withFluidIngredients(
                        FluidIngredient.fromFluid(Fluids.WATER, 8100)
                )
                .output(AllFluids.HONEY.get(), 8100)
                .requiresHeat(HeatCondition.HEATED)
                .build(exporter); //sugar to honey

        //haunting
        new ProcessingRecipeBuilder<>(
                HauntingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "haunting/leather_from_flesh")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.ROTTEN_FLESH)
                )
                .output(Items.LEATHER)
                .build(exporter); //leather from flesh

    }
}
