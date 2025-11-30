package com.draconicarcher.cocktailsdelight.effects;

import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CDModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, Cocktailsdelight.MOD_ID);

    public static final DeferredHolder<MobEffect, MobEffect> OVERDRAW =
            MOB_EFFECTS.register("overdraw", OverdrawEffect::new);

    public static final DeferredHolder<MobEffect, MobEffect> ARROW_LOOTING =
            MOB_EFFECTS.register("arrow_looting", ArrowLootingEffect::new);

    public static final DeferredHolder<MobEffect, MobEffect> WISDOM =
            MOB_EFFECTS.register("wisdom", WisdomEffect::new);

    public static final DeferredHolder<MobEffect, MobEffect> HURRICANE =
            MOB_EFFECTS.register("hurricane", HurricaneEffect::new);

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
