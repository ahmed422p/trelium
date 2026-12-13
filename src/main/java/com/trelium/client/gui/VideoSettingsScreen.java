package com.trelium.client.gui;

import com.trelium.TreliumClient;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class VideoSettingsScreen extends Screen {
	public VideoSettingsScreen() {
		super(Component.translatable("trelium.video_settings"));
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int centerY = this.height / 2;

		this.addRenderableWidget(Button.builder(fogLabel(), button -> {
			TreliumClient.setFogRemovalEnabled(!TreliumClient.getConfig().removeFog);
			button.setMessage(fogLabel());
		}).bounds(centerX - 100, centerY - 5, 200, 20).build());

		this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> this.onClose())
			.bounds(centerX - 100, centerY + 45, 200, 20)
			.build());
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

		int centerX = this.width / 2;
		int centerY = this.height / 2;
		guiGraphics.fill(centerX - 130, centerY - 85, centerX + 130, centerY + 80, 0xD9141420);
		guiGraphics.fill(centerX - 130, centerY - 85, centerX + 130, centerY - 84, 0xFFB56BFF);
		guiGraphics.drawCenteredString(this.font, this.title, centerX, centerY - 70, 0xFFFFFFFF);
		guiGraphics.drawCenteredString(
			this.font,
			Component.translatable("trelium.video_settings.rendering"),
			centerX,
			centerY - 37,
			0xFFB56BFF
		);
		guiGraphics.drawCenteredString(
			this.font,
			Component.translatable("trelium.video_settings.fog_description"),
			centerX,
			centerY + 25,
			0xFFB8B8C8
		);

		super.render(guiGraphics, mouseX, mouseY, partialTick);
	}

	private static Component fogLabel() {
		return Component.translatable(
			TreliumClient.getConfig().removeFog ? "trelium.video_settings.fog_off" : "trelium.video_settings.fog_on"
		);
	}
}
