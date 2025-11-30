package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class RumFluid extends CDFluidType {
    public RumFluid(boolean source) {
        super(new Properties(CDFluids.RUM_TYPE, CDFluids.RUM, CDFluids.FLOWING_RUM), source);
    }


}