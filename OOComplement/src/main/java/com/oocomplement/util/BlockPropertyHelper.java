package com.oocomplement.util;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public final class BlockPropertyHelper {
    private static final String[] BLOCK_MATERIAL_FIELD_NAMES = {"blockMaterial", "field_149764_J"};

    private BlockPropertyHelper() {
    }

    public static void makeRainCollectorWoodLike(Block block) {
        block.setHardness(2.5F);
        block.setResistance(2.5F);
        block.setHarvestLevel("axe", 0);
        block.setSoundType(SoundType.WOOD);
        setMaterial(block, Material.WOOD);
    }

    public static void makeTorchWoodLike(Block block) {
        block.setHarvestLevel("axe", 0);
        block.setSoundType(SoundType.WOOD);
        setMaterial(block, Material.WOOD);
    }

    private static void setMaterial(Block block, Material material) {
        Field field = findField(block.getClass(), BLOCK_MATERIAL_FIELD_NAMES);
        if (field == null) {
            throw new IllegalStateException("Unable to find Block material field for " + block.getClass().getName());
        }

        try {
            field.setAccessible(true);
            if ((field.getModifiers() & Modifier.FINAL) != 0) {
                Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.setInt(field, field.getModifiers() & ~Modifier.FINAL);
            }
            field.set(block, material);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to update block material for " + block.getClass().getName(), e);
        }
    }

    private static Field findField(Class<?> type, String[] names) {
        Class<?> current = type;
        while (current != null) {
            for (String name : names) {
                try {
                    return current.getDeclaredField(name);
                } catch (NoSuchFieldException ignored) {
                }
            }
            current = current.getSuperclass();
        }
        return null;
    }
}
