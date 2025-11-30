package com.draconicarcher.cocktailsdelight.datagen;



import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import com.draconicarcher.cocktailsdelight.worldgen.CDBiomeModifiers;
import com.draconicarcher.cocktailsdelight.worldgen.CDConfiguredFeatures;
import com.draconicarcher.cocktailsdelight.worldgen.CDPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class CDDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()

            .add(Registries.CONFIGURED_FEATURE, CDConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, CDPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, CDBiomeModifiers::bootstrap);

    public CDDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Cocktailsdelight.MOD_ID));
    }
}