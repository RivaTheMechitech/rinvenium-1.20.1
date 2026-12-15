package riva.rinvenium.models;

import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class EnviniumGlaiveTransforms {
    public static void transform(String texture, MatrixStack matrices, ModelTransformationMode mode, Boolean blocking) {
        matrices.translate(0.5, 0.5, 0.5);
        if (mode.equals(ModelTransformationMode.FIRST_PERSON_LEFT_HAND)) {
            firstPersonLeftHandTransform(texture, matrices, blocking);
        } else if (mode.equals(ModelTransformationMode.FIRST_PERSON_RIGHT_HAND)) {
            firstPersonRightHandTransform(texture, matrices, blocking);
        } else if (mode.equals(ModelTransformationMode.THIRD_PERSON_LEFT_HAND)) {
            thirdPersonLeftHandTransform(texture, matrices, blocking);
        } else if (mode.equals(ModelTransformationMode.THIRD_PERSON_RIGHT_HAND)) {
            thirdPersonRightHandTransform(texture, matrices, blocking);
        }
    }

    private static void firstPersonLeftHandTransform(String texture, MatrixStack matrices, boolean blocking) {
        if (blocking) {
            matrices.translate(-7.5 / 16.0, 4.0 / 16.0, 1.0 / 16.0);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(120));
            matrices.scale(1.18f, 1.18f, 0.66f);
        } else {
            matrices.translate(-1.13 / 16.0, 3.2 / 16.0, 1.13 / 16.0);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25));
            matrices.scale(1.18f, 1.18f, 0.66f);
        }
    }

    private static void firstPersonRightHandTransform(String texture, MatrixStack matrices, boolean blocking) {
        if (blocking) {
            matrices.translate(-7.5 / 16.0, 4.0 / 16.0, 1.0 / 16.0);
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(120));
            matrices.scale(1.18f, 1.18f, 0.66f);
        } else {
            matrices.translate(1.13 / 16.0, 3.2 / 16.0, 1.13 / 16.0);
            matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(90));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25));
            matrices.scale(1.18f, 1.18f, 0.66f);
        }
    }

    private static void thirdPersonLeftHandTransform(String texture, MatrixStack matrices, boolean blocking) {
        if (blocking) {
            matrices.translate(-8.0 / 16.0, -1.0 / 16.0, -0.25 / 16.0);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(120));
            matrices.scale(2.1f, 2.1f, 1f);
        } else {
            matrices.translate(0, 9.25 / 16.0, 0);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(55));
            matrices.scale(2.54f, 2.54f, 1f);
        }
    }

    private static void thirdPersonRightHandTransform(String texture, MatrixStack matrices, boolean blocking) {
        if (blocking) {
            matrices.translate(-8.0 / 16.0, -1.0 / 16.0, -0.25 / 16.0);
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(120));
            matrices.scale(2.1f, 2.1f, 1f);
        } else {
            matrices.translate(0, 9.25 / 16.0, 0);
            matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(90));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(55));
            matrices.scale(2.54f, 2.54f, 1f);
        }
    }
}
