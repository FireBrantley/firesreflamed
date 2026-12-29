package io.github.firebrantley.firesreflamed.item;

import io.github.firebrantley.firesreflamed.FiresReflamed;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item EXAMPLE_ITEM = item("example_item");
    public static final Item EXAMPLE_SHOVEL = shovel("example_shovel", ModToolMaterials.EXAMPLE, 1, -2.8F);
    public static final Item EXAMPLE_PICKAXE = pickaxe("example_pickaxe", ModToolMaterials.EXAMPLE, 1, -2.8F);
    public static final Item EXAMPLE_AXE = axe("example_axe", ModToolMaterials.EXAMPLE, 5, -3.0F);
    public static final Item EXAMPLE_HOE = hoe("example_hoe", ModToolMaterials.EXAMPLE, 0, -3.0F);
    public static final Item EXAMPLE_SWORD = sword("example_sword", ModToolMaterials.EXAMPLE, 3, -2.4F);
    public static final Item EXAMPLE_HELMET = armorPiece("example_helmet", ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL, ArmorItem.Type.HELMET, 15);
    public static final Item EXAMPLE_CHESTPLATE = armorPiece("example_chestplate", ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, 15);
    public static final Item EXAMPLE_LEGGINGS = armorPiece("example_leggings", ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, 15);
    public static final Item EXAMPLE_BOOTS = armorPiece("example_boots", ModArmorMaterials.EXAMPLE_ITEM_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, 15);

    private static Item item(String name) {
        return registerItem(name, new Item(new Item.Settings()));
    }

    private static Item shovel(String name, ToolMaterial m, int baseDamage, float speed) {
        return registerItem(name, new ShovelItem(m, new Item.Settings()
                .attributeModifiers(ShovelItem.createAttributeModifiers(m, baseDamage, speed))));
    }

    private static Item pickaxe(String name, ToolMaterial m, int baseDamage, float speed) {
        return registerItem(name, new PickaxeItem(m, new Item.Settings()
                .attributeModifiers(PickaxeItem.createAttributeModifiers(m, baseDamage, speed))));
    }

    private static Item axe(String name, ToolMaterial m, int baseDamage, float speed) {
        return registerItem(name, new AxeItem(m, new Item.Settings()
                .attributeModifiers(AxeItem.createAttributeModifiers(m, baseDamage, speed))));
    }

    private static Item hoe(String name, ToolMaterial m, int baseDamage, float speed) {
        return registerItem(name, new HoeItem(m, new Item.Settings()
                .attributeModifiers(HoeItem.createAttributeModifiers(m, baseDamage, speed))));
    }

    private static Item sword(String name, ToolMaterial m, int baseDamage, float speed) {
        return registerItem(name, new SwordItem(m, new Item.Settings()
                .attributeModifiers(SwordItem.createAttributeModifiers(m, baseDamage, speed))));
    }

    private static Item armorPiece(String name, RegistryEntry<ArmorMaterial> mat, ArmorItem.Type type, int durabilityMultiplier) {
        return registerItem(name, new ArmorItem(mat, type, new Item.Settings()
                .maxDamage(ArmorItem.Type.HELMET.getMaxDamage(durabilityMultiplier))));
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(FiresReflamed.MOD_ID, name), item);
    }

    public static void registerModItems() {
        FiresReflamed.LOGGER.info("Registering Mod Items for " + FiresReflamed.MOD_ID);
    }
}
