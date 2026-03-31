package com.oocomplement.mixin.raincollector;

import net.minecraft.block.SoundType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.charles445.simpledifficulty.block.BlockRainCollector")
public abstract class MixinRainCollector {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(CallbackInfo ci) {
        ((net.minecraft.block.Block)(Object)this).setHardness(2.5F);
        ((net.minecraft.block.Block)(Object)this).setResistance(2.5F);
        ((net.minecraft.block.Block)(Object)this).setSoundType(SoundType.WOOD);
    }
}