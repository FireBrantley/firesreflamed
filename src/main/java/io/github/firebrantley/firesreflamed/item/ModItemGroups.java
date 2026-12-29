package io.github.firebrantley.firesreflamed.item;

import io.github.firebrantley.firesreflamed.FiresReflamed;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup EXAMPLE_TAB_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(FiresReflamed.MOD_ID, "example_tab"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.EXAMPLE_ITEM))
                    .displayName(Text.translatable("itemgroup.firesreflamed.example_tab"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.EXAMPLE_ITEM);
                    }).build());

    public static void registerModItemGroups() {
        FiresReflamed.LOGGER.info("Registering Mod Item Groups for " + FiresReflamed.MOD_ID);
    }
}
