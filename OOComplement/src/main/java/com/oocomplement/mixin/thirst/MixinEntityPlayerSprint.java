package com.oocomplement.mixin.thirst;

import com.charles445.simpledifficulty.api.SDCapabilities;
import com.charles445.simpledifficulty.api.config.QuickConfig;
import com.charles445.simpledifficulty.api.thirst.IThirstCapability;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPlayer.class)
public abstract class MixinEntityPlayerSprint {
    private static final int SPRINT_BLOCK_THRESHOLD = 3;

    @Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
    private void oocomplement$preventSprintWhenTooThirsty(boolean sprinting, CallbackInfo ci) {
        if (!sprinting || !QuickConfig.isThirstEnabled()) {
            return;
        }

        EntityPlayer player = (EntityPlayer) (Object) this;
        IThirstCapability thirst = SDCapabilities.getThirstData(player);
        if (thirst != null && thirst.getThirstLevel() <= SPRINT_BLOCK_THRESHOLD) {
            ci.cancel();
        }
    }
}
