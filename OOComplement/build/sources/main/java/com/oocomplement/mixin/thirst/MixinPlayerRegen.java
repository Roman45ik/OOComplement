package com.oocomplement.mixin.thirst;

import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import com.oocomplement.util.ThirstHelper;

@Mixin(EntityPlayer.class)
public class MixinPlayerRegen {
    @Redirect(method="onLivingUpdate",
        at=@At(value="INVOKE", target="Lnet/minecraft/entity/player/EntityPlayer;heal(F)V"))
    private void redirectHeal(EntityPlayer p, float amt){
        if(!ThirstHelper.empty(p)) p.heal(amt);
    }
}
