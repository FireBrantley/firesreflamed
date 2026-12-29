package io.github.firebrantley.firesreflamed.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import io.github.firebrantley.firesreflamed.block.ModBlocks;
import io.github.firebrantley.firesreflamed.item.ModItems;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        ShapedRecipeJsonBuilder
                .create(RecipeCategory.MISC, ModBlocks.EXAMPLE_BLOCK)
                .pattern("EEE")
                .pattern("EEE")
                .pattern("EEE")
                .input('E', ModItems.EXAMPLE_ITEM)
                .criterion(
                        hasItem(ModItems.EXAMPLE_ITEM),
                        conditionsFromItem(ModItems.EXAMPLE_ITEM)
                )
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder
                .create(RecipeCategory.MISC, ModItems.EXAMPLE_ITEM, 9)
                .input(ModBlocks.EXAMPLE_BLOCK)
                .criterion(
                        hasItem(ModBlocks.EXAMPLE_BLOCK),
                        conditionsFromItem(ModBlocks.EXAMPLE_BLOCK)
                )
                .offerTo(exporter);
    }
}