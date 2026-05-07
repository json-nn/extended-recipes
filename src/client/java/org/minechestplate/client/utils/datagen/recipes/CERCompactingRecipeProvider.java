package org.minechestplate.client.utils.datagen.recipes;

import com.simibubi.create.AllFluids;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.decoration.palettes.AllPaletteStoneTypes;
import com.simibubi.create.content.kinetics.mixer.CompactingRecipe;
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

public class CERCompactingRecipeProvider extends FabricRecipeProvider {
    public CERCompactingRecipeProvider(FabricDataOutput output) {
        super(output);
    }
    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        //healing potion
        NbtCompound healNbt = new NbtCompound();
        healNbt.putString("Potion", "minecraft:healing");

        FluidStack healingPotionStack = new FluidStack(AllFluids.POTION.get(), 20250, healNbt);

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
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,20250))
                .requiresHeat(HeatCondition.HEATED)
                .output(Items.TURTLE_EGG)
                .build(exporter); //turtle_egg_from_seagrass


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "crimsite_from_tuff")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.IRON_NUGGET),
                        Ingredient.ofItems(Items.IRON_NUGGET),
                        Ingredient.ofItems(Items.IRON_NUGGET)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,40500))
                .output(new ItemStack(AllPaletteStoneTypes.CRIMSITE.getBaseBlock().get(), 2))
                .build(exporter); //crimsite_from_tuff


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "ochrum_from_tuff")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.GOLD_NUGGET)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,40500))
                .output(new ItemStack(AllPaletteStoneTypes.OCHRUM.getBaseBlock().get(), 2))
                .build(exporter); //ochrum_from_tuff


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "asurine_from_tuff")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(AllItems.ZINC_NUGGET)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .output(new ItemStack(AllPaletteStoneTypes.ASURINE.getBaseBlock().get(), 2))
                .build(exporter); //asurine_from_tuff


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "tuff_from_gravel")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.DIORITE),
                        Ingredient.ofItems(Items.GRANITE),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.GRAVEL),
                        Ingredient.ofItems(Items.GRAVEL),
                        Ingredient.ofItems(Items.GRAVEL),
                        Ingredient.ofItems(Items.GRAVEL),
                        Ingredient.ofItems(Items.ANDESITE)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,40500))
                .output(new ItemStack(Items.TUFF, 2))
                .build(exporter); //tuff_from_gravel


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "veridium_from_tuff")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.TUFF),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(AllItems.COPPER_NUGGET),
                        Ingredient.ofItems(AllItems.COPPER_NUGGET),
                        Ingredient.ofItems(AllItems.COPPER_NUGGET),
                        Ingredient.ofItems(AllItems.COPPER_NUGGET),
                        Ingredient.ofItems(AllItems.COPPER_NUGGET)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .output(new ItemStack(AllPaletteStoneTypes.VERIDIUM.getBaseBlock().get(), 2))
                .build(exporter); //veridium_from_tuff


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "heart_of_the_sea_from_sea_lantern")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.SEA_LANTERN),
                        Ingredient.ofItems(Items.SEA_LANTERN),
                        Ingredient.ofItems(Items.SEA_LANTERN),
                        Ingredient.ofItems(Items.SEA_LANTERN),
                        Ingredient.ofItems(Items.DIAMOND),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.SEA_PICKLE),
                        Ingredient.ofItems(Items.TURTLE_HELMET)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .requiresHeat(HeatCondition.SUPERHEATED)
                .output(Items.HEART_OF_THE_SEA)
                .build(exporter); //heart_of_the_sea_from_sea_lantern


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "diamond_from_coal_block")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK),
                        Ingredient.ofItems(Items.COAL_BLOCK)
              )
                .requiresHeat(HeatCondition.SUPERHEATED)
                .output(0.15f, Items.DIAMOND)
                .build(exporter); //diamond_from_coal_block


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "coal_block_from_charcoal")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.CHARCOAL),
                        Ingredient.ofItems(Items.STONE)
                )
                .output(0.45f, Items.COAL_BLOCK)
                .build(exporter); //coal_block_from_charcoal


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "deepslate_from_flint")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.FLINT),
                        Ingredient.ofItems(Items.STONE)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,8100))
                .output(Items.DEEPSLATE)
                .build(exporter); //deepslate_from_flint


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "lapis_lazuli_from_cinder_flour")
        )
                .withItemIngredients(
                        Ingredient.ofItems(AllItems.EXP_NUGGET),
                        Ingredient.ofItems(AllItems.CINDER_FLOUR),
                        Ingredient.ofItems(Items.BLUE_DYE)
                )
                .output(Items.LAPIS_LAZULI)
                .build(exporter); //lapis_lazuli_from_cinder_flour


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "calcite_from_gravel")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BONE_MEAL),
                        Ingredient.ofItems(Items.BONE_MEAL),
                        Ingredient.ofItems(Items.GRAVEL)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .output(Items.CALCITE)
                .build(exporter); //calcite_from_gravel


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "nautilus_shell_from_scute")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.AMETHYST_SHARD),
                        Ingredient.ofItems(Items.AMETHYST_SHARD),
                        Ingredient.ofItems(Items.AMETHYST_SHARD),
                        Ingredient.ofItems(Items.AMETHYST_SHARD),
                        Ingredient.ofItems(Items.AMETHYST_CLUSTER),
                        Ingredient.ofItems(Items.AMETHYST_CLUSTER),
                        Ingredient.ofItems(Items.AMETHYST_CLUSTER),
                        Ingredient.ofItems(Items.AMETHYST_BLOCK)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,40500))
                .output(0.85f, Items.BUDDING_AMETHYST)
                .requiresHeat(HeatCondition.SUPERHEATED)
                .build(exporter); //nautilus_shell_from_scute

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


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "netherite_upgrade_from_metals")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.NETHERITE_INGOT),
                        Ingredient.ofItems(Items.DIAMOND_BLOCK),
                        Ingredient.ofItems(AllItems.STURDY_SHEET),
                        Ingredient.ofItems(AllItems.STURDY_SHEET),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(AllItems.BRASS_INGOT),
                        Ingredient.ofItems(Items.NETHERRACK)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.LAVA,81000))
                .requiresHeat(HeatCondition.SUPERHEATED)
                .output(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
                .build(exporter); //netherite_upgrade_from_metals


        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "blaze_rod_from_powder")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.BLAZE_POWDER),
                        Ingredient.ofItems(Items.BLAZE_POWDER)
                )
                .output(Items.BLAZE_ROD)
                .build(exporter); //blaze_rod_from_powder

        //end
        new ProcessingRecipeBuilder<>(
                CompactingRecipe::new,
                new Identifier(CreateExtendedRecipes.MOD_ID, "end_stone_from_yellow_dye")
        )
                .withItemIngredients(
                        Ingredient.ofItems(Items.YELLOW_DYE),
                        Ingredient.ofItems(Items.COBBLESTONE),
                        Ingredient.ofItems(Items.NETHERRACK),
                        Ingredient.ofItems(Items.COBBLED_DEEPSLATE)
                )
                .withFluidIngredients(FluidIngredient.fromFluid(Fluids.WATER,81000))
                .requiresHeat(HeatCondition.SUPERHEATED)
                .output(Items.END_STONE)
                .build(exporter); //end_stone_from_yellow_dye

    }
    @Override
    public String getName() {
        return "CER Compacting Recipes";
    }
}
