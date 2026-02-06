package com.draconicarcher.cocktailsdelight.worldgen;

import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class CDPlacedFeatures {
    public static final ResourceKey<PlacedFeature> WILD_RED_GRAPES_PLACED_KEY = registerKey("wild_red_grapes_placed");
    public static final ResourceKey<PlacedFeature> WILD_WHITE_GRAPES_PLACED_KEY = registerKey("wild_white_grapes_placed");



    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);


        register(context, WILD_WHITE_GRAPES_PLACED_KEY, configuredFeatures.getOrThrow(CDConfiguredFeatures.WILD_WHITE_GRAPES_KEY),
                List.of(RarityFilter.onAverageOnceEvery(32), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG), BiomeFilter.biome()));

        register(context, WILD_RED_GRAPES_PLACED_KEY, configuredFeatures.getOrThrow(CDConfiguredFeatures.WILD_RED_GRAPES_KEY),
                List.of(RarityFilter.onAverageOnceEvery(32), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG), BiomeFilter.biome()));


    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}