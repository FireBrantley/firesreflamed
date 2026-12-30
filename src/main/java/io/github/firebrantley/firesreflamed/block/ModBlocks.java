package io.github.firebrantley.firesreflamed.block;

import io.github.firebrantley.firesreflamed.FiresReflamed;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;

public class ModBlocks {
    public static final Block EXAMPLE_BLOCK = registerBlock(
            "example_block",
            new Block(
                    AbstractBlock.Settings
                            .create()
                            .strength(3f)
                            .requiresTool()
                            .sounds(BlockSoundGroup.STONE)
            )
    );

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return registerBlockNoItem(name, block);
    }

    private static Block registerBlockNoItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, FiresReflamed.id(name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, FiresReflamed.id(name), new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        FiresReflamed.LOGGER.info("Registering Mod Blocks for " + FiresReflamed.MOD_ID);
    }
}
