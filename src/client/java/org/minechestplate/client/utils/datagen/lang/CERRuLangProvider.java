package org.minechestplate.client.utils.datagen.lang;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import org.minechestplate.items.CERItems;

public class CERRuLangProvider extends FabricLanguageProvider {
    public CERRuLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "en_us");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {

        translationBuilder.add(CERItems.CALCITE_DUST, "Calcite Dust");
        translationBuilder.add(CERItems.RAW_SLIME_BALL, "Raw Slime Ball");

    }
}
