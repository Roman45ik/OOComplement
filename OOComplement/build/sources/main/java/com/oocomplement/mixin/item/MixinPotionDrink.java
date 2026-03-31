package com.oocomplement.mixin.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import com.oocomplement.util.ThirstHelper;

@Mixin(net.minecraft.item.ItemPotion.class)
public class MixinPotionDrink {
    @Inject(method="onItemUseFinish", at=@At("HEAD"), cancellable=true)
    private void onDrink(ItemStack s, World w, EntityLivingBase e, CallbackInfoReturnable<ItemStack> cir){
        if(e instanceof EntityPlayer){
            EntityPlayer p=(EntityPlayer)e;
            if(s.getMetadata()==0 && ThirstHelper.full(p)){
                cir.setReturnValue(s);
            }
        }
    }
}
