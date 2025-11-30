package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class WhiskeyFluid extends CDFluidType {
    public WhiskeyFluid(boolean source) {
        super(new Properties(CDFluids.WHISKEY_TYPE, CDFluids.WHISKEY, CDFluids.FLOWING_WHISKEY), source);
    }


}