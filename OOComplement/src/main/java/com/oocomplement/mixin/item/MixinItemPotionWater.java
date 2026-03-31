package com.oocomplement.mixin.item;

import com.charles445.simpledifficulty.api.SDCapabilities;
import com.charles445.simpledifficulty.api.config.QuickConfig;
import com.charles445.simpledifficulty.api.thirst.IThirstCapability;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemPotion.class)
public abstract class MixinItemPotionWater {

    @Inject(method = "onItemRightClick", at = @At("HEAD"), cancellable = true)
    private void oocomplement$blockWaterBottleWhenThirstFull(World world, EntityPlayer player, EnumHand hand,
                                                             CallbackInfoReturnable<ActionResult<ItemStack>> cir) {
        if (!QuickConfig.isThirstEnabled()) {
            return;
        }

        ItemStack stack = player.getHeldItem(hand);
        if (PotionUtils.getPotionFromItem(stack) != PotionTypes.WATER) {
            return;
        }

        IThirstCapability thirst = SDCapabilities.getThirstData(player);
        if (thirst != null && !thirst.isThirsty()) {
            cir.setReturnValue(new ActionResult<>(EnumActionResult.FAIL, stack));
        }
    }
}
