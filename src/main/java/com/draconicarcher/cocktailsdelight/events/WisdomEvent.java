package com.draconicarcher.cocktailsdelight.events;

import com.draconicarcher.cocktailsdelight.effects.CDModEffects;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(modid = "cocktailsdelight", bus = EventBusSubscriber.Bus.GAME)
public class WisdomEvent {

    @SubscribeEvent
    public static void onXpPickup(PlayerXpEvent.PickupXp event) {
        Player player = event.getEntity();
        ExperienceOrb xpOrb = event.getOrb();

        // Now pass the Holder instead of .get()
        MobEffectInstance effectInstance = player.getEffect(CDModEffects.WISDOM);
        if (effectInstance != null) {
            int level = effectInstance.getAmplifier() + 1;
            int baseExp = xpOrb.getValue();
            int bonusExp = (int) (baseExp * (0.2 * level));

            player.giveExperiencePoints(bonusExp);
        }
    }
}
