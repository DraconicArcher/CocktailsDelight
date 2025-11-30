package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class LemonadeFluid extends CDFluidType {
    public LemonadeFluid(boolean source) {
        super(new Properties(CDFluids.LEMONADE_TYPE, CDFluids.LEMONADE, CDFluids.FLOWING_LEMONADE), source);
    }


}