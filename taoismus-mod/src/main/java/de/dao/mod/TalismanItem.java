package de.dao.mod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class TalismanItem extends Item {
    public enum Type {
        SCHUTZ(30), BLITZ(50), EILE(20);

        final int cost;

        Type(int cost) {
            this.cost = cost;
        }
    }

    private final Type type;

    public TalismanItem(Item.Properties properties, Type type) {
        super(properties);
        this.type = type;
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (!(user instanceof ServerPlayer player) || !(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }
        if (Qi.get(player) < type.cost) {
            player.sendOverlayMessage(Component.translatable("message.dao.no_qi", type.cost, Qi.get(player)));
            return InteractionResult.FAIL;
        }
        ItemStack stack = player.getItemInHand(hand);
        switch (type) {
            case SCHUTZ -> player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 45, 1));
            case EILE -> {
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 45, 1));
                player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 45, 1));
            }
            case BLITZ -> {
                HitResult hit = player.pick(40.0, 1.0F, false);
                if (hit.getType() == HitResult.Type.MISS) {
                    return InteractionResult.FAIL;
                }
                LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.TRIGGERED);
                if (bolt == null) {
                    return InteractionResult.FAIL;
                }
                bolt.snapTo(hit.getLocation());
                serverLevel.addFreshEntity(bolt);
            }
        }
        Qi.set(player, Qi.get(player) - type.cost);
        Qi.show(player);
        stack.consume(1, player);
        return InteractionResult.SUCCESS;
    }
}
