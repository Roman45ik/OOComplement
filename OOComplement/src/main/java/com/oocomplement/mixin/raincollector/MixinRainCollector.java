package com.oocomplement.mixin.raincollector;

import com.charles445.simpledifficulty.block.BlockRainCollector;
import com.oocomplement.util.BlockPropertyHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BlockRainCollector.class, remap = false)
public abstract class MixinRainCollector {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void oocomplement$modifyCollector(CallbackInfo ci) {
        BlockPropertyHelper.makeRainCollectorWoodLike((BlockRainCollector) (Object) this);
    }
}
