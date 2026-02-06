package com.draconicarcher.cocktailsdelight.worldgen;

import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class CDBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_WILD_RED_GRAPES = registerKey("add_wild_red_grapes");
    public static final ResourceKey<BiomeModifier> ADD_WILD_WHITE_GRAPES = registerKey("add_wild_white_grapes");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomeLookup = context.lookup(Registries.BIOME);

        TagKey<Biome> plainsTag = TagKey.create(
                Registries.BIOME,
                ResourceLocation.fromNamespaceAndPath("c", "is_plains")
        );

        context.register(ADD_WILD_RED_GRAPES,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomeLookup.getOrThrow(plainsTag),
                        HolderSet.direct(
                                placedFeatures.getOrThrow(CDPlacedFeatures.WILD_RED_GRAPES_PLACED_KEY)
                        ),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );



        context.register(ADD_WILD_WHITE_GRAPES,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomeLookup.getOrThrow(plainsTag),
                        HolderSet.direct(
                                placedFeatures.getOrThrow(CDPlacedFeatures.WILD_WHITE_GRAPES_PLACED_KEY)
                        ),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );

    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(
                NeoForgeRegistries.Keys.BIOME_MODIFIERS,
                ResourceLocation.fromNamespaceAndPath(Cocktailsdelight.MOD_ID, name)
        );
    }

}
