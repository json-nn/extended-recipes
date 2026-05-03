package org.minechestplate.client.utils.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import org.minechestplate.items.CERItems;

public class CERModelProvider extends FabricModelProvider {
    public CERModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

        //bone
        itemModelGenerator.register(CERItems.CALCITE_DUST, Models.GENERATED);

        //slime
        itemModelGenerator.register(CERItems.RAW_SLIME_BALL, Models.GENERATED);


    }
}
