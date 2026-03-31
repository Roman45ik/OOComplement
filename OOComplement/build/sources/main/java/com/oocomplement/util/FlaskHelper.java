package com.oocomplement.util;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class FlaskHelper {
    public static final int EMPTY=0, DIRTY=1, CLEAN=2;

    public static int get(ItemStack s){ if(!s.hasTagCompound()) return EMPTY; return s.getTagCompound().getInteger("State"); }
    public static void set(ItemStack s, int st){ if(!s.hasTagCompound()) s.setTagCompound(new NBTTagCompound()); s.getTagCompound().setInteger("State", st); }
}
