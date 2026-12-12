package com.terrawrath.item;

import com.terrawrath.TerraWrath;
import com.terrawrath.command.DisasterCommand;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

/**
 * Right-click to open the Disaster Control Panel (operators and singleplayer owners).
 */
public class ControlPanelItem extends Item {
    public ControlPanelItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && player instanceof ServerPlayer sp) {
            if (!DisasterCommand.allowed(sp.createCommandSourceStack())) {
                sp.sendSystemMessage(Component.translatable("terrawrath.control_panel.no_permission").withStyle(ChatFormatting.RED), true);
                return InteractionResult.FAIL;
            }
        } else if (level.isClientSide()) {
            TerraWrath.CLIENT.openControlPanel(player);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("item.terrawrath.control_panel.tooltip").withStyle(ChatFormatting.GRAY));
    }
}
