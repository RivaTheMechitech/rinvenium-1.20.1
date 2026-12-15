package riva.rinvenium.items;

import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import riva.rinvenium.Rinvenium;
import riva.rinvenium.models.EnviniumGlaiveTransforms;

import java.util.Arrays;

public class EnviniumGlaiveItemRenderer implements BuiltinItemRendererRegistry.DynamicItemRenderer {
    final ModelTransformationMode[] handheldTransforms = {ModelTransformationMode.FIRST_PERSON_LEFT_HAND, ModelTransformationMode.FIRST_PERSON_RIGHT_HAND, ModelTransformationMode.THIRD_PERSON_LEFT_HAND, ModelTransformationMode.THIRD_PERSON_RIGHT_HAND};

    @Override
    public void render(ItemStack stack, ModelTransformationMode mode, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        MinecraftClient client = MinecraftClient.getInstance();
        ItemRenderer itemRenderer = client.getItemRenderer();

        String displayMode = Arrays.stream(handheldTransforms).toList().contains(mode) ? "_handheld" : "_gui";

        String texture = "_" + EnviniumGlaiveItem.handler.getCurrentSkinName(stack);

        Identifier modelId = Identifier.of(Rinvenium.MOD_ID, "item/envinium_glaive" + texture + displayMode);

        BakedModel enviniumGlaiveModel = client.getBakedModelManager().getModel(modelId);

        LivingEntity holder = GlaiveRenderContext.getHolder();
        boolean isBlocking = holder != null && holder.isUsingItem() && holder.getActiveItem() == stack;

        matrices.push();
        EnviniumGlaiveTransforms.transform(texture, matrices, mode, isBlocking);
        itemRenderer.renderItem(stack, ModelTransformationMode.NONE, false, matrices, vertexConsumers, light, overlay, enviniumGlaiveModel);
        matrices.pop();
    }
}
