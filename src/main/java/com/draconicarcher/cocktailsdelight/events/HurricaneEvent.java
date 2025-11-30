package com.draconicarcher.cocktailsdelight.events;

import com.draconicarcher.cocktailsdelight.effects.CDModEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;


@EventBusSubscriber
public class HurricaneEvent {

    @SubscribeEvent
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        DamageSource source = event.getSource();
        if (source.getEntity() instanceof Player player) {
            MobEffectInstance effectInstance = player.getEffect(CDModEffects.HURRICANE);
            if (effectInstance != null) {
                Level world = player.level();
                int level = effectInstance.getAmplifier() + 1;

                float multiplier = 1.05f + (level - 1) * 0.05f;
                if (world.isThundering()) {
                    multiplier = 1.25f + (level - 1) * 0.25f;
                } else if (world.isRaining()) {
                    multiplier = 1.10f + (level - 1) * 0.10f;
                }

                float newDamage = event.getAmount() * multiplier;
                event.setAmount(newDamage);
            }
        }
    }
}
