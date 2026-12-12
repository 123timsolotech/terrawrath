package com.terrawrath.fabric.mixin;

import com.terrawrath.client.gui.HudOverlay;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public abstract class HudMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void terrawrath$lens(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        HudOverlay.renderLens(graphics, deltaTracker);
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void terrawrath$overlay(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        graphics.nextStratum();
        HudOverlay.renderOverlays(graphics, deltaTracker);
    }
}
