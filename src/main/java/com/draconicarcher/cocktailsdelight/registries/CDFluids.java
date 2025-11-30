package com.draconicarcher.cocktailsdelight.registries;


import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import com.draconicarcher.cocktailsdelight.fluid.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class CDFluids {

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, Cocktailsdelight.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(BuiltInRegistries.FLUID, Cocktailsdelight.MOD_ID);


    public static final Supplier<FluidType> SWEET_RED_WINE_TYPE = FLUID_TYPES.register("sweet_red_wine", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> SWEET_RED_WINE = FLUIDS.register("sweet_red_wine", () -> new SweetRedWineFluid(true));
    public static final Supplier<CDFluidType> FLOWING_SWEET_RED_WINE = FLUIDS.register("flowing_sweet_red_wine", () -> new SweetRedWineFluid(false));

    public static final Supplier<FluidType> RED_WINE_TYPE = FLUID_TYPES.register("red_wine", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> RED_WINE = FLUIDS.register("red_wine", () -> new RedWineFluid(true));
    public static final Supplier<CDFluidType> FLOWING_RED_WINE = FLUIDS.register("flowing_red_wine", () -> new RedWineFluid(false));

    public static final Supplier<FluidType> WHITE_WINE_TYPE = FLUID_TYPES.register("white_wine", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> WHITE_WINE = FLUIDS.register("white_wine", () -> new WhiteWineFluid(true));
    public static final Supplier<CDFluidType> FLOWING_WHITE_WINE = FLUIDS.register("flowing_white_wine", () -> new WhiteWineFluid(false));

    public static final Supplier<FluidType> PEACH_WINE_TYPE = FLUID_TYPES.register("peach_wine", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> PEACH_WINE = FLUIDS.register("peach_wine", () -> new PeachWineFluid(true));
    public static final Supplier<CDFluidType> FLOWING_PEACH_WINE = FLUIDS.register("flowing_peach_wine", () -> new PeachWineFluid(false));


    public static final Supplier<FluidType> MOONSHINE_TYPE = FLUID_TYPES.register("moonshine", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> MOONSHINE = FLUIDS.register("moonshine", () -> new MoonshineFluid(true));
    public static final Supplier<CDFluidType> FLOWING_MOONSHINE = FLUIDS.register("flowing_moonshine", () -> new MoonshineFluid(false));

    public static final Supplier<FluidType> WHISKEY_TYPE = FLUID_TYPES.register("whiskey", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> WHISKEY = FLUIDS.register("whiskey", () -> new WhiskeyFluid(true));
    public static final Supplier<CDFluidType> FLOWING_WHISKEY = FLUIDS.register("flowing_whiskey", () -> new WhiskeyFluid(false));

    public static final Supplier<FluidType> TEQUILA_TYPE = FLUID_TYPES.register("tequila", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> TEQUILA = FLUIDS.register("tequila", () -> new TequilaFluid(true));
    public static final Supplier<CDFluidType> FLOWING_TEQUILA = FLUIDS.register("flowing_tequila", () -> new TequilaFluid(false));

    public static final Supplier<FluidType> NUT_BROWN_ALE_TYPE = FLUID_TYPES.register("nut_brown_ale", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> NUT_BROWN_ALE = FLUIDS.register("nut_brown_ale", () -> new NutBrownAleFluid(true));
    public static final Supplier<CDFluidType> FLOWING_NUT_BROWN_ALE = FLUIDS.register("flowing_nut_brown_ale", () -> new NutBrownAleFluid(false));

    public static final Supplier<FluidType> MULLED_WINE_TYPE = FLUID_TYPES.register("mulled_wine", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> MULLED_WINE = FLUIDS.register("mulled_wine", () -> new MulledWineFluid(true));
    public static final Supplier<CDFluidType> FLOWING_MULLED_WINE = FLUIDS.register("flowing_mulled_wine", () -> new MulledWineFluid(false));

    public static final Supplier<FluidType> RUM_TYPE = FLUID_TYPES.register("rum", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> RUM = FLUIDS.register("rum", () -> new RumFluid(true));
    public static final Supplier<CDFluidType> FLOWING_RUM = FLUIDS.register("flowing_rum", () -> new RumFluid(false));

    public static final Supplier<FluidType> KRAKEN_RUM_TYPE = FLUID_TYPES.register("kraken_rum", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> KRAKEN_RUM = FLUIDS.register("kraken_rum", () -> new KrakenRumFluid(true));
    public static final Supplier<CDFluidType> FLOWING_KRAKEN_RUM = FLUIDS.register("flowing_kraken_rum", () -> new KrakenRumFluid(false));

    public static final Supplier<FluidType> GIN_TYPE = FLUID_TYPES.register("gin", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> GIN = FLUIDS.register("gin", () -> new GinFluid(true));
    public static final Supplier<CDFluidType> FLOWING_GIN = FLUIDS.register("flowing_gin", () -> new GinFluid(false));

    public static final Supplier<FluidType> BLUE_CURACAO_TYPE = FLUID_TYPES.register("blue_curacao", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> BLUE_CURACAO = FLUIDS.register("blue_curacao", () -> new BlueCuracaoFluid(true));
    public static final Supplier<CDFluidType> FLOWING_BLUE_CURACAO = FLUIDS.register("flowing_blue_curacao", () -> new BlueCuracaoFluid(false));

    public static final Supplier<FluidType> CIDER_TYPE = FLUID_TYPES.register("cider", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> CIDER = FLUIDS.register("cider", () -> new CiderFluid(true));
    public static final Supplier<CDFluidType> FLOWING_CIDER = FLUIDS.register("flowing_cider", () -> new CiderFluid(false));

    public static final Supplier<FluidType> LEMONADE_TYPE = FLUID_TYPES.register("lemonade", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> LEMONADE = FLUIDS.register("lemonade", () -> new LemonadeFluid(true));
    public static final Supplier<CDFluidType> FLOWING_LEMONADE = FLUIDS.register("flowing_lemonade", () -> new LemonadeFluid(false));

    public static final Supplier<FluidType> HARD_CIDER_TYPE = FLUID_TYPES.register("hard_cider", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> HARD_CIDER = FLUIDS.register("hard_cider", () -> new HardCiderFluid(true));
    public static final Supplier<CDFluidType> FLOWING_HARD_CIDER = FLUIDS.register("flowing_hard_cider", () -> new HardCiderFluid(false));

    public static final Supplier<FluidType> HARD_LEMONADE_TYPE = FLUID_TYPES.register("hard_lemonade", () -> new FluidType(FluidType.Properties.create().viscosity(2000).density(1400)));
    public static final Supplier<CDFluidType> HARD_LEMONADE = FLUIDS.register("hard_lemonade", () -> new HardLemonadeFluid(true));
    public static final Supplier<CDFluidType> FLOWING_HARD_LEMONADE = FLUIDS.register("flowing_hard_lemonade", () -> new HardLemonadeFluid(false));



}