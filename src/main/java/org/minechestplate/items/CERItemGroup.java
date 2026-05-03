package org.minechestplate.items;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.minechestplate.CreateExtendedRecipes;

public class CERItemGroup {
    public static final ItemGroup CERecipes = Registry.register(
            Registries.ITEM_GROUP,
            new Identifier(CreateExtendedRecipes.MOD_ID, "extended-recipes"),
            FabricItemGroup.builder()
                    .displayName(Text.translatable("Create: Extended Recipes"))
                    .icon(() -> new ItemStack(CERItems.CALCITE_DUST))
                    .entries((displayContext, entries) -> {
                        Registries.ITEM.getIds().forEach(id -> {
                            if (id.getNamespace().equals(CreateExtendedRecipes.MOD_ID)) {
                                Item item = Registries.ITEM.get(id);
                                entries.add(item);
                            }
                        });
                    })
                    .build()
    );
    public static void registerCERItemGroup() {}
}

