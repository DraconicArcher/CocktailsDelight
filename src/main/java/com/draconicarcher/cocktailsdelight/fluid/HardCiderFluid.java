package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class HardCiderFluid extends CDFluidType {
    public HardCiderFluid(boolean source) {
        super(new Properties(CDFluids.HARD_CIDER_TYPE, CDFluids.HARD_CIDER, CDFluids.FLOWING_HARD_CIDER), source);
    }


}