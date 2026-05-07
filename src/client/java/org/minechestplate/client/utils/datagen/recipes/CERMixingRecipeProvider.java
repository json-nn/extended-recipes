package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.AllFluids;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.mixer.MixingRecipe;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import io.github.fabricators_of_create.porting_lib.fluids.FluidStack;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

import java.util.function.Consumer;

public class CERMixingRecipeProvider extends FabricRecipeProvider {
    public CERMixingRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //strong harming
        NbtCompound harmNbt = new NbtCompound();
        harmNbt.putString("Potion", "minecraft:strong_harming");

        FluidStack HarmingPotionStack = new FluidStack(AllFluids.POTION.get(), 20250, harmNbt);

        //overworld
        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "wither_skeleton_skull_from_skeleton_skull")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SKELETON_SKULL),
                        Ingredient.ofItems(AllItems.POWDERED_OBSIDIAN),
                        Ingredient.ofItems(AllItems.CINDER_FLOUR)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,81000))
                .output(0.5f, Items.WITHER_SKELETON_SKULL)
                .requiresHeat(HeatCondition.SUPERHEATED)
                .build(exporter); //wither_skeleton_skull_from_skeleton_skull


        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "gunpowder_from_flint")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(AllItems.CINDER_FLOUR)
                )
                .output( new ItemStack(Items.GUNPOWDER, 3))
                .build(exporter); //gunpowder_from_flint


        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "redstone_from_cinder_flour")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.GLOWSTONE_DUST),
                        Ingredient.ofItems(AllItems.CINDER_FLOUR)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,8100))
                .output(Items.REDSTONE)
                .build(exporter); //redstone_from_cinder_flour


        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "nautilus_shell_from_scute")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SCUTE),
                        Ingredient.ofItems(Items.SCUTE),
                        Ingredient.ofItems(Items.SCUTE),
                        Ingredient.ofItems(Items.SCUTE),
                        Ingredient.ofItems(Items.SCUTE),
                        Ingredient.ofItems(Items.BONE_MEAL)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,20250))
                .output(Items.NAUTILUS_SHELL)
                .requiresHeat(HeatCondition.HEATED)
                .build(exporter); //nautilus_shell_from_scute


        //nether
        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "glowstone_dust_from_cinder_flour")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(AllItems.CINDER_FLOUR)
                )
                .output(Items.GLOWSTONE_DUST)
                .build(exporter); //glowstone_dust_from_cinder_flour

        //end
        new ProcessingRecipeBuilder<>(
                MixingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "dragon_breath_from_popped_chorus_fruit")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.POPPED_CHORUS_FRUIT),
                        Ingredient.ofItems(Items.POPPED_CHORUS_FRUIT),
                        Ingredient.ofItems(Items.POPPED_CHORUS_FRUIT),
                        Ingredient.ofItems(Items.POPPED_CHORUS_FRUIT),
                        Ingredient.ofItems(Items.END_STONE),
                        Ingredient.ofItems(Items.FIRE_CHARGE),
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.GLASS_BOTTLE)
                )
                .withFluidIngredients(FluidIngredient.fromFluidStack(HarmingPotionStack))
                .output(new ItemStack(Items.GUNPOWDER,3))
                .requiresHeat(HeatCondition.SUPERHEATED)
                .build(exporter); //dragon_breath_from_popped_chorus_fruit

    }
    @Override
    public String getName() {
        return "CER Mixing Recipes";
    }}
