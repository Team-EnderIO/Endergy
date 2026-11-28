package com.enderio.endergy.common.item;

import com.enderio.endergy.common.lang.EndergyCommonComponents;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

public class StellarSwordItem extends SwordItem {
    public StellarSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add(EndergyCommonComponents.STELLAR_SWORD_TOOLTIP.copy().withStyle(ChatFormatting.GRAY));
    }
}
