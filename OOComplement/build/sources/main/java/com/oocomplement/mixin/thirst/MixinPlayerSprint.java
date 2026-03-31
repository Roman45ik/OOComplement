package com.oocomplement.mixin.thirst;

import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.oocomplement.util.ThirstHelper;

@Mixin(EntityPlayer.class)
public class MixinPlayerSprint {
    @Inject(method="onLivingUpdate", at=@At("HEAD"))
    private void tick(CallbackInfo ci){
        EntityPlayer p = (EntityPlayer)(Object)this;
        if(ThirstHelper.level(p) <= 3) p.setSprinting(false);
    }
}
