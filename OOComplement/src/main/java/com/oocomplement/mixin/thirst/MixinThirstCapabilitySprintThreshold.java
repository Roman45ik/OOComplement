package com.oocomplement.mixin.thirst;

import com.charles445.simpledifficulty.capability.ThirstCapability;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = ThirstCapability.class, remap = false)
public abstract class MixinThirstCapabilitySprintThreshold {

    @ModifyConstant(method = "checkSprint", constant = @Constant(intValue = 6))
    private int oocomplement$useVanillaLikeSprintThreshold(int original) {
        return 3;
    }
}
