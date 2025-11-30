package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class PeachWineFluid extends CDFluidType {
    public PeachWineFluid(boolean source) {
        super(new Properties(CDFluids.PEACH_WINE_TYPE, CDFluids.PEACH_WINE, CDFluids.FLOWING_PEACH_WINE), source);
    }


}