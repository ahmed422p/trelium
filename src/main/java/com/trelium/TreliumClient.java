package com.trelium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TreliumClient implements ClientModInitializer {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static volatile TreliumConfig config;

	@Override
	public void onInitializeClient() {
		config = loadConfig();
		TreliumHardware.HardwareProfile hardware = TreliumHardware.detect();
		Trelium.LOGGER.info(
			"Trelium client configuration loaded (old/limited hardware profile: {})",
			hardware.shouldUseLowPowerDefaults()
		);
	}

	public static TreliumConfig getConfig() {
		return config == null ? TreliumConfig.DEFAULT : config;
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
		} catch (IOException exception) {
			Trelium.LOGGER.error("Could not load or create Trelium configuration", exception);
		}

		return TreliumConfig.DEFAULT;
	}
}
