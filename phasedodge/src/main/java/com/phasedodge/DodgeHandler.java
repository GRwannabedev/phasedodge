package com.phasedodge;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class DodgeHandler {
    private static final String TAG_INVULN = "phasedodge_invuln_until";
    private static final String TAG_COOLDOWN = "phasedodge_cooldown_until";

    /** Called on the server when a client presses the dodge key. No movement, no cost. */
    public static void tryDodge(ServerPlayer player) {
        if (!player.isAlive() || player.isSpectator()) {
            return;
        }
        long now = player.level().getGameTime();
        if (now < player.getPersistentData().getLong(TAG_COOLDOWN)) {
            return;
        }
        player.getPersistentData().putLong(TAG_INVULN, now + DodgeConfig.INVULNERABLE_TICKS.get());
        player.getPersistentData().putLong(TAG_COOLDOWN, now + DodgeConfig.COOLDOWN_TICKS.get());
    }

    public static boolean isDodging(ServerPlayer player) {
        return player.level().getGameTime() < player.getPersistentData().getLong(TAG_INVULN);
    }

    private static boolean shouldNegate(DamageSource source) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false; // void, /kill
        }
        if (DodgeConfig.BLOCK_ENVIRONMENTAL_DAMAGE.get()) {
            return true;
        }
        return source.getEntity() != null
                || source.getDirectEntity() != null
                || source.is(DamageTypeTags.IS_EXPLOSION);
    }

    private static void feedback(ServerPlayer player) {
        if (DodgeConfig.SHOW_PARTICLES.get() && player.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.END_ROD, player.getX(), player.getY() + 1.0D, player.getZ(),
                    6, 0.3D, 0.4D, 0.3D, 0.02D);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onAttack(LivingAttackEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && isDodging(player) && shouldNegate(event.getSource())) {
            event.setCanceled(true);
            feedback(player);
        }
    }

    // Safety net for mods that apply damage without going through the attack event.
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onHurt(LivingHurtEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && isDodging(player) && shouldNegate(event.getSource())) {
            event.setCanceled(true);
        }
    }
}
