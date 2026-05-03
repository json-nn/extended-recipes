package org.minechestplate.client.utils;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.minechestplate.client.utils.datagen.CERItemTagProvider;
import org.minechestplate.client.utils.datagen.CERModelProvider;
import org.minechestplate.client.utils.datagen.CERRecipeProvider;
import org.minechestplate.client.utils.datagen.lang.CEREnUsLangProvider;

public class CERDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(CERItemTagProvider::new);
		pack.addProvider(CERRecipeProvider::new);
		pack.addProvider(CERModelProvider::new);
		pack.addProvider(CEREnUsLangProvider::new);

	}
}
