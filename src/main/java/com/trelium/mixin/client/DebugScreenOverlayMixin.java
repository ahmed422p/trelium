package com.trelium.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenOverlay.class)
public abstract class DebugScreenOverlayMixin {
	@Inject(method = "render", at = @At("TAIL"))
	private void trelium$renderBrand(GuiGraphics guiGraphics, CallbackInfo callbackInfo) {
		Minecraft minecraft = Minecraft.getInstance();
		String brand = "Trelium Randerer";
		int x = (minecraft.getWindow().getGuiScaledWidth() - minecraft.font.width(brand)) / 2;
		guiGraphics.drawString(minecraft.font, brand, x, 2, 0xFFB56BFF, true);
	}
}
