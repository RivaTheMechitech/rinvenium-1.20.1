package riva.rinvenium.models;

import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import riva.rinvenium.Rinvenium;

public class RinveniumModelLoader {
    public static void loadModels() {
        loadEnviniumGlaiveModels("default");
        loadEnviniumGlaiveModels("aeternum");
        loadEnviniumGlaiveModels("terminum");
    }

    private static void loadEnviniumGlaiveModels(String skin) {
        ModelLoadingPlugin.register(pluginContext -> pluginContext.addModels(
                Rinvenium.id("item/envinium_glaive_" + skin + "_handheld"),
                Rinvenium.id("item/envinium_glaive_" + skin + "_gui")
        ));
    }
}
