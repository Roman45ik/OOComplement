package com.oocomplement.mixin.torch;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(realistictorches.blocks.BlockTorchSmoldering.class)
public abstract class MixinTorchSmoldering extends Block {
    private MixinTorchSmoldering(){ super(Material.WOOD); }
    @Inject(method="<init>", at=@At("RETURN"))
    private void init(CallbackInfo ci){ this.setSoundType(SoundType.WOOD); }
}
