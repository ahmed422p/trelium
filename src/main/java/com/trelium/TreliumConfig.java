package com.trelium;

public final class TreliumConfig {
	public static final TreliumConfig DEFAULT = new TreliumConfig();

	public boolean optimizeChunkRendering = true;
	public boolean optimizeEntityRendering = true;
	public boolean throttleParticles = true;
	public int particleMultiplier = 75;
	public boolean lowMemoryMode = false;
	public boolean preserveBatteryLife = false;
	public boolean experimentalIntelOptimizations = true;
	public boolean removeFog = false;

	public TreliumConfig normalized() {
		particleMultiplier = Math.max(25, Math.min(100, particleMultiplier));
		if (lowMemoryMode) {
			particleMultiplier = Math.min(particleMultiplier, 50);
		}
		return this;
	}
}
