package com.draconicarcher.cocktailsdelight.block;


import com.draconicarcher.cocktailsdelight.block.custom.RedGrapeCropBlock;
import com.draconicarcher.cocktailsdelight.block.custom.WhiteGrapeCropBlock;
import com.draconicarcher.cocktailsdelight.block.custom.WildRedGrapes;
import com.draconicarcher.cocktailsdelight.block.custom.WildWhiteGrapes;
import com.draconicarcher.cocktailsdelight.item.CDItems;
import com.draconicarcher.cocktailsdelight.Cocktailsdelight;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CDBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Cocktailsdelight.MOD_ID);

    public static final DeferredBlock<Block> JUNIPER_BERRIES_CRATE = registerBlock("juniper_berries_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> RED_GRAPES_CRATE = registerBlock("red_grapes_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> WHITE_GRAPES_CRATE = registerBlock("white_grapes_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> RED_GRAPE_CROP = BLOCKS.register("red_grape_crop",
            () -> new RedGrapeCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS)));

    public static final DeferredBlock<Block> WHITE_GRAPE_CROP = BLOCKS.register("white_grape_crop",
            () -> new WhiteGrapeCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS)));

    public static final DeferredBlock<Block> WILD_RED_GRAPES = BLOCKS.register("wild_red_grapes",
            () -> new WildRedGrapes(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));

    public static final DeferredBlock<Block> WILD_WHITE_GRAPES = BLOCKS.register("wild_white_grapes",
            () -> new WildWhiteGrapes(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CDItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}