package com.oocomplement.mixin.torch;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.charles445.realistictorches.blocks.BlockTorchLit")
@Mixin(targets = "com.charles445.realistictorches.blocks.BlockTorchUnlit")
@Mixin(targets = "com.charles445.realistictorches.blocks.BlockTorchSmoldering")
public abstract class MixinTorchLit extends Block {
    private MixinTorchLit(){ super(Material.WOOD); }
    @Inject(method="<init>", at=@At("RETURN"))
    private void init(CallbackInfo ci){ this.setSoundType(SoundType.WOOD); }
}
