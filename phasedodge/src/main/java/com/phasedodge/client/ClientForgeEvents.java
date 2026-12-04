package com.phasedodge.client;

import com.phasedodge.PhaseDodge;
import com.phasedodge.network.DodgePacket;
import com.phasedodge.network.NetworkHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = PhaseDodge.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ClientForgeEvents {
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();

        while (ClientModEvents.DODGE_KEY.consumeClick()) {
            if (mc.player == null || mc.screen != null) {
                continue;
            }
            NetworkHandler.CHANNEL.sendToServer(new DodgePacket());
        }
    }
}
