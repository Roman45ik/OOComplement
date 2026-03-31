package com.oocomplement.mixin.torch;

import com.chaosthedude.realistictorches.blocks.BlockRealisticTorch;
import com.oocomplement.util.BlockPropertyHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BlockRealisticTorch.class, remap = false)
public abstract class MixinBlockRealisticTorch {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void oocomplement$makeWooden(CallbackInfo ci) {
        BlockPropertyHelper.makeTorchWoodLike((BlockRealisticTorch) (Object) this);
    }
}
