package com.oocomplement.util;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;

public final class HeatResistanceLogic {
    private HeatResistanceLogic() {
    }

    public static boolean hasVanillaOrSimpleHeatResistance(EntityLivingBase entity, boolean hasSimpleDifficultyHeatResist) {
        return hasSimpleDifficultyHeatResist || entity.isPotionActive(MobEffects.FIRE_RESISTANCE);
    }
}
