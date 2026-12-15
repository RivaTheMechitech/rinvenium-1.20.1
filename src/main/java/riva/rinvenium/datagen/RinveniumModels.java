package riva.rinvenium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.*;
import net.minecraft.util.Identifier;
import riva.rinvenium.Rinvenium;

import java.util.Optional;

public class RinveniumModels extends FabricModelProvider {
    public RinveniumModels(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        Identifier minecraft = Identifier.of("minecraft", "builtin/entity");
        assert minecraft != null;
        new Model(Optional.of(minecraft), Optional.empty()).upload(Rinvenium.id("item/envinium_glaive"), new TextureMap(), itemModelGenerator.writer);

        generateEnviniumGlaiveItemModels(itemModelGenerator, "default");
        generateEnviniumGlaiveItemModels(itemModelGenerator, "aeternum");
        generateEnviniumGlaiveItemModels(itemModelGenerator, "terminum");
    }

    private void generateEnviniumGlaiveItemModels(ItemModelGenerator itemModelGenerator, String skin) {
        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_" + skin + "_gui"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_" + skin  +"_gui")), itemModelGenerator.writer);
        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_" + skin + "_handheld"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_" + skin + "_handheld")), itemModelGenerator.writer);
    }
}
