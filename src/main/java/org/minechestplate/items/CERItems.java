package org.minechestplate.items;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

public class CERItems {

    public static final Item CALCITE_DUST = registerItem("calcite_dust",
            new Item(new FabricItemSettings()));

    public static final Item RAW_SLIME_BALL = registerItem("raw_slime_ball",
            new Item(new FabricItemSettings()));

    //reg
    private static Item registerItem(String path, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(CreateExtendedRecipes.MOD_ID, path), item);

    }

    public static void registerCERItems() {}
}