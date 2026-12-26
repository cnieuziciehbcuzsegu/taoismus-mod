package de.dao.mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;

/** Schleichen und still stehen = meditieren. */
public final class Meditation {
    private static final Map<UUID, BlockPos> LAST_POS = new HashMap<>();

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 20 != 0) {
                return;
            }
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                tick(player);
            }
        });
    }

    private static void tick(ServerPlayer player) {
        if (!player.isShiftKeyDown() || !player.onGround() || player.isSpectator()) {
            LAST_POS.remove(player.getUUID());
            return;
        }
        BlockPos pos = player.blockPosition();
        if (!pos.equals(LAST_POS.put(player.getUUID(), pos))) {
            return;
        }
        ServerLevel level = (ServerLevel) player.level();
        int gain = 2;
        if (pos.getY() >= 100) {
            gain += 2;
        }
        if (nearWater(level, pos)) {
            gain += 1;
        }
        Qi.set(player, Qi.get(player) + gain);
        Qi.show(player);
        level.sendParticles(ParticleTypes.END_ROD,
                player.getX(), player.getY() + 0.8, player.getZ(),
                6, 0.5, 0.5, 0.5, 0.01);
    }

    private static boolean nearWater(ServerLevel level, BlockPos center) {
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-4, -2, -4), center.offset(4, 1, 4))) {
            if (level.getFluidState(pos).is(FluidTags.WATER)) {
                return true;
            }
        }
        return false;
    }
}
