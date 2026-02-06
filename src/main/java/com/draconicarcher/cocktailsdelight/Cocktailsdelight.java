package com.draconicarcher.cocktailsdelight;

import com.draconicarcher.cocktailsdelight.compat.ThirstWasTaken;
import com.draconicarcher.cocktailsdelight.effects.CDModEffects;
import com.draconicarcher.cocktailsdelight.item.CDItems;
import com.draconicarcher.cocktailsdelight.block.CDBlocks;
import com.draconicarcher.cocktailsdelight.registries.CDEffectRegistry;
import com.draconicarcher.cocktailsdelight.registries.CDFluids;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.fml.ModList;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;


import net.minecraft.world.item.CreativeModeTabs;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Cocktailsdelight.MOD_ID)
public class Cocktailsdelight {
    public static final String MOD_ID = "cocktailsdelight";
    private static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Cocktailsdelight(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);


        CDItems.register(modEventBus);
        CDBlocks.register(modEventBus);


        CDFluids.FLUIDS.register(modEventBus);
        CDFluids.FLUID_TYPES.register(modEventBus);

        CDModEffects.register(modEventBus);



        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        if (ModList.get().isLoaded("thirst")) {
            NeoForge.EVENT_BUS.register(ThirstWasTaken.class);
        }

    }

    private void commonSetup(final FMLCommonSetupEvent event) {


    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(CDItems.SOY_WAX);
            event.accept(CDItems.TONIC_WATER);
            event.accept(CDItems.GRENADINE);
        }

        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(CDItems.RED_GRAPES);
            event.accept(CDItems.WHITE_GRAPES);
            event.accept(CDItems.WHITE_GRAPE_SEEDS);
            event.accept(CDItems.RED_GRAPE_SEEDS);
            event.accept(CDItems.JUNIPER_BERRIES);
            event.accept(CDItems.VODKA_TONIC);
            event.accept(CDItems.SWEET_RED_WINE);
            event.accept(CDItems.RED_WINE);
            event.accept(CDItems.WHITE_WINE);
            event.accept(CDItems.PEACH_WINE);
            event.accept(CDItems.MOONSHINE);
            event.accept(CDItems.WHISKEY);
            event.accept(CDItems.TEQUILA);
            event.accept(CDItems.NUT_BROWN_ALE);
            event.accept(CDItems.MULLED_WINE);
            event.accept(CDItems.RUM);
            event.accept(CDItems.KRAKEN_RUM);
            event.accept(CDItems.GIN);
            event.accept(CDItems.BLUE_CURACAO);
            event.accept(CDItems.HARD_CIDER);
            event.accept(CDItems.HARD_LEMONADE);
            event.accept(CDItems.AQUA_VELVA);
            event.accept(CDItems.LEMON_LIME);
            event.accept(CDItems.BLACK_RUSSIAN);
            event.accept(CDItems.WHITE_RUSSIAN);
            event.accept(CDItems.BOILERMAKER);
            event.accept(CDItems.BEES_KNEES);
            event.accept(CDItems.BRASS_MONKEY);
            event.accept(CDItems.CHINA_BLUE);
            event.accept(CDItems.GIMLET);
            event.accept(CDItems.GIN_AND_JUICE);
            event.accept(CDItems.GIN_AND_TONIC);
            event.accept(CDItems.HALF_AND_HALF);
            event.accept(CDItems.MARGARITA);
            event.accept(CDItems.MERMAID_LEMONADE);
            event.accept(CDItems.MOJITO);
            event.accept(CDItems.PINA_COLADA);
            event.accept(CDItems.SALTED_MARGARITA);
            event.accept(CDItems.SCREWDRIVER);
            event.accept(CDItems.SINGAPORE_SLING);
            event.accept(CDItems.TEQUILA_SUNRISE);
            event.accept(CDItems.WHISKEY_SOUR);
            event.accept(CDItems.JOHNNY_SILVERHAND);
            event.accept(CDItems.MEDINA);
            event.accept(CDItems.CRANBERRY_JUICE);
            event.accept(CDItems.HOT_TODDY);
            event.accept(CDItems.MULLED_CIDER);
            event.accept(CDItems.MINT_JULEP);
            event.accept(CDItems.BLACK_CUBAN);
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(CDBlocks.JUNIPER_BERRIES_CRATE);
            event.accept(CDBlocks.RED_GRAPES_CRATE);
            event.accept(CDBlocks.WHITE_GRAPES_CRATE);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}