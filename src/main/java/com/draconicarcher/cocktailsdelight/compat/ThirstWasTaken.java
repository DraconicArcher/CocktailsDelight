package com.draconicarcher.cocktailsdelight.compat;

import com.draconicarcher.cocktailsdelight.item.CDItems;
import dev.ghen.thirst.foundation.common.event.RegisterThirstValueEvent;
import net.neoforged.bus.api.SubscribeEvent;

public class ThirstWasTaken {

    @SubscribeEvent
    public static void compat(RegisterThirstValueEvent event) {
        event.addDrink(CDItems.RUM.get(), 10, 14);
        event.addDrink(CDItems.LEMON_LIME.get(), 8, 13);
        event.addDrink(CDItems.WHITE_WINE.get(), 10, 14);
        event.addDrink(CDItems.HALF_AND_HALF.get(), 10, 14);
        event.addDrink(CDItems.RED_WINE.get(), 10, 14);
        event.addDrink(CDItems.SWEET_RED_WINE.get(), 10, 14);
        event.addDrink(CDItems.MULLED_WINE.get(), 12, 22);
        event.addDrink(CDItems.PEACH_WINE.get(), 10, 14);
        event.addDrink(CDItems.TEQUILA.get(), 10, 14);
        event.addDrink(CDItems.MOONSHINE.get(), 10, 14);
        event.addDrink(CDItems.NUT_BROWN_ALE.get(), 10, 14);
        event.addDrink(CDItems.HARD_CIDER.get(), 10, 14);
        event.addDrink(CDItems.HARD_LEMONADE.get(), 10, 14);
        event.addDrink(CDItems.GIN.get(), 10, 14);
        event.addDrink(CDItems.BLUE_CURACAO.get(), 10, 14);
        event.addDrink(CDItems.BLACK_RUSSIAN.get(), 12, 18);
        event.addDrink(CDItems.WHITE_RUSSIAN.get(), 12, 18);
        event.addDrink(CDItems.SCREWDRIVER.get(), 10, 16);
        event.addDrink(CDItems.MOJITO.get(), 10, 16);
        event.addDrink(CDItems.PINA_COLADA.get(), 10, 16);
        event.addDrink(CDItems.WHISKEY.get(), 10, 14);
        event.addDrink(CDItems.BOILERMAKER.get(), 12, 18);
        event.addDrink(CDItems.MARGARITA.get(), 10, 16);
        event.addDrink(CDItems.SALTED_MARGARITA.get(), 12, 18);
        event.addDrink(CDItems.TEQUILA_SUNRISE.get(), 10, 16);
        event.addDrink(CDItems.KRAKEN_RUM.get(), 12, 22);
        event.addDrink(CDItems.WHISKEY_SOUR.get(), 10, 16);
        event.addDrink(CDItems.CHINA_BLUE.get(), 12, 18);
        event.addDrink(CDItems.SINGAPORE_SLING.get(), 12, 18);
        event.addDrink(CDItems.AQUA_VELVA.get(), 10, 16);
        event.addDrink(CDItems.GIN_AND_TONIC.get(), 10, 16);
        event.addDrink(CDItems.GIN_AND_JUICE.get(), 10, 16);
        event.addDrink(CDItems.MERMAID_LEMONADE.get(), 10, 16);
        event.addDrink(CDItems.BEES_KNEES.get(), 10, 16);
        event.addDrink(CDItems.GIMLET.get(), 10, 16);
        event.addDrink(CDItems.BRASS_MONKEY.get(), 12, 22);
        event.addDrink(CDItems.VODKA_TONIC.get(), 10, 16);
        event.addDrink(CDItems.CRANBERRY_JUICE.get(), 10, 16);
        event.addDrink(CDItems.JOHNNY_SILVERHAND.get(), 12, 22);
        event.addDrink(CDItems.MEDINA.get(), 12, 22);
        event.addDrink(CDItems.HOT_TODDY.get(), 10, 16);
        event.addDrink(CDItems.MULLED_CIDER.get(), 10, 16);
        event.addDrink(CDItems.MINT_JULEP.get(), 12, 22);
        event.addDrink(CDItems.BLACK_CUBAN.get(), 12, 18);
    }


}

