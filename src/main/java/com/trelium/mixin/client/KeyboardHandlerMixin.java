package com.trelium.mixin.client;

import com.trelium.client.gui.VideoSettingsScreen;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {
	@Inject(method = "keyPress", at = @At("HEAD"))
	private void trelium$openVideoSettings(
		long window,
		int key,
		int scanCode,
		int action,
		int modifiers,
		CallbackInfo callbackInfo
	) {
		Minecraft minecraft = Minecraft.getInstance();
		if (key == GLFW.GLFW_KEY_O && action == GLFW.GLFW_PRESS && minecraft.screen == null) {
			minecraft.setScreen(new VideoSettingsScreen());
		}
	}
}
