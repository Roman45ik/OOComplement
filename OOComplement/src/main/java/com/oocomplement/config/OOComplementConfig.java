package com.oocomplement.config;

import com.oocomplement.OOComplement;
import com.oocomplement.util.ThirstEnumTweaker;
import net.minecraftforge.common.config.Configuration;

import java.io.File;

public final class OOComplementConfig {
    private static final String CATEGORY_THIRST = "thirst_enum";

    private static Configuration configuration;

    public static int normalThirst = 3;
    public static float normalSaturation = 0.3F;
    public static float normalDirtyChance = 0.75F;

    public static int rainThirst = 1;
    public static float rainSaturation = 0.05F;
    public static float rainDirtyChance = 0.0F;

    public static int purifiedThirst = 6;
    public static float purifiedSaturation = 3.0F;
    public static float purifiedDirtyChance = 0.0F;

    private OOComplementConfig() {
    }

    public static void init(File configDir) {
        if (configuration == null) {
            configuration = new Configuration(new File(configDir, OOComplement.MOD_ID + ".cfg"));
        }
        load();
    }

    public static void load() {
        if (configuration == null) {
            return;
        }

        configuration.setCategoryComment(CATEGORY_THIRST,
                "Настройки воды из SimpleDifficulty ThirstEnum.\n"
                        + "thirst = сколько капель восстанавливается\n"
                        + "saturation = сколько насыщения жажды дается\n"
                        + "dirty = шанс получить эффект жажды");

        normalThirst = configuration.getInt("normal.thirst", CATEGORY_THIRST, normalThirst, 0, 20,
                "NORMAL (грязная вода): количество восстанавливаемой жажды");
        normalSaturation = configuration.getFloat("normal.saturation", CATEGORY_THIRST, normalSaturation, 0.0F, 20.0F,
                "NORMAL (грязная вода): насыщение");
        normalDirtyChance = configuration.getFloat("normal.dirty", CATEGORY_THIRST, normalDirtyChance, 0.0F, 1.0F,
                "NORMAL (грязная вода): шанс получить эффект жажды");

        rainThirst = configuration.getInt("rain.thirst", CATEGORY_THIRST, rainThirst, 0, 20,
                "RAIN (дождевая вода): количество восстанавливаемой жажды");
        rainSaturation = configuration.getFloat("rain.saturation", CATEGORY_THIRST, rainSaturation, 0.0F, 20.0F,
                "RAIN (дождевая вода): насыщение");
        rainDirtyChance = configuration.getFloat("rain.dirty", CATEGORY_THIRST, rainDirtyChance, 0.0F, 1.0F,
                "RAIN (дождевая вода): шанс получить эффект жажды");

        purifiedThirst = configuration.getInt("purified.thirst", CATEGORY_THIRST, purifiedThirst, 0, 20,
                "PURIFIED (чистая вода): количество восстанавливаемой жажды");
        purifiedSaturation = configuration.getFloat("purified.saturation", CATEGORY_THIRST, purifiedSaturation, 0.0F, 20.0F,
                "PURIFIED (чистая вода): насыщение");
        purifiedDirtyChance = configuration.getFloat("purified.dirty", CATEGORY_THIRST, purifiedDirtyChance, 0.0F, 1.0F,
                "PURIFIED (чистая вода): шанс получить эффект жажды");

        if (configuration.hasChanged()) {
            configuration.save();
        }

        ThirstEnumTweaker.applyFromConfig();
    }
}
