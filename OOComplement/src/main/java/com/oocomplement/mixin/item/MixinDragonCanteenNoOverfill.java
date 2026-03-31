package com.oocomplement.mixin.item;

import com.charles445.simpledifficulty.api.SDCapabilities;
import com.charles445.simpledifficulty.api.config.QuickConfig;
import com.charles445.simpledifficulty.api.thirst.IThirstCapability;
import com.charles445.simpledifficulty.api.thirst.ThirstEnumBlockPos;
import com.charles445.simpledifficulty.api.thirst.ThirstUtil;
import com.charles445.simpledifficulty.item.ItemDragonCanteen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemDragonCanteen.class, remap = false)
public abstract class MixinDragonCanteenNoOverfill {

    @Inject(method = "func_77659_a", at = @At("HEAD"), cancellable = true)
    private void oocomplement$preventScoopingWhenFull(World world, EntityPlayer player, EnumHand hand,
                                                      CallbackInfoReturnable<ActionResult<ItemStack>> cir) {
        ItemStack stack = player.getHeldItem(hand);
        ItemDragonCanteen canteen = (ItemDragonCanteen) (Object) this;
        if (!canteen.isCanteenFull(stack)) {
            return;
        }

        ThirstEnumBlockPos water = ThirstUtil.traceWater(player);
        if (water == null) {
            return;
        }

        IThirstCapability thirst = SDCapabilities.getThirstData(player);
        if (thirst != null && (!QuickConfig.isThirstEnabled() || thirst.isThirsty())) {
            player.setActiveHand(hand);
            cir.setReturnValue(new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack));
            return;
        }

        cir.setReturnValue(new ActionResult<ItemStack>(EnumActionResult.FAIL, stack));
    }
}
