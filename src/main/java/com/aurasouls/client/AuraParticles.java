package com.aurasouls.client;

import com.aurasouls.AuraSouls;
import com.aurasouls.registry.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = AuraSouls.MODID, value = Dist.CLIENT)
public class AuraParticles {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        var player = event.player;
        if (event.phase != TickEvent.Phase.END || !player.level().isClientSide || player.tickCount % 2 != 0) return;
        var level = player.level();
        var random = player.getRandom();
        double x = player.getX(), y = player.getY(), z = player.getZ();

        boolean god = player.hasEffect(ModEffects.GOD.get());
        for (int i = 0; i < (god ? 12 : 4); i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double radius = 0.45 + random.nextDouble() * 0.25;
            double px = x + Math.cos(angle) * radius;
            double pz = z + Math.sin(angle) * radius;
            double py = y + 0.15 + random.nextDouble() * 1.65;

            if (god) {
                switch (i % 6) {
                    case 0 -> level.addParticle(ParticleTypes.END_ROD, px, py, pz, 0, 0.025, 0);
                    case 1 -> level.addParticle(ParticleTypes.SOUL, px, py, pz, 0, 0.02, 0);
                    case 2 -> level.addParticle(ParticleTypes.SNOWFLAKE, px, py, pz, 0, 0.015, 0);
                    case 3 -> level.addParticle(ParticleTypes.FLAME, px, py, pz, 0, 0.025, 0);
                    case 4 -> level.addParticle(ParticleTypes.HAPPY_VILLAGER, px, py, pz, 0, 0.02, 0);
                    case 5 -> level.addParticle(ParticleTypes.PORTAL, px, py, pz, 0, 0.025, 0);
                }
            } else if (player.hasEffect(ModEffects.GOLDEN.get())) level.addParticle(ParticleTypes.END_ROD, px, py, pz, 0, 0.025, 0);
            else if (player.hasEffect(ModEffects.SHADOW.get())) level.addParticle(ParticleTypes.SOUL, px, py, pz, 0, 0.02, 0);
            else if (player.hasEffect(ModEffects.FROST.get())) level.addParticle(ParticleTypes.SNOWFLAKE, px, py, pz, 0, 0.015, 0);
            else if (player.hasEffect(ModEffects.INFERNO.get())) level.addParticle(ParticleTypes.FLAME, px, py, pz, 0, 0.025, 0);
            else if (player.hasEffect(ModEffects.NATURE.get())) level.addParticle(ParticleTypes.HAPPY_VILLAGER, px, py, pz, 0, 0.02, 0);
            else if (player.hasEffect(ModEffects.COSMIC.get())) level.addParticle(ParticleTypes.PORTAL, px, py, pz, 0, 0.025, 0);
        }
    }
}
