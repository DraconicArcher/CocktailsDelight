package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class MoonshineFluid extends CDFluidType {
    public MoonshineFluid(boolean source) {
        super(new Properties(CDFluids.MOONSHINE_TYPE, CDFluids.MOONSHINE, CDFluids.FLOWING_MOONSHINE), source);
    }


}