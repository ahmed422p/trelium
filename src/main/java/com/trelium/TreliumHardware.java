package com.trelium;

import java.util.Locale;

public final class TreliumHardware {
	private TreliumHardware() {
	}

	public static HardwareProfile detect() {
		String vendor = System.getenv("LODEGPU_VENDOR");
		String osArch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
		String javaBits = System.getProperty("sun.arch.data.model", "64");

		boolean possibleIntelGpu = vendor == null
			|| vendor.toLowerCase(Locale.ROOT).contains("intel");
		boolean limitedCpu = "x86".equals(osArch) || "i386".equals(osArch)
			|| "i686".equals(osArch) || "32".equals(javaBits);

		return new HardwareProfile(possibleIntelGpu, limitedCpu);
	}

	public record HardwareProfile(boolean possibleIntelGpu, boolean limitedCpu) {
		public boolean shouldUseLowPowerDefaults() {
			return possibleIntelGpu || limitedCpu;
		}
	}
}
