package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class GinFluid extends CDFluidType {
    public GinFluid(boolean source) {
        super(new Properties(CDFluids.GIN_TYPE, CDFluids.GIN, CDFluids.FLOWING_GIN), source);
    }


}