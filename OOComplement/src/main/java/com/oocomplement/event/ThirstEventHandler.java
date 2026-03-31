package com.oocomplement.event;

import com.charles445.simpledifficulty.api.SDCapabilities;
import com.charles445.simpledifficulty.api.config.QuickConfig;
import com.charles445.simpledifficulty.api.thirst.IThirstCapability;
import com.oocomplement.OOComplement;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = OOComplement.MOD_ID)
public final class ThirstEventHandler {
    private static final int SPRINT_BLOCK_THRESHOLD = 3;

    private ThirstEventHandler() {
    }

    @SubscribeEvent
    public static void onPlayerHeal(LivingHealEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || !QuickConfig.isThirstEnabled()) {
            return;
        }

        EntityPlayer player = (EntityPlayer) event.getEntityLiving();
        IThirstCapability thirst = SDCapabilities.getThirstData(player);
        if (thirst != null && thirst.getThirstLevel() <= 0) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !QuickConfig.isThirstEnabled()) {
            return;
        }

        EntityPlayer player = event.player;
        if (player.world.isRemote || !player.isSprinting()) {
            return;
        }

        IThirstCapability thirst = SDCapabilities.getThirstData(player);
        if (thirst != null && thirst.getThirstLevel() <= SPRINT_BLOCK_THRESHOLD) {
            player.setSprinting(false);
        }
    }
}
