package com.phasedodge;

import net.minecraftforge.common.ForgeConfigSpec;

public class DodgeConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue INVULNERABLE_TICKS;
    public static final ForgeConfigSpec.IntValue COOLDOWN_TICKS;
    public static final ForgeConfigSpec.BooleanValue BLOCK_ENVIRONMENTAL_DAMAGE;
    public static final ForgeConfigSpec.BooleanValue SHOW_PARTICLES;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("dodge");

        INVULNERABLE_TICKS = b
                .comment("How long you are intangible after pressing the key, in ticks (20 ticks = 1 second).")
                .defineInRange("invulnerableTicks", 10, 1, 100);

        COOLDOWN_TICKS = b
                .comment("Minimum ticks between activations, counted from the moment of activation.",
                        "Set to 1 to effectively remove the cooldown (note: holding the key would then keep you intangible).")
                .defineInRange("cooldownTicks", 20, 1, 1200);

        BLOCK_ENVIRONMENTAL_DAMAGE = b
                .comment("If true, also negates fall, fire, lava, drowning etc.",
                        "If false (default), only damage from entities, projectiles and explosions is negated.",
                        "Void and /kill damage is never negated.")
                .define("blockEnvironmentalDamage", false);

        SHOW_PARTICLES = b
                .comment("Show a small particle burst when a hit is negated.")
                .define("showParticles", true);

        b.pop();
        SPEC = b.build();
    }
}
