package com.draconicarcher.cocktailsdelight.item;

import com.draconicarcher.cocktailsdelight.effects.CDModEffects;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.neoforged.fml.ModList;
import umpaz.brewinandchewin.common.registry.BnCEffects;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class CDFoods {
    public static final FoodProperties JUNIPER_BERRIES = new FoodProperties.Builder().nutrition(1).saturationModifier(1f).build();
    public static final FoodProperties RED_GRAPES = new FoodProperties.Builder().nutrition(1).saturationModifier(1.5f).fast().build();
    public static final FoodProperties WHITE_GRAPES = new FoodProperties.Builder().nutrition(1).saturationModifier(1.5f).fast().build();

    public static final FoodProperties VODKA_TONIC = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800), 1)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200), 1)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 300), 1).alwaysEdible().build();

    public static final FoodProperties SWEET_RED_WINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800), 1)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200), 1)
            .effect(() -> new MobEffectInstance(CDModEffects.OVERDRAW, 1200), 1).alwaysEdible().build();

    public static final FoodProperties RED_WINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800), 1)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200), 1)
            .effect(() -> new MobEffectInstance(CDModEffects.OVERDRAW, 1200), 1).alwaysEdible().build();

    public static final FoodProperties WHITE_WINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800), 1)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200), 1)
            .effect(() -> new MobEffectInstance(CDModEffects.ARROW_LOOTING, 1200), 1).alwaysEdible().build();

    public static final FoodProperties PEACH_WINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 0), 1.0F)
            .effect(
                    () -> ModList.get().isLoaded("fruitsdelight")
                            ? new MobEffectInstance(FDEffects.HEAL_AURA,1200, 0)
                            : new MobEffectInstance(MobEffects.REGENERATION, 1200, 0),1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.ARROW_LOOTING, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties MOONSHINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 1), 1.0F)

            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 3000, 1), 1.0F).alwaysEdible().build();


    public static final FoodProperties WHISKEY = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 2600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2000, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties TEQUILA = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2000, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties NUT_BROWN_ALE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2000, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties MULLED_WINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800), 1)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200), 1)
            .effect(() -> new MobEffectInstance(CDModEffects.OVERDRAW, 1200), 1)
            .effect(() -> new MobEffectInstance(CDModEffects.ARROW_LOOTING, 1200), 1).alwaysEdible().build();

    public static final FoodProperties RUM = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties KRAKEN_RUM = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 1), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 1200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties GIN = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.WISDOM, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties BLUE_CURACAO = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.HURRICANE, 600, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties HARD_CIDER = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 900, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties HARD_LEMONADE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 900, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties AQUA_VELVA = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.WISDOM, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties LEMON_LIME = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties BOILERMAKER = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 4000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 1200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties BLACK_RUSSIAN = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6000, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties WHITE_RUSSIAN = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties BEES_KNEES = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties BRASS_MONKEY = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800, 2), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties CHINA_BLUE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 1), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.HURRICANE, 600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 2), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties GIMLET = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800, 1), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.WISDOM, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties GIN_AND_JUICE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.WISDOM, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 300, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties GIN_AND_TONIC = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800,0), 1)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.WISDOM, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 300, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties HALF_AND_HALF = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties MARGARITA = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties MERMAID_LEMONADE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.HURRICANE, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties MOJITO = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 900, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties PINA_COLADA = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 900, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties SALTED_MARGARITA = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties SCREWDRIVER = new FoodProperties.Builder()
            .effect(() -> ModList.get().isLoaded("fruitsdelight")
                            ? new MobEffectInstance(FDEffects.LEAF_PIERCING,600, 0)
                            : new MobEffectInstance(MobEffects.LUCK, 600, 0),1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1800, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties SINGAPORE_SLING = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.HURRICANE, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties TEQUILA_SUNRISE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 0), 1.0F)
            .effect(() -> ModList.get().isLoaded("fruitsdelight")
                    ? new MobEffectInstance(FDEffects.LEAF_PIERCING,600, 0)
                    : new MobEffectInstance(MobEffects.LUCK, 600, 0),1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties WHISKEY_SOUR = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties MEDINA = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 2), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 1), 1.0F)
            .effect(() -> new MobEffectInstance(CDModEffects.HURRICANE, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 3), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties JOHNNY_SILVERHAND = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 2400, 0), 1.0F)
            .effect(() -> ModList.get().isLoaded("fruitsdelight")
                    ? new MobEffectInstance(FDEffects.LEAF_PIERCING,600, 0)
                    : new MobEffectInstance(MobEffects.LUCK, 600, 0),1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();

    public static final FoodProperties HOT_TODDY = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 100, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 600, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties MULLED_CIDER = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties MINT_JULEP = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0F).alwaysEdible().build();

    public static final FoodProperties BLACK_CUBAN = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.INTOXICATION, 800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F).alwaysEdible().build();



    public static final FoodProperties CRANBERRY_JUICE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 2), 1.0F).nutrition(2).saturationModifier(1).alwaysEdible().build();



}
