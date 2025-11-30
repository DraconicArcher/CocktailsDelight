package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class CiderFluid extends CDFluidType {
    public CiderFluid(boolean source) {
        super(new Properties(CDFluids.CIDER_TYPE, CDFluids.CIDER, CDFluids.FLOWING_CIDER), source);
    }


}