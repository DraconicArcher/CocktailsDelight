package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class HardLemonadeFluid extends CDFluidType {
    public HardLemonadeFluid(boolean source) {
        super(new Properties(CDFluids.HARD_LEMONADE_TYPE, CDFluids.HARD_LEMONADE, CDFluids.FLOWING_HARD_LEMONADE), source);
    }


}