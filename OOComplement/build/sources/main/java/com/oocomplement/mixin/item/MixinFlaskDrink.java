package com.oocomplement.mixin.item;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import com.oocomplement.util.FlaskHelper;

@Mixin(targets="com.charles445.simpledifficulty.item.ItemLeatherFlask")
public class MixinFlaskDrink {
    @Inject(method="onItemUseFinish", at=@At("RETURN"))
    private void onDrink(ItemStack s, net.minecraft.world.World w,
                        net.minecraft.entity.EntityLivingBase e,
                        CallbackInfoReturnable<ItemStack> cir){
        FlaskHelper.set(s, FlaskHelper.EMPTY);
    }
}
