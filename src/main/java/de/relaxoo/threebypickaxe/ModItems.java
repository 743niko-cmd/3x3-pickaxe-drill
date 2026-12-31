
package de.relaxoo.threebypickaxe;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Rarity;
import net.minecraft.core.component.DataComponents;

public final class ModItems {

    private ModItems() {}

    public static final Item THREEBY_PICKAXE = register("threeby_pickaxe");

    private static Item register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(ThreeX3Drill.MOD_ID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);

        Item.Properties properties = new Item.Properties()
                .setId(key)
                .pickaxe(ToolMaterial.NETHERITE, 1.0F, -2.8F)
                .enchantable(15)
                .rarity(Rarity.EPIC)
                .component(DataComponents.UNBREAKABLE, Unit.INSTANCE);

        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties));
    }

    public static void initialize() {
        ThreeX3Drill.LOGGER.info("Registered 3x3 drill!");
    }
}
