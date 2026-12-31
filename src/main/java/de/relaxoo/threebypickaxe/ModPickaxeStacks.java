package de.relaxoo.threebypickaxe;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.core.component.DataComponents;

public final class ModPickaxeStacks {

    private ModPickaxeStacks() {}

    public static ItemStack normal(HolderLookup.Provider registries) {
        ItemStack stack = new ItemStack(ModItems.THREEBY_PICKAXE);

        setName(stack, "item.threebypickaxe.threeby_pickaxe", 0x55FFFF);

        addEnchantment(stack, registries, "efficiency", 5);
        addEnchantment(stack, registries, "mending", 1);
        addEnchantment(stack, registries, "unbreaking", 3);

        return stack;
    }

    private static void setName(
            ItemStack stack,
            String translationKey,
            int color
    ) {
        Component name = Component.translatable(translationKey)
                .withStyle(Style.EMPTY.withColor(color));

        stack.set(DataComponents.ITEM_NAME, name);
    }

    private static void addEnchantment(
            ItemStack stack,
            HolderLookup.Provider registries,
            String enchantmentId,
            int level
    ) {
        ResourceKey<Enchantment> key = ResourceKey.create(
                Registries.ENCHANTMENT,
                Identifier.fromNamespaceAndPath("minecraft", enchantmentId)
        );

        HolderLookup.RegistryLookup<Enchantment> enchantments =
                registries.lookupOrThrow(Registries.ENCHANTMENT);

        stack.enchant(enchantments.getOrThrow(key), level);
    }
}