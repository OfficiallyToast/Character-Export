package com.dzwnk.exporter;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("characterStateExporter")
public interface CharacterStateExporterConfig extends Config {
	@ConfigItem(
		keyName = "exportFrequency",
		name = "Export frequency",
		description = "How often changes are saved. Unsaved changes are always saved when you log out."
	)
	default ExportFrequency exportFrequency() {
		return ExportFrequency.FIVE_MINUTES;
	}
}
