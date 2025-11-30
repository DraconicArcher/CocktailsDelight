package com.draconicarcher.cocktailsdelight.registries;

import com.draconicarcher.cocktailsdelight.effects.CDModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.IEventBus;

public class CDEffectRegistry {

    public static void applyArrowLootingEffect(LivingEntity entity) {
        entity.addEffect(new MobEffectInstance(CDModEffects.ARROW_LOOTING, 200, 1));
    }

    public static void applyOverdrawEffect(LivingEntity entity) {
        entity.addEffect(new MobEffectInstance(CDModEffects.OVERDRAW, 200, 1));
    }

    public static void applyWisdomEffect(LivingEntity entity) {
        entity.addEffect(new MobEffectInstance(CDModEffects.WISDOM, 200, 1));
    }

    public static void applyHurricaneEffect(LivingEntity entity) {
        entity.addEffect(new MobEffectInstance(CDModEffects.HURRICANE, 200, 1));
    }


}
