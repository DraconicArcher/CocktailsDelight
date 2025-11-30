package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class TequilaFluid extends CDFluidType {
    public TequilaFluid(boolean source) {
        super(new Properties(CDFluids.TEQUILA_TYPE, CDFluids.TEQUILA, CDFluids.FLOWING_TEQUILA), source);
    }


}