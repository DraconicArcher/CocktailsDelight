package com.draconicarcher.cocktailsdelight.fluid;


import com.draconicarcher.cocktailsdelight.registries.CDFluids;
import com.draconicarcher.cocktailsdelight.item.CDItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.FluidState;


public class SweetRedWineFluid extends CDFluidType {
    public SweetRedWineFluid(boolean source) {
        super(new Properties(CDFluids.SWEET_RED_WINE_TYPE, CDFluids.SWEET_RED_WINE, CDFluids.FLOWING_SWEET_RED_WINE), source);
    }


}