package de.dao.mod;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class Qi {
    public static final int MAX = 100;

    private static final AttachmentType<Integer> QI = AttachmentRegistry.create(
            DaoMod.id("qi"),
            builder -> builder.initializer(() -> 0).persistent(Codec.INT).copyOnDeath());

    public static int get(ServerPlayer player) {
        return player.getAttachedOrCreate(QI);
    }

    public static void set(ServerPlayer player, int value) {
        player.setAttached(QI, Math.max(0, Math.min(MAX, value)));
    }

    public static void show(ServerPlayer player) {
        player.sendOverlayMessage(Component.translatable("message.dao.qi", get(player), MAX));
    }

    public static void init() {
    }
}
