package com.enderio.endergy.datagen.common.recipes;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.NotCondition;
import net.neoforged.neoforge.common.conditions.TagEmptyCondition;

/**
 * Silver, electrum, aluminium and lead only exist when another mod adds them, so recipes using them are conditional.
 */
final class EndergyRecipeConditions {
    static TagKey<Item> tag(String id) {
        return TagKey.create(Registries.ITEM, ResourceLocation.parse(id));
    }

    static ICondition hasTag(String id) {
        return new NotCondition(new TagEmptyCondition(ResourceLocation.parse(id)));
    }

    private EndergyRecipeConditions() {
    }
}
