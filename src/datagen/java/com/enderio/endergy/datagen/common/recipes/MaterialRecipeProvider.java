package com.enderio.endergy.datagen.common.recipes;

import com.enderio.core.data.recipe.SubRecipeProvider;
import com.enderio.endergy.common.EnderIOEndergy;
import com.enderio.endergy.common.init.EndergyBlocks;
import com.enderio.endergy.common.init.EndergyItems;
import com.enderio.enderio.EnderIO;
import com.enderio.enderio.foundation.tag.EIOTags;
import com.enderio.enderio.init.EIOBlocks;
import com.enderio.enderio.init.EIOItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

public class MaterialRecipeProvider extends SubRecipeProvider {
    @Override
    public void buildRecipes(RecipeOutput recipeOutput, HolderLookup.Provider registries) {
        addAlloys(recipeOutput);
        addCapacitors(recipeOutput);
        addGrindingBalls(recipeOutput);
        addSilverCapacitors(recipeOutput);
        addStellarEquipment(recipeOutput);
    }

    // 1.12 used the Sentient Ender skull, which does not exist anymore; the Enderman Head stands in for it.
    private void addStellarEquipment(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, EndergyItems.STELLAR_ALLOY_HELMET.get())
                .pattern("III")
                .pattern("IHI")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, EndergyItems.STELLAR_ALLOY_CHESTPLATE.get())
                .pattern("IHI")
                .pattern("III")
                .pattern("III")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, EndergyItems.STELLAR_ALLOY_LEGGINGS.get())
                .pattern("III")
                .pattern("IHI")
                .pattern("I I")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, EndergyItems.STELLAR_ALLOY_BOOTS.get())
                .pattern("IHI")
                .pattern("I I")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, EndergyItems.STELLAR_ALLOY_SWORD.get())
                .pattern("I")
                .pattern("I")
                .pattern("H")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EndergyItems.STELLAR_ALLOY_PICKAXE.get())
                .pattern("III")
                .pattern(" H ")
                .pattern(" R ")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .define('R', EIOItems.INFINITY_ROD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EndergyItems.STELLAR_ALLOY_AXE.get())
                .pattern("II")
                .pattern("IH")
                .pattern(" R")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('H', EIOBlocks.ENDERMAN_HEAD)
                .define('R', EIOItems.INFINITY_ROD)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);
    }

    private void addSilverCapacitors(RecipeOutput recipeOutput) {
        var withSilver = recipeOutput.withConditions(EndergyRecipeConditions.hasTag("c:ingots/silver"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.SILVER_CAPACITOR.get())
                .pattern(" NG")
                .pattern("NLN")
                .pattern("GN ")
                .define('N', EndergyRecipeConditions.tag("c:nuggets/silver"))
                .define('L', EndergyRecipeConditions.tag("c:ingots/lead"))
                .define('G', EIOTags.Items.DUSTS_GRAINS_OF_INFINITY)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EIOItems.GRAINS_OF_INFINITY.get()))
                .save(recipeOutput.withConditions(EndergyRecipeConditions.hasTag("c:nuggets/silver"),
                        EndergyRecipeConditions.hasTag("c:ingots/lead")));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.ENERGETIC_SILVER_CAPACITOR.get())
                .pattern(" I ")
                .pattern("CDC")
                .pattern(" I ")
                .define('I', EndergyItems.ENERGETIC_SILVER_INGOT)
                .define('C', EndergyItems.SILVER_CAPACITOR)
                .define('D', EndergyRecipeConditions.tag("c:dusts/coal"))
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.ENERGETIC_SILVER_INGOT.get()))
                .save(withSilver);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.VIVID_CAPACITOR.get())
                .pattern(" I ")
                .pattern("CGC")
                .pattern(" I ")
                .define('I', EndergyItems.VIVID_ALLOY_INGOT)
                .define('C', EndergyItems.ENERGETIC_SILVER_CAPACITOR)
                .define('G', Tags.Items.DUSTS_GLOWSTONE)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.VIVID_ALLOY_INGOT.get()))
                .save(withSilver, EnderIOEndergy.rl("vivid_capacitor_from_energetic_silver"));
    }

    private void addAlloys(RecipeOutput recipeOutput) {
        makeMaterialRecipes(recipeOutput, EndergyItems.CRUDE_STEEL_INGOT.get(), EndergyItems.CRUDE_STEEL_NUGGET.get(),
                EndergyBlocks.CRUDE_STEEL_BLOCK.get());
        makeMaterialRecipes(recipeOutput, EndergyItems.CRYSTALLINE_ALLOY_INGOT.get(), EndergyItems.CRYSTALLINE_ALLOY_NUGGET.get(),
                EndergyBlocks.CRYSTALLINE_ALLOY_BLOCK.get());
        makeMaterialRecipes(recipeOutput, EndergyItems.MELODIC_ALLOY_INGOT.get(), EndergyItems.MELODIC_ALLOY_NUGGET.get(),
                EndergyBlocks.MELODIC_ALLOY_BLOCK.get());
        makeMaterialRecipes(recipeOutput, EndergyItems.STELLAR_ALLOY_INGOT.get(), EndergyItems.STELLAR_ALLOY_NUGGET.get(),
                EndergyBlocks.STELLAR_ALLOY_BLOCK.get());
        makeMaterialRecipes(recipeOutput, EndergyItems.VIVID_ALLOY_INGOT.get(), EndergyItems.VIVID_ALLOY_NUGGET.get(),
                EndergyBlocks.VIVID_ALLOY_BLOCK.get());
        makeMaterialRecipes(recipeOutput, EndergyItems.ENERGETIC_SILVER_INGOT.get(), EndergyItems.ENERGETIC_SILVER_NUGGET.get(),
                EndergyBlocks.ENERGETIC_SILVER_BLOCK.get());
        makeMaterialRecipes(recipeOutput, EndergyItems.CRYSTALLINE_PINK_SLIME_INGOT.get(), EndergyItems.CRYSTALLINE_PINK_SLIME_NUGGET.get(),
                EndergyBlocks.CRYSTALLINE_PINK_SLIME_BLOCK.get());
    }

    private void addCapacitors(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.GRAINY_CAPACITOR.get())
                .pattern("G")
                .pattern("N")
                .pattern("N")
                .define('G', EIOTags.Items.DUSTS_GRAINS_OF_INFINITY)
                .define('N', Tags.Items.NUGGETS_IRON)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EIOItems.GRAINS_OF_INFINITY.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EIOItems.BASIC_CAPACITOR.get())
                .pattern(" N ")
                .pattern("GCG")
                .pattern(" N ")
                .define('N', Tags.Items.NUGGETS_GOLD)
                .define('G', EndergyItems.GRAINY_CAPACITOR)
                .define('C', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.GRAINY_CAPACITOR.get()))
                .save(recipeOutput, EnderIOEndergy.rl(EIOItems.BASIC_CAPACITOR.getId().getPath()));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.VIVID_CAPACITOR.get())
                .pattern(" I ")
                .pattern("CLC")
                .pattern(" I ")
                .define('I', EndergyItems.VIVID_ALLOY_INGOT)
                .define('C', EIOItems.OCTADIC_CAPACITOR)
                .define('L', Items.LAPIS_BLOCK)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.VIVID_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.CRYSTALLINE_CAPACITOR.get())
                .pattern(" I ")
                .pattern("CPC")
                .pattern(" I ")
                .define('I', EndergyItems.CRYSTALLINE_ALLOY_INGOT)
                .define('C', Ingredient.of(EndergyItems.VIVID_CAPACITOR))
                .define('P', Tags.Items.GEMS_PRISMARINE)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.CRYSTALLINE_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.MELODIC_CAPACITOR.get())
                .pattern(" I ")
                .pattern("CEC")
                .pattern(" I ")
                .define('I', EndergyItems.MELODIC_ALLOY_INGOT)
                .define('C', Ingredient.of(EndergyItems.CRYSTALLINE_CAPACITOR))
                .define('E', EIOTags.Items.INGOTS_END_STEEL)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.MELODIC_ALLOY_INGOT.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndergyItems.STELLAR_CAPACITOR.get())
                .pattern(" I ")
                .pattern("CSC")
                .pattern(" I ")
                .define('I', EndergyItems.STELLAR_ALLOY_INGOT)
                .define('C', Ingredient.of(EndergyItems.MELODIC_CAPACITOR))
                .define('S', Items.SHULKER_SHELL)
                .unlockedBy("has_ingredient",
                        InventoryChangeTrigger.TriggerInstance.hasItems(EndergyItems.STELLAR_ALLOY_INGOT.get()))
                .save(recipeOutput);
    }

    private void addGrindingBalls(RecipeOutput recipeOutput) {
        grindingBall(recipeOutput, EndergyItems.CRUDE_STEEL_BALL.get(), EndergyItems.CRUDE_STEEL_INGOT.get());
        grindingBall(recipeOutput, EndergyItems.CRYSTALLINE_ALLOY_BALL.get(), EndergyItems.CRYSTALLINE_ALLOY_INGOT.get());
        grindingBall(recipeOutput, EndergyItems.MELODIC_ALLOY_BALL.get(), EndergyItems.MELODIC_ALLOY_INGOT.get());
        grindingBall(recipeOutput, EndergyItems.STELLAR_ALLOY_BALL.get(), EndergyItems.STELLAR_ALLOY_INGOT.get());
        grindingBall(recipeOutput, EndergyItems.VIVID_ALLOY_BALL.get(), EndergyItems.VIVID_ALLOY_INGOT.get());
        grindingBall(recipeOutput, EndergyItems.ENERGETIC_SILVER_BALL.get(), EndergyItems.ENERGETIC_SILVER_INGOT.get());
        grindingBall(recipeOutput, EndergyItems.CRYSTALLINE_PINK_SLIME_BALL.get(), EndergyItems.CRYSTALLINE_PINK_SLIME_INGOT.get());
    }

    // region Helpers

    private void makeMaterialRecipes(RecipeOutput recipeOutput, Item ingot, Item nugget, Block block) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ingot, 9)
                .requires(block.asItem())
                .unlockedBy("has_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(block.asItem()))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, nugget, 9)
                .requires(ingot)
                .unlockedBy("has_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(ingot))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, block)
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .define('I', ingot)
                .unlockedBy("has_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(block.asItem()))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ingot)
                .pattern("NNN")
                .pattern("NNN")
                .pattern("NNN")
                .define('N', nugget)
                .unlockedBy("has_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(ingot))
                .save(recipeOutput, EnderIOEndergy.rl(nugget.getDescriptionId() + "_to_ingot"));
    }

    private void grindingBall(RecipeOutput recipeOutput, Item result, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result, 24)
                .pattern(" I ")
                .pattern("III")
                .pattern(" I ")
                .define('I', input)
                .unlockedBy("has_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(input))
                .save(recipeOutput);
    }

    // endregion

}
