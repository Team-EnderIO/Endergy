package com.enderio.endergy.common.init;

import com.enderio.endergy.common.item.StellarSwordItem;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;
import com.enderio.core.common.registries.ItemDeferredRegister;
import com.enderio.endergy.common.EnderIOEndergy;
import com.enderio.endergy.common.item.TotemicCapacitorItem;
import com.enderio.enderio.api.capacitor.CapacitorData;
import com.enderio.enderio.content.capacitors.CapacitorItem;
import com.enderio.enderio.init.EIODataComponents;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;

public class EndergyItems {
    public static final ItemDeferredRegister ITEMS = ItemDeferredRegister.create(EnderIOEndergy.MOD_ID);

    // region Alloys

    public static final DeferredItem<Item> CRUDE_STEEL_INGOT = basic("crude_steel_ingot");
    public static final DeferredItem<Item> CRYSTALLINE_ALLOY_INGOT = basic("crystalline_alloy_ingot");
    public static final DeferredItem<Item> MELODIC_ALLOY_INGOT = basic("melodic_alloy_ingot");
    public static final DeferredItem<Item> STELLAR_ALLOY_INGOT = basic("stellar_alloy_ingot");
    public static final DeferredItem<Item> VIVID_ALLOY_INGOT = basic("vivid_alloy_ingot");
    public static final DeferredItem<Item> ENERGETIC_SILVER_INGOT = basic("energetic_silver_ingot");
    public static final DeferredItem<Item> CRYSTALLINE_PINK_SLIME_INGOT = basic("crystalline_pink_slime_ingot");

    public static final DeferredItem<Item> CRUDE_STEEL_NUGGET = basic("crude_steel_nugget");
    public static final DeferredItem<Item> CRYSTALLINE_ALLOY_NUGGET = basic("crystalline_alloy_nugget");
    public static final DeferredItem<Item> MELODIC_ALLOY_NUGGET = basic("melodic_alloy_nugget");
    public static final DeferredItem<Item> STELLAR_ALLOY_NUGGET = basic("stellar_alloy_nugget");
    public static final DeferredItem<Item> VIVID_ALLOY_NUGGET = basic("vivid_alloy_nugget");
    public static final DeferredItem<Item> ENERGETIC_SILVER_NUGGET = basic("energetic_silver_nugget");
    public static final DeferredItem<Item> CRYSTALLINE_PINK_SLIME_NUGGET = basic("crystalline_pink_slime_nugget");

    // endregion

    // region Grinding Balls

    public static final DeferredItem<Item> CRUDE_STEEL_BALL = basic("crude_steel_grinding_ball");
    public static final DeferredItem<Item> CRYSTALLINE_ALLOY_BALL = basic("crystalline_alloy_grinding_ball");
    public static final DeferredItem<Item> MELODIC_ALLOY_BALL = basic("melodic_alloy_grinding_ball");
    public static final DeferredItem<Item> STELLAR_ALLOY_BALL = basic("stellar_alloy_grinding_ball");
    public static final DeferredItem<Item> VIVID_ALLOY_BALL = basic("vivid_alloy_grinding_ball");
    public static final DeferredItem<Item> ENERGETIC_SILVER_BALL = basic("energetic_silver_grinding_ball");
    public static final DeferredItem<Item> CRYSTALLINE_PINK_SLIME_BALL = basic("crystalline_pink_slime_grinding_ball");
    
    // endregion

    public static final DeferredItem<CapacitorItem> GRAINY_CAPACITOR = ITEMS.registerItem("grainy_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(0.5f)));

    public static final DeferredItem<CapacitorItem> SILVER_CAPACITOR = ITEMS.registerItem("silver_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(1)));

    public static final DeferredItem<CapacitorItem> ENERGETIC_SILVER_CAPACITOR = ITEMS.registerItem("energetic_silver_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(2)));

    public static final DeferredItem<CapacitorItem> VIVID_CAPACITOR = ITEMS.registerItem("vivid_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(3.5f)));

    public static final DeferredItem<CapacitorItem> CRYSTALLINE_CAPACITOR = ITEMS.registerItem("crystalline_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(4)));

    public static final DeferredItem<CapacitorItem> MELODIC_CAPACITOR = ITEMS.registerItem("melodic_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(4.5f)));

    public static final DeferredItem<CapacitorItem> STELLAR_CAPACITOR = ITEMS.registerItem("stellar_capacitor",
        CapacitorItem::new, new Item.Properties().component(EIODataComponents.CAPACITOR_DATA, CapacitorData.simple(5)));

    public static final DeferredItem<CapacitorItem> TOTEMIC_CAPACITOR = ITEMS.registerItem("totemic_capacitor",
        TotemicCapacitorItem::new);

    // region Stellar Alloy Equipment

    // Values from 1.12 Ender IO's Stellar Alloy equipment. Netherite is the highest mining level vanilla has.
    public static final Tier STELLAR_ALLOY_TIER = new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 5000, 16.0f, 11.0f, 25,
        () -> Ingredient.of(EndergyItems.STELLAR_ALLOY_INGOT));

    public static final DeferredItem<StellarSwordItem> STELLAR_ALLOY_SWORD = ITEMS.registerItem("stellar_alloy_sword",
        props -> new StellarSwordItem(STELLAR_ALLOY_TIER, props.attributes(SwordItem.createAttributes(STELLAR_ALLOY_TIER, 3, -2.4f))));

    public static final DeferredItem<PickaxeItem> STELLAR_ALLOY_PICKAXE = ITEMS.registerItem("stellar_alloy_pickaxe",
        props -> new PickaxeItem(STELLAR_ALLOY_TIER, props.attributes(PickaxeItem.createAttributes(STELLAR_ALLOY_TIER, 1, -2.8f))));

    public static final DeferredItem<AxeItem> STELLAR_ALLOY_AXE = ITEMS.registerItem("stellar_alloy_axe",
        props -> new AxeItem(STELLAR_ALLOY_TIER, props.attributes(AxeItem.createAttributes(STELLAR_ALLOY_TIER, 5, -3.0f))));

    public static final DeferredItem<ArmorItem> STELLAR_ALLOY_HELMET = armor("stellar_alloy_helmet", ArmorItem.Type.HELMET);
    public static final DeferredItem<ArmorItem> STELLAR_ALLOY_CHESTPLATE = armor("stellar_alloy_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final DeferredItem<ArmorItem> STELLAR_ALLOY_LEGGINGS = armor("stellar_alloy_leggings", ArmorItem.Type.LEGGINGS);
    public static final DeferredItem<ArmorItem> STELLAR_ALLOY_BOOTS = armor("stellar_alloy_boots", ArmorItem.Type.BOOTS);

    private static DeferredItem<ArmorItem> armor(String name, ArmorItem.Type type) {
        return ITEMS.registerItem(name,
            props -> new ArmorItem(EndergyArmorMaterials.STELLAR_ALLOY, type, props.durability(type.getDurability(75))));
    }

    // endregion

    private static DeferredItem<Item> basic(String name) {
        return ITEMS.registerItem(name, Item::new);
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
