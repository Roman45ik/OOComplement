package com.oocomplement.mixin.simpledifficulty;

import com.charles445.simpledifficulty.capability.TemperatureCapability;
import com.oocomplement.util.HeatResistanceLogic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = TemperatureCapability.class, remap = false)
public abstract class MixinTemperatureCapability {

    @Redirect(
            method = "tickUpdate",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/player/EntityPlayer;func_70644_a(Lnet/minecraft/potion/Potion;)Z",
                    ordinal = 0
            )
    )
    private boolean oocomplement$treatFireResistanceAsHeatResistance(EntityPlayer player, Potion potion) {
        return HeatResistanceLogic.hasVanillaOrSimpleHeatResistance(player, player.isPotionActive(potion));
    }
}
