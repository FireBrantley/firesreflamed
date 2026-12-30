package io.github.firebrantley.firesreflamed.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import io.github.firebrantley.firesreflamed.block.ModBlocks;
import io.github.firebrantley.firesreflamed.item.ModItems;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.item.ArmorItem;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.EXAMPLE_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.EXAMPLE_ITEM, Models.GENERATED);

        itemModelGenerator.register(ModItems.EXAMPLE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EXAMPLE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EXAMPLE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EXAMPLE_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EXAMPLE_SWORD, Models.HANDHELD);

        itemModelGenerator.registerArmor(((ArmorItem) ModItems.EXAMPLE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.EXAMPLE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.EXAMPLE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.EXAMPLE_BOOTS));
    }
}
