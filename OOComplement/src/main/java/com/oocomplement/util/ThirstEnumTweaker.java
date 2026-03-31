package com.oocomplement.util;

import com.charles445.simpledifficulty.api.thirst.ThirstEnum;
import com.oocomplement.config.OOComplementConfig;

import java.lang.reflect.Field;

public final class ThirstEnumTweaker {
    private static Field thirstField;
    private static Field saturationField;
    private static Field dirtyField;
    private static boolean initialized;

    private ThirstEnumTweaker() {
    }

    public static void applyFromConfig() {
        ensureInitialized();

        apply(ThirstEnum.NORMAL,
                OOComplementConfig.normalThirst,
                OOComplementConfig.normalSaturation,
                OOComplementConfig.normalDirtyChance);

        apply(ThirstEnum.RAIN,
                OOComplementConfig.rainThirst,
                OOComplementConfig.rainSaturation,
                OOComplementConfig.rainDirtyChance);

        apply(ThirstEnum.PURIFIED,
                OOComplementConfig.purifiedThirst,
                OOComplementConfig.purifiedSaturation,
                OOComplementConfig.purifiedDirtyChance);
    }

    private static void ensureInitialized() {
        if (initialized) {
            return;
        }

        try {
            thirstField = ThirstEnum.class.getDeclaredField("thirst");
            saturationField = ThirstEnum.class.getDeclaredField("saturation");
            dirtyField = ThirstEnum.class.getDeclaredField("dirty");

            thirstField.setAccessible(true);
            saturationField.setAccessible(true);
            dirtyField.setAccessible(true);
            initialized = true;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("OOComplement: failed to access ThirstEnum fields", e);
        }
    }

    private static void apply(ThirstEnum thirstEnum, int thirst, float saturation, float dirtyChance) {
        try {
            thirstField.setInt(thirstEnum, thirst);
            saturationField.setFloat(thirstEnum, saturation);
            dirtyField.setFloat(thirstEnum, dirtyChance);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("OOComplement: failed to apply thirst config to " + thirstEnum.name(), e);
        }
    }
}
