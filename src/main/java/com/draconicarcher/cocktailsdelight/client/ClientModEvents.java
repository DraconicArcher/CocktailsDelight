package com.draconicarcher.cocktailsdelight.client;


import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import com.draconicarcher.cocktailsdelight.block.CDBlocks;
import com.draconicarcher.cocktailsdelight.registries.CDFluids;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@SuppressWarnings("unused")
@EventBusSubscriber(modid = "cocktailsdelight", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(CDBlocks.RED_GRAPE_CROP.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(CDBlocks.WHITE_GRAPE_CROP.get(), RenderType.cutout());
        });
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_SWEET_RED_WINE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/sweet_red_wine_still");
            private static final ResourceLocation FLOWING_SWEET_RED_WINE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/sweet_red_wine_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_SWEET_RED_WINE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_SWEET_RED_WINE;
            }
        }, CDFluids.SWEET_RED_WINE_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_RED_WINE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/red_wine_still");
            private static final ResourceLocation FLOWING_RED_WINE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/red_wine_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_RED_WINE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_RED_WINE;
            }
        }, CDFluids.RED_WINE_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_WHITE_WINE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/white_wine_still");
            private static final ResourceLocation FLOWING_WHITE_WINE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/white_wine_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_WHITE_WINE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_WHITE_WINE;
            }
        }, CDFluids.WHITE_WINE_TYPE.get());


        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_PEACH_WINE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/peach_wine_still");
            private static final ResourceLocation FLOWING_PEACH_WINE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/peach_wine_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_PEACH_WINE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_PEACH_WINE;
            }
        }, CDFluids.PEACH_WINE_TYPE.get());


        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_MOONSHINE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/moonshine_still");
            private static final ResourceLocation FLOWING_MOONSHINE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/moonshine_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_MOONSHINE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_MOONSHINE;
            }
        }, CDFluids.MOONSHINE_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_WHISKEY   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/whiskey_still");
            private static final ResourceLocation FLOWING_WHISKEY = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/whiskey_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_WHISKEY;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_WHISKEY;
            }
        }, CDFluids.WHISKEY_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_TEQUILA   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/tequila_still");
            private static final ResourceLocation FLOWING_TEQUILA = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/tequila_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_TEQUILA;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_TEQUILA;
            }
        }, CDFluids.TEQUILA_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_NUT_BROWN_ALE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/nut_brown_ale_still");
            private static final ResourceLocation FLOWING_NUT_BROWN_ALE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/nut_brown_ale_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_NUT_BROWN_ALE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_NUT_BROWN_ALE;
            }
        }, CDFluids.NUT_BROWN_ALE_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_MULLED_WINE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/mulled_wine_still");
            private static final ResourceLocation FLOWING_MULLED_WINE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/mulled_wine_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_MULLED_WINE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_MULLED_WINE;
            }
        }, CDFluids.MULLED_WINE_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_RUM   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/rum_still");
            private static final ResourceLocation FLOWING_RUM = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/rum_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_RUM;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_RUM; }
        }, CDFluids.RUM_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_KRAKEN_RUM   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/kraken_rum_still");
            private static final ResourceLocation FLOWING_KRAKEN_RUM = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/kraken_rum_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_KRAKEN_RUM;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_KRAKEN_RUM; }
        }, CDFluids.KRAKEN_RUM_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_GIN   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/gin_still");
            private static final ResourceLocation FLOWING_GIN = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/gin_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_GIN;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_GIN; }
        }, CDFluids.GIN_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_BLUE_CURACAO   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/blue_curacao_still");
            private static final ResourceLocation FLOWING_BLUE_CURACAO = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/blue_curacao_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_BLUE_CURACAO;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_BLUE_CURACAO; }
        }, CDFluids.BLUE_CURACAO_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_CIDER   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/cider_still");
            private static final ResourceLocation FLOWING_CIDER = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/cider_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_CIDER;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_CIDER; }
        }, CDFluids.CIDER_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_LEMONADE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/lemonade_still");
            private static final ResourceLocation FLOWING_LEMONADE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/lemonade_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_LEMONADE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_LEMONADE; }
        }, CDFluids.LEMONADE_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_HARD_CIDER   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/hard_cider_still");
            private static final ResourceLocation FLOWING_HARD_CIDER = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/hard_cider_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_HARD_CIDER;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_HARD_CIDER; }
        }, CDFluids.HARD_CIDER_TYPE.get());

        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_HARD_LEMONADE   = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/hard_lemonade_still");
            private static final ResourceLocation FLOWING_HARD_LEMONADE = ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, "block/hard_lemonade_flow");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_HARD_LEMONADE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {return FLOWING_HARD_LEMONADE; }
        }, CDFluids.HARD_LEMONADE_TYPE.get());



    }
}