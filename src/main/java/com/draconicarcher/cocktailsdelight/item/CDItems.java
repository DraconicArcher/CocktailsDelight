package com.draconicarcher.cocktailsdelight.item;

import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import com.draconicarcher.cocktailsdelight.block.CDBlocks;
import com.draconicarcher.cocktailsdelight.registries.CDFluids;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import umpaz.brewinandchewin.common.item.BoozeItem;
import umpaz.brewinandchewin.common.registry.BnCItems;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.List;

import static vectorwing.farmersdelight.common.registry.ModItems.drinkItem;

public class CDItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Cocktailsdelight.MOD_ID);

    public static final DeferredItem<Item> SOY_WAX = ITEMS.register("soy_wax",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RED_GRAPES = ITEMS.register("red_grapes",
            () -> new Item(new Item.Properties().food(CDFoods.RED_GRAPES)));

    public static final DeferredItem<Item> WHITE_GRAPES = ITEMS.register("white_grapes",
            () -> new Item(new Item.Properties().food(CDFoods.WHITE_GRAPES)));





    public static final DeferredItem<Item> TONIC_WATER = ITEMS.register("tonic_water",
            () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> GRENADINE = ITEMS.register("grenadine",
            () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> JUNIPER_BERRIES = ITEMS.register("juniper_berries",
            () -> new Item(new Item.Properties().food(CDFoods.JUNIPER_BERRIES)));

    public static final DeferredItem<Item> SWEET_RED_WINE = ITEMS.register("sweet_red_wine",
            () -> new BoozeItem(() -> CDFluids.SWEET_RED_WINE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.SWEET_RED_WINE)));

    public static final DeferredItem<Item> RED_WINE = ITEMS.register("red_wine",
            () -> new BoozeItem(() -> CDFluids.RED_WINE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.RED_WINE)));


    public static final DeferredItem<Item> WHITE_WINE = ITEMS.register("white_wine",
            () -> new BoozeItem(() -> CDFluids.WHITE_WINE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.WHITE_WINE)));


    public static final DeferredItem<Item> PEACH_WINE = ITEMS.register("peach_wine",
            () -> new BoozeItem(() -> CDFluids.PEACH_WINE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.PEACH_WINE)));

    public static final DeferredItem<Item> MOONSHINE = ITEMS.register("moonshine",
            () -> new BoozeItem(() -> CDFluids.MOONSHINE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.MOONSHINE)));

    public static final DeferredItem<Item> WHISKEY = ITEMS.register("whiskey",
            () -> new BoozeItem(() -> CDFluids.WHISKEY.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.WHISKEY)));

    public static final DeferredItem<Item> TEQUILA = ITEMS.register("tequila",
            () -> new BoozeItem(() -> CDFluids.TEQUILA.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.TEQUILA)));

    public static final DeferredItem<Item> NUT_BROWN_ALE = ITEMS.register("nut_brown_ale",
            () -> new BoozeItem(() -> CDFluids.NUT_BROWN_ALE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(BnCItems.TANKARD)
                            .food(CDFoods.NUT_BROWN_ALE)));

    public static final DeferredItem<Item> MULLED_WINE = ITEMS.register("mulled_wine",
            () -> new BoozeItem(() -> CDFluids.MULLED_WINE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.MULLED_WINE)));

    public static final DeferredItem<Item> RUM = ITEMS.register("rum",
            () -> new BoozeItem(() -> CDFluids.RUM.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(BnCItems.TANKARD)
                            .food(CDFoods.RUM)));

    public static final DeferredItem<Item> KRAKEN_RUM = ITEMS.register("kraken_rum",
            () -> new BoozeItem(() -> CDFluids.KRAKEN_RUM.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(BnCItems.TANKARD)
                            .food(CDFoods.KRAKEN_RUM)));

    public static final DeferredItem<Item> GIN = ITEMS.register("gin",
            () -> new BoozeItem(() -> CDFluids.GIN.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.GIN)));

    public static final DeferredItem<Item> BLUE_CURACAO = ITEMS.register("blue_curacao",
            () -> new BoozeItem(() -> CDFluids.BLUE_CURACAO.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.BLUE_CURACAO)));

    public static final DeferredItem<Item> HARD_CIDER = ITEMS.register("hard_cider",
            () -> new BoozeItem(() -> CDFluids.HARD_CIDER.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.HARD_CIDER)));

    public static final DeferredItem<Item> HARD_LEMONADE = ITEMS.register("hard_lemonade",
            () -> new BoozeItem(() -> CDFluids.HARD_LEMONADE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(CDFoods.HARD_LEMONADE)));


    public static final DeferredItem<Item> AQUA_VELVA = ITEMS.register("aqua_velva", () -> {
        return new DrinkableItem(drinkItem().food(CDFoods.AQUA_VELVA), true, false);
    });
    public static DeferredItem<Item> LEMON_LIME = ITEMS.register("lemon_lime", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.LEMON_LIME), true,false);
    });

    public static DeferredItem<Item> BOILERMAKER = ITEMS.register("boilermaker", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).craftRemainder(BnCItems.TANKARD).food(CDFoods.BOILERMAKER), true,false);
    });

    public static DeferredItem<Item> BLACK_RUSSIAN = ITEMS.register("black_russian", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).craftRemainder(BnCItems.TANKARD).food(CDFoods.BLACK_RUSSIAN), true,false);
    });

    public static DeferredItem<Item> WHITE_RUSSIAN = ITEMS.register("white_russian", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).craftRemainder(BnCItems.TANKARD).food(CDFoods.WHITE_RUSSIAN), true,false);
    });

    public static DeferredItem<Item> BEES_KNEES = ITEMS.register("bees_knees", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.BEES_KNEES), true,false);
    });

    public static DeferredItem<Item> BRASS_MONKEY = ITEMS.register("brass_monkey", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.BRASS_MONKEY), true,false);
    });

    public static DeferredItem<Item> VODKA_TONIC = ITEMS.register("vodka_tonic", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.VODKA_TONIC), true,false);
    });

    public static DeferredItem<Item> CHINA_BLUE = ITEMS.register("china_blue", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.CHINA_BLUE), true,false);
    });

    public static DeferredItem<Item> GIMLET = ITEMS.register("gimlet", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.GIMLET), true,false);
    });

    public static DeferredItem<Item> GIN_AND_JUICE = ITEMS.register("gin_and_juice", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.GIN_AND_JUICE), true,false);
    });

    public static DeferredItem<Item> GIN_AND_TONIC = ITEMS.register("gin_and_tonic", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.GIN_AND_TONIC), true,false);
    });

    public static DeferredItem<Item> HALF_AND_HALF = ITEMS.register("half_and_half", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.HALF_AND_HALF), true,false);
    });

    public static DeferredItem<Item> MARGARITA = ITEMS.register("margarita", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.MARGARITA), true,false);
    });

    public static DeferredItem<Item> MERMAID_LEMONADE = ITEMS.register("mermaid_lemonade", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.MERMAID_LEMONADE), true,false);
    });

    public static DeferredItem<Item> MOJITO = ITEMS.register("mojito", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.MOJITO), true,false);
    });

    public static DeferredItem<Item> PINA_COLADA = ITEMS.register("pina_colada", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.PINA_COLADA), true,false);
    });

    public static DeferredItem<Item> SALTED_MARGARITA = ITEMS.register("salted_margarita", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.SALTED_MARGARITA), true,false);
    });

    public static DeferredItem<Item> SCREWDRIVER = ITEMS.register("screwdriver", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.SCREWDRIVER), true,false);
    });

    public static DeferredItem<Item> SINGAPORE_SLING = ITEMS.register("singapore_sling", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.SINGAPORE_SLING), true,false);
    });

    public static DeferredItem<Item> TEQUILA_SUNRISE = ITEMS.register("tequila_sunrise", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.TEQUILA_SUNRISE), true,false);
    });

    public static DeferredItem<Item> WHISKEY_SOUR = ITEMS.register("whiskey_sour", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.WHISKEY_SOUR), true,false);
    });

    public static DeferredItem<Item> JOHNNY_SILVERHAND = ITEMS.register("johnny_silverhand", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.JOHNNY_SILVERHAND), true,false);
    });

    public static DeferredItem<Item> MEDINA = ITEMS.register("medina", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.MEDINA), true,false);
    });

    public static DeferredItem<Item> HOT_TODDY = ITEMS.register("hot_toddy", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.HOT_TODDY), true,false);
    });

    public static DeferredItem<Item> MULLED_CIDER = ITEMS.register("mulled_cider", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.MULLED_CIDER), true,false);
    });

    public static DeferredItem<Item> MINT_JULEP = ITEMS.register("mint_julep", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.MINT_JULEP), true,false);
    });

    public static DeferredItem<Item> BLACK_CUBAN = ITEMS.register("black_cuban", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).craftRemainder(BnCItems.TANKARD).food(CDFoods.BLACK_CUBAN), true,false);
    });

    public static DeferredItem<Item> CRANBERRY_JUICE = ITEMS.register("cranberry_juice", () -> {
        return new DrinkableItem((new Item.Properties()).stacksTo(64).food(CDFoods.CRANBERRY_JUICE), true,false);
    });

    public static final DeferredItem<Item> RED_GRAPE_SEEDS = ITEMS.register("red_grape_seeds",
            () -> new ItemNameBlockItem(CDBlocks.RED_GRAPE_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> WHITE_GRAPE_SEEDS = ITEMS.register("white_grape_seeds",
            () -> new ItemNameBlockItem(CDBlocks.WHITE_GRAPE_CROP.get(), new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
