package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.AllFluids;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.kinetics.mixer.CompactingRecipe;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import io.github.fabricators_of_create.porting_lib.fluids.FluidStack;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

import java.util.function.Consumer;

public class CERCompactingRecipeProvider extends FabricRecipeProvider {
    public CERCompactingRecipeProvider(FabricDataOutput output) {
        super(output);
    }
    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //healing potion
        NbtCompound potionNbt = new NbtCompound();
        potionNbt.putString("Potion", "minecraft:healing");

        FluidStack healingPotionStack = new FluidStack(AllFluids.POTION.get(), 20250, potionNbt);

        //overworld
        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "turtle_egg_from_seagrass")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SEAGRASS),
                        Ingredient.ofItems(Items.SEAGRASS),
                        Ingredient.ofItems(Items.KELP),
                        Ingredient.ofItems(Items.KELP),
                        Ingredient.ofItems(Items.KELP),
                        Ingredient.ofItems(Items.KELP)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,8100))
                .requiresHeat(HeatCondition.HEATED)
                .output(Items.TURTLE_EGG)
                .build(exporter); //turtle_egg_from_seagrass


        //nether
        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "ghast_tear_from_healing_potion")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SPIDER_EYE)
                )
                .withFluidIngredients(FluidIngredient.fromFluidStack(healingPotionStack))
                .requiresHeat(HeatCondition.SUPERHEATED)
                .output(Items.GHAST_TEAR)
                .build(exporter); //ghast_tear_from_healing_potion

    }
    @Override
    public String getName() {
        return "CER Compacting Recipes";
    }
}
