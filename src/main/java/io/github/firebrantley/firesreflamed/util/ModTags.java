package io.github.firebrantley.firesreflamed.util;

import io.github.firebrantley.firesreflamed.FiresReflamed;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_EXAMPLE_TOOL = createTag(
                "needs_example_tool"
        );
        public static final TagKey<Block> INCORRECT_FOR_EXAMPLE_TOOL = createTag(
                "incorrect_for_example_tool"
        );

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, FiresReflamed.id(name));
        }
    }

    public static class Items {
        public static final TagKey<Item> EXAMPLE_ITEMS = createItemTag(
                "example_items"
        );

        private static TagKey<Item> createItemTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, FiresReflamed.id(name));
        }
    }
}
