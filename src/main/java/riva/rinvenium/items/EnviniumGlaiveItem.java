package riva.rinvenium.items;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import riva.rinvenium.items.skins.SkinHandler;

import java.util.Objects;

public class EnviniumGlaiveItem extends SwordItem {
    public static final SkinHandler handler = new SkinHandler("default", "aeternum", "terminum");
    static final int MAX_PARRY_TICKS = 10;
    public EnviniumGlaiveItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        BlockPos pos = context.getBlockPos();
        BlockState state = context.getWorld().getBlockState(pos);
        Block block = state.getBlock();
        if (block.equals(Blocks.SMITHING_TABLE)) {
            assert context.getPlayer() != null;
            if (context.getPlayer().isSneaking()) {
                ItemStack stack = context.getStack();
                handler.incrementSkin(stack);
            }
        }

        return super.useOnBlock(context);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        stack.getOrCreateNbt().putBoolean("Parried", false);
        user.setCurrentHand(hand);
        return TypedActionResult.consume(stack);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient && user instanceof PlayerEntity player) {
            applyCooldownAndReset(player, stack);
        }
        return stack;
    }

    private void applyCooldownAndReset(PlayerEntity player, ItemStack stack) {
        boolean didParry = stack.hasNbt() && Objects.requireNonNull(stack.getNbt()).getBoolean("Parried");
        player.getItemCooldownManager().set(this, didParry ? 20 : 40);
        if (stack.hasNbt()) {
            assert stack.getNbt() != null;
            stack.getNbt().putBoolean("Parried", false);
        }
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.NONE;
    }

    @Override
    public int getMaxUseTime(ItemStack stack) {
        return MAX_PARRY_TICKS;
    }

    @Override
    public int getItemBarColor(ItemStack stack) {
        return 0xFDC211;
    }

    @Override
    public void onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        if (!world.isClient && user instanceof PlayerEntity player) {
            applyCooldownAndReset(player, stack);
        }
    }

    @Override
    public boolean isItemBarVisible(ItemStack stack) {
        return isActivelyParryingClient(stack);
    }

    @Override
    public int getItemBarStep(ItemStack stack) {
        return getClientParryStep(stack);
    }

    @net.fabricmc.api.Environment(net.fabricmc.api.EnvType.CLIENT)
    private boolean isActivelyParryingClient(ItemStack stack) {
        PlayerEntity player = net.minecraft.client.MinecraftClient.getInstance().player;
        return player != null && player.isUsingItem() && player.getActiveItem() == stack;
    }

    @net.fabricmc.api.Environment(net.fabricmc.api.EnvType.CLIENT)
    private int getClientParryStep(ItemStack stack) {
        PlayerEntity player = net.minecraft.client.MinecraftClient.getInstance().player;
        if (player != null && player.isUsingItem() && player.getActiveItem() == stack) {
            return (player.getItemUseTimeLeft() * 13) / MAX_PARRY_TICKS;
        }
        return 0;
    }

}
