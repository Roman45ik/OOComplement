package com.oocomplement.util;

import net.minecraft.entity.player.EntityPlayer;
import com.charles445.simpledifficulty.api.thirst.IThirst;
import com.charles445.simpledifficulty.api.thirst.CapabilityThirst;

public class ThirstHelper {
    public static IThirst get(EntityPlayer p){ return p.getCapability(CapabilityThirst.THIRST_CAPABILITY, null); }
    public static int level(EntityPlayer p){ IThirst t = get(p); return t != null ? t.getThirstLevel() : 20; }
    public static int max(EntityPlayer p){ IThirst t = get(p); return t != null ? t.getMaxThirst() : 20; }
    public static boolean empty(EntityPlayer p){ return level(p) <= 0; }
    public static boolean full(EntityPlayer p){ return level(p) >= max(p); }
}
