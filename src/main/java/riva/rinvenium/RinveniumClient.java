package riva.rinvenium;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import riva.rinvenium.items.EnviniumGlaiveItemRenderer;
import riva.rinvenium.items.RinveniumItems;
import riva.rinvenium.models.RinveniumModelLoader;

public class RinveniumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RinveniumModelLoader.loadModels();
        BuiltinItemRendererRegistry.INSTANCE.register(
                RinveniumItems.ENVINIUM_GLAIVE,
                new EnviniumGlaiveItemRenderer()
        );
    }
}
