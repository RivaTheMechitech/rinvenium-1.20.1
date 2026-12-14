package riva.rinvenium.items;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import riva.rinvenium.items.skins.SkinHandler;

public class EnviniumGlaiveItem extends SwordItem {
    public static final SkinHandler handler = new SkinHandler("default", "aeternum", "terminum");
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
}
