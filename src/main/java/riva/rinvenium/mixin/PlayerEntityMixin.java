package riva.rinvenium.mixin;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import riva.rinvenium.items.RinveniumItems;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {
    @Unique
    private boolean rinvenium$heavyParried = false;

    @ModifyVariable(method = "damage", at = @At("HEAD"), argsOnly = true)
    private float modifyDamage(float amount) {
        PlayerEntity holder = (PlayerEntity) (Object) this;

        boolean isBlocking = holder.isUsingItem()
            && holder.getActiveItem().getItem().equals(RinveniumItems.ENVINIUM_GLAIVE);

        rinvenium$heavyParried = false;

        if (!isBlocking) return amount;

        if (!holder.getWorld().isClient) {
            holder.getActiveItem().getOrCreateNbt().putBoolean("Parried", true);
            holder.stopUsingItem();
        }

        if (amount > holder.getMaxHealth() / 2) {
            rinvenium$heavyParried = true;
            return 0;
        }

        return amount / 2;
    }

    @Inject(method = "damage", at = @At("RETURN"))
    private void stunAttacker(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (!rinvenium$heavyParried) return;

        if (source.getAttacker() instanceof PlayerEntity attacker) {
            ItemStack stack = attacker.getMainHandStack();

            attacker.getItemCooldownManager().set(stack.getItem(), 100);
        }
    }
}
