package org.minechestplate;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.loader.api.FabricLoader;
import org.minechestplate.items.CERItemGroup;
import org.minechestplate.items.CERItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateExtendedRecipes implements ModInitializer {
	public static final String MOD_ID = "extended-recipes";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	String version = FabricLoader.getInstance()
			.getModContainer("extended-recipes")
			.map(container -> container.getMetadata().getVersion().getFriendlyString())
			.orElse("Unknown");

	@Override
	public void onInitialize() {

		CERItems.registerCERItems();
		CERItemGroup.registerCERItemGroup();

		LOGGER.info("Create Extended Recipes v{} initializing!", version);
	}
}