package io.github.firebrantley.firesreflamed.datagen;

import io.github.firebrantley.firesreflamed.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import io.github.firebrantley.firesreflamed.item.ModItems;
import io.github.firebrantley.firesreflamed.util.ModTags;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(ModItems.EXAMPLE_SHOVEL);

        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(ModItems.EXAMPLE_PICKAXE);

        getOrCreateTagBuilder(ItemTags.AXES)
                .add(ModItems.EXAMPLE_AXE);

        getOrCreateTagBuilder(ItemTags.HOES)
                .add(ModItems.EXAMPLE_HOE);

        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(ModItems.EXAMPLE_SWORD);

        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.EXAMPLE_HELMET)
                .add(ModItems.EXAMPLE_CHESTPLATE)
                .add(ModItems.EXAMPLE_LEGGINGS)
                .add(ModItems.EXAMPLE_BOOTS);

        getOrCreateTagBuilder(ModTags.Items.EXAMPLE_ITEMS)
                .add(ModItems.EXAMPLE_ITEM)
                .add(ModBlocks.EXAMPLE_BLOCK.asItem());
    }
}
