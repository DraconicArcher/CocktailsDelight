package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class BlueCuracaoFluid extends CDFluidType {
    public BlueCuracaoFluid(boolean source) {
        super(new Properties(CDFluids.BLUE_CURACAO_TYPE, CDFluids.BLUE_CURACAO, CDFluids.FLOWING_BLUE_CURACAO), source);
    }


}