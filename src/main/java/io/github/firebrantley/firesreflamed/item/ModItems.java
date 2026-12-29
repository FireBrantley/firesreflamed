package io.github.firebrantley.firesreflamed.item;

import io.github.firebrantley.firesreflamed.FiresReflamed;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item EXAMPLE_ITEM = registerItem(
            "example_item",
            new Item(
                    new Item.Settings()
            )
    );

    public static final Item EXAMPLE_SHOVEL = registerItem(
            "example_shovel",
            new ShovelItem(ModToolMaterials.EXAMPLE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(
                            ModToolMaterials.EXAMPLE, 1.5F, -3.0F)
                    )
            )
    );

    public static final Item EXAMPLE_PICKAXE = registerItem(
            "example_pickaxe",
            new PickaxeItem(ModToolMaterials.EXAMPLE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(
                            ModToolMaterials.EXAMPLE, 1, -2.8F)
                    )
            )
    );

    public static final Item EXAMPLE_AXE = registerItem(
            "example_axe",
            new AxeItem(ModToolMaterials.EXAMPLE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(
                            ModToolMaterials.EXAMPLE, 5, -3.0F)
                    )
            )
    );

    public static final Item EXAMPLE_HOE = registerItem(
            "example_hoe",
            new HoeItem(ModToolMaterials.EXAMPLE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(
                            ModToolMaterials.EXAMPLE, 0, -3.0F)
                    )
            )
    );

    public static final Item EXAMPLE_SWORD = registerItem(
            "example_sword",
            new SwordItem(ModToolMaterials.EXAMPLE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(
                            ModToolMaterials.EXAMPLE, 3, -2.4F)
                    )
            )
    );

    public static final Item EXAMPLE_HELMET = registerItem(
            "example_helmet",
            new ArmorItem(
                    ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL,
                    ArmorItem.Type.HELMET,
                    new Item.Settings()
                            .maxDamage(ArmorItem.Type.HELMET.getMaxDamage(15))
            )
    );

    public static final Item EXAMPLE_CHESTPLATE = registerItem(
            "example_chestplate",
            new ArmorItem(
                    ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL,
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Settings()
                            .maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(15))
            )
    );

    public static final Item EXAMPLE_LEGGINGS = registerItem(
            "example_leggings",
            new ArmorItem(
                    ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL,
                    ArmorItem.Type.LEGGINGS,
                    new Item.Settings()
                            .maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(15))
            )
    );

    public static final Item EXAMPLE_BOOTS = registerItem(
            "example_boots",
            new ArmorItem(
                    ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL,
                    ArmorItem.Type.BOOTS,
                    new Item.Settings()
                            .maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(15))
            )
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                Registries.ITEM,
                Identifier.of(
                        FiresReflamed.MOD_ID,
                        name
                ),
                item
        );
    }

    public static void registerModItems() {
        FiresReflamed.LOGGER.info("Registering Mod Items for " + FiresReflamed.MOD_ID);
    }
}
