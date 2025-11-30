package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class NutBrownAleFluid extends CDFluidType {
    public NutBrownAleFluid(boolean source) {
        super(new Properties(CDFluids.NUT_BROWN_ALE_TYPE, CDFluids.NUT_BROWN_ALE, CDFluids.FLOWING_NUT_BROWN_ALE), source);
    }


}