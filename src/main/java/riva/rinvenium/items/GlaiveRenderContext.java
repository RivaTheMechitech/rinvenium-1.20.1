package riva.rinvenium.items;

import net.minecraft.entity.LivingEntity;

public class GlaiveRenderContext {
    private static final ThreadLocal<LivingEntity> CURRENT_HOLDER = new ThreadLocal<>();

    public static void setHolder(LivingEntity entity) {
        CURRENT_HOLDER.set(entity);
    }

    public static LivingEntity getHolder() {
        return CURRENT_HOLDER.get();
    }

    public static void clear() {
        CURRENT_HOLDER.remove();
    }
}
