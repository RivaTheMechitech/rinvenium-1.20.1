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

        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_default_gui"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_default_gui")), itemModelGenerator.writer);
        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_default_handheld"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_default_handheld")), itemModelGenerator.writer);

        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_aeternum_gui"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_aeternum_gui")), itemModelGenerator.writer);
        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_aeternum_handheld"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_aeternum_handheld")), itemModelGenerator.writer);

        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_terminum_gui"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_terminum_gui")), itemModelGenerator.writer);
        Models.GENERATED.upload(Rinvenium.id("item/envinium_glaive_terminum_handheld"), TextureMap.layer0(Rinvenium.id("item/envinium_glaive_terminum_handheld")), itemModelGenerator.writer);
    }
}
