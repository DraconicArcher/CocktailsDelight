package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class WhiteWineFluid extends CDFluidType {
    public WhiteWineFluid(boolean source) {
        super(new Properties(CDFluids.WHITE_WINE_TYPE, CDFluids.WHITE_WINE, CDFluids.FLOWING_WHITE_WINE), source);
    }


}