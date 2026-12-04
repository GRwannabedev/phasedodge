package com.phasedodge.network;

import com.phasedodge.DodgeHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Client -> server: "I pressed dodge". Carries no data. */
public class DodgePacket {
    public DodgePacket() {
    }

    public static void encode(DodgePacket msg, FriendlyByteBuf buf) {
    }

    public static DodgePacket decode(FriendlyByteBuf buf) {
        return new DodgePacket();
    }

    public static void handle(DodgePacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        context.enqueueWork(() -> {
            ServerPlayer sender = context.getSender();
            if (sender != null) {
                DodgeHandler.tryDodge(sender);
            }
        });
        context.setPacketHandled(true);
    }
}
