package org.minechestplate.client.utils;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.minechestplate.client.utils.datagen.CERRecipeProvider;
import org.minechestplate.client.utils.datagen.recipes.*;

public class CERDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		//recipes
		pack.addProvider(CERRecipeProvider::new);
		pack.addProvider(CERMixingRecipeProvider::new);
		pack.addProvider(CERCompactingRecipeProvider::new);
		pack.addProvider(CERDeployingRecipeProvider::new);
		pack.addProvider(CERFanRecipeProvider::new);
		pack.addProvider(CERCrushingRecipeProvider::new);
		pack.addProvider(CERFillingRecipeProvider::new);

	}
}
