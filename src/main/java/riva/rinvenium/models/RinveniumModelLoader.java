package riva.rinvenium.models;

import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import riva.rinvenium.Rinvenium;

public class RinveniumModelLoader {
    public static void loadModels() {
        ModelLoadingPlugin.register(pluginContext -> pluginContext.addModels(
                Rinvenium.id("item/envinium_glaive_default_handheld"),
                Rinvenium.id("item/envinium_glaive_default_gui"),
                Rinvenium.id("item/envinium_glaive_aeternum_handheld"),
                Rinvenium.id("item/envinium_glaive_aeternum_gui"),
                Rinvenium.id("item/envinium_glaive_terminum_handheld"),
                Rinvenium.id("item/envinium_glaive_terminum_gui")
        ));
    }
}
