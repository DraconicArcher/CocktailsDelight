package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;


public class KrakenRumFluid extends CDFluidType {
    public KrakenRumFluid(boolean source) {
        super(new Properties(CDFluids.KRAKEN_RUM_TYPE, CDFluids.KRAKEN_RUM, CDFluids.FLOWING_KRAKEN_RUM), source);
    }


}