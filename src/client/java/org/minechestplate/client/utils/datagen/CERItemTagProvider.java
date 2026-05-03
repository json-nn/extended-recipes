package org.minechestplate.client.utils.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.minechestplate.items.CERItems;

import java.util.concurrent.CompletableFuture;

public class CERItemTagProvider extends FabricTagProvider.ItemTagProvider {

    ///bone
    public static final TagKey<Item> BONE_DUST = TagKey.of(RegistryKeys.ITEM, new Identifier("c", "bone_dust"));
    public static final TagKey<Item> DUSTS_BONE = TagKey.of(RegistryKeys.ITEM, new Identifier("c", "dusts/bone"));

    //slime
    public static final TagKey<Item> RAW_SLIMEBALL = TagKey.of(RegistryKeys.ITEM, new Identifier("c", "raw_slimeball"));
    public static final TagKey<Item> SLIME_RAW_MATERIALS = TagKey.of(RegistryKeys.ITEM, new Identifier("c", "raw_materials/slime"));

    //other
    public static final TagKey<Item> DUSTS = TagKey.of(RegistryKeys.ITEM, new Identifier("c", "dusts"));

    public CERItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {

        //bone
        getOrCreateTagBuilder(BONE_DUST)
                .add(CERItems.CALCITE_DUST);

        getOrCreateTagBuilder(DUSTS_BONE)
                .add(CERItems.CALCITE_DUST);

        //slime
        getOrCreateTagBuilder(RAW_SLIMEBALL)
                .add(CERItems.RAW_SLIME_BALL);

        getOrCreateTagBuilder(SLIME_RAW_MATERIALS)
                .add(CERItems.RAW_SLIME_BALL);

        //other
        getOrCreateTagBuilder(DUSTS)
                .add(CERItems.CALCITE_DUST);

    }
}
