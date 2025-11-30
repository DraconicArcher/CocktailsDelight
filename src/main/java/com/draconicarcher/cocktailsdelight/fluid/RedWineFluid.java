package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class RedWineFluid extends CDFluidType {
    public RedWineFluid(boolean source) {
        super(new Properties(CDFluids.RED_WINE_TYPE, CDFluids.RED_WINE, CDFluids.FLOWING_RED_WINE), source);
    }


}