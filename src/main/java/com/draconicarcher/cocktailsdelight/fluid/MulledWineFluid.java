package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class MulledWineFluid extends CDFluidType {
    public MulledWineFluid(boolean source) {
        super(new Properties(CDFluids.MULLED_WINE_TYPE, CDFluids.MULLED_WINE, CDFluids.FLOWING_MULLED_WINE), source);
    }


}