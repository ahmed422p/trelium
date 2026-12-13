package com.trelium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.renderer.fog.FogRenderer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TreliumClient implements ClientModInitializer {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static volatile TreliumConfig config;
	private static boolean fogRemovalApplied;

	@Override
	public void onInitializeClient() {
		config = loadConfig();
		applyFogSetting();
		TreliumHardware.HardwareProfile hardware = TreliumHardware.detect();
		Trelium.LOGGER.info(
			"Trelium client configuration loaded (old/limited hardware profile: {})",
			hardware.shouldUseLowPowerDefaults()
		);
	}

	public static TreliumConfig getConfig() {
		return config == null ? TreliumConfig.DEFAULT : config;
	}

	public static void setFogRemovalEnabled(boolean enabled) {
		if (config == null) {
			config = new TreliumConfig();
		}

		config.removeFog = enabled;
		applyFogSetting();
		saveConfig();
	}

	private static void applyFogSetting() {
		if (config.removeFog != fogRemovalApplied) {
			FogRenderer.toggleFog();
			fogRemovalApplied = config.removeFog;
		}
	}

	private static TreliumConfig loadConfig() {
		Path configDirectory = FabricLoader.getInstance().getConfigDir();
		Path configFile = configDirectory.resolve("trelium.json");

		try {
			Files.createDirectories(configDirectory);
			if (Files.exists(configFile)) {
				String json = Files.readString(configFile, StandardCharsets.UTF_8);
				TreliumConfig loaded = GSON.fromJson(json, TreliumConfig.class);
				if (loaded != null) {
					return loaded.normalized();
				}
			}

			Files.writeString(
				configFile,
				GSON.toJson(TreliumConfig.DEFAULT),
				StandardCharsets.UTF_8
			);
			return new TreliumConfig();
		} catch (IOException exception) {
			Trelium.LOGGER.error("Could not load or create Trelium configuration", exception);
		}

		return new TreliumConfig();
	}

	private static void saveConfig() {
		Path configDirectory = FabricLoader.getInstance().getConfigDir();
		Path configFile = configDirectory.resolve("trelium.json");

		try {
			Files.createDirectories(configDirectory);
			Files.writeString(configFile, GSON.toJson(config), StandardCharsets.UTF_8);
		} catch (IOException exception) {
			Trelium.LOGGER.error("Could not save Trelium configuration", exception);
		}
	}
}
