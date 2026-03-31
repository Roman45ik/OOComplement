package com.oocomplement.mixin.torch;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(realistictorches.blocks.BlockTorchUnlit.class)
public abstract class MixinTorchUnlit extends Block {
    private MixinTorchUnlit(){ super(Material.WOOD); }
    @Inject(method="<init>", at=@At("RETURN"))
    private void init(CallbackInfo ci){ this.setSoundType(SoundType.WOOD); }
}
