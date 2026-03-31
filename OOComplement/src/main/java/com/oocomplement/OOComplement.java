package com.oocomplement;

import com.oocomplement.config.OOComplementConfig;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(
        modid = OOComplement.MOD_ID,
        name = OOComplement.NAME,
        version = OOComplement.VERSION,
        dependencies = "required-after:simpledifficulty;required-after:realistictorches"
)
public class OOComplement {
    public static final String MOD_ID = "oocomplement";
    public static final String NAME = "OOComplement";
    public static final String VERSION = "1.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        OOComplementConfig.init(event.getModConfigurationDirectory());
    }
}
