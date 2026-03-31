package com.oocomplement.mixin.item;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={
        "com.charles445.simpledifficulty.item.ItemLeatherFlask",
        "com.charles445.simpledifficulty.item.ItemIronFlask",
//"com.charles445.simpledifficulty.item.ItemDragonFlask"
})
public abstract class MixinFlask {
    @Inject(
            method = "onItemRightClick(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;)Lnet/minecraft/util/ActionResult;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void ensureNBT(net.minecraft.world.World w, net.minecraft.entity.player.EntityPlayer p,
                           net.minecraft.util.EnumHand h,
                           CallbackInfoReturnable<?> cir){
        ItemStack s = p.getHeldItem(h);
        if(!s.hasTagCompound()){
            s.setTagCompound(new net.minecraft.nbt.NBTTagCompound());
            s.getTagCompound().setInteger("State", 0);
        }
    }
}
