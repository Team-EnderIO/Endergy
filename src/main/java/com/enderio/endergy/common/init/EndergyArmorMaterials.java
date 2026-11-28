package com.enderio.endergy.common.init;

import com.enderio.endergy.common.EnderIOEndergy;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EndergyArmorMaterials {
    private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL,
        EnderIOEndergy.MOD_ID);

    // Values from 1.12 Ender IO's (not empowered) Stellar Alloy equipment.
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> STELLAR_ALLOY = ARMOR_MATERIALS.register("stellar_alloy",
        () -> new ArmorMaterial(
            Map.of(ArmorItem.Type.BOOTS, 8, ArmorItem.Type.LEGGINGS, 14, ArmorItem.Type.CHESTPLATE, 18, ArmorItem.Type.HELMET, 7),
            25, SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Ingredient.of(EndergyItems.STELLAR_ALLOY_INGOT),
            List.of(new ArmorMaterial.Layer(EnderIOEndergy.rl("stellar_alloy"))), 7.0f, 0.0f));

    public static void register(IEventBus bus) {
        ARMOR_MATERIALS.register(bus);
    }
}
