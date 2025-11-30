package com.draconicarcher.cocktailsdelight.events;

import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import com.draconicarcher.cocktailsdelight.registries.CDEffectRegistry;
import com.draconicarcher.cocktailsdelight.effects.CDModEffects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

import java.util.Optional;

@EventBusSubscriber(modid = Cocktailsdelight.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public class OverdrawEvent {

    private static final TagKey<Item> C_BOWS_TAG;
    private static final TagKey<Item> C_CROSSBOWS_TAG;

    static {
        ResourceLocation bowsRL = ResourceLocation.tryParse("c:tools/bow");
        if (bowsRL == null) throw new IllegalArgumentException("Invalid ResourceLocation for bows");
        C_BOWS_TAG = ItemTags.create(bowsRL);

        ResourceLocation crossbowsRL = ResourceLocation.tryParse("c:tools/crossbow");
        if (crossbowsRL == null) throw new IllegalArgumentException("Invalid ResourceLocation for crossbows");
        C_CROSSBOWS_TAG = ItemTags.create(crossbowsRL);
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingDamageEvent.Pre event) {
        if (event.getSource() != null && event.getSource().getDirectEntity() instanceof AbstractArrow arrow) {
            Entity shooter = arrow.getOwner();
            if (shooter instanceof ServerPlayer player) {
                Optional<MobEffectInstance> effectInstance = Optional.ofNullable(player.getEffect(CDModEffects.OVERDRAW));
                if (effectInstance.isPresent()) {
                    int effectLevel = effectInstance.get().getAmplifier() + 1;
                    float newDamage = event.getNewDamage() * (1.0f + 0.25f * effectLevel);
                    event.setNewDamage(newDamage);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onArrowSpawn(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof AbstractArrow arrow && arrow.getOwner() instanceof ServerPlayer player) {
            Optional<MobEffectInstance> effect = Optional.ofNullable(player.getEffect(CDModEffects.OVERDRAW));
            if (effect.isPresent()) {
                int effectLevel = effect.get().getAmplifier() + 1;

                if (player.getServer() != null) {
                    player.getServer().execute(() -> {
                        CDEffectRegistry.applyOverdrawEffect(player);
                    });
                }
            }
        }
    }
}
