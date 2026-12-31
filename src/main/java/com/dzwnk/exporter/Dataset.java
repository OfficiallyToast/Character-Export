package com.dzwnk.exporter;

import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Future;

import com.dzwnk.exporter.tree.TreeBranch;
import com.google.gson.JsonElement;

import lombok.Getter;

public class Dataset {
	@Getter
	private Path filePath;
	private final CharacterStateExporterPlugin plugin;
	private final TreeBranch tree;
	private boolean stale = true;
	private Instant lastExport = Instant.MIN;

	Dataset(String key, CharacterStateExporterPlugin plugin, TreeBranch tree) {
		filePath = plugin.getBasePath().resolve(key);
		this.plugin = plugin;
		this.tree = tree;
	}

	void update() {
		tree.update(plugin.getClient());
	}

	void onVarbitChanged(int varbit) {
		tree.onVarbitChange(plugin.getClient(), varbit);
	}

	void onVarpChanged(int varp) {
		tree.onVarpChange(plugin.getClient(), varp);
	}

	private boolean syncTimePassed() {
		Duration interval = plugin.getConfig().exportFrequency().getInterval();
		return lastExport.plus(interval).isBefore(Instant.now());
	}

	void save() {
		lastExport = Instant.now();
	}

	void lazySave() {
		if (stale && syncTimePassed()) {
			save();
			stale = false;
			lastExport = Instant.now();
		}
	}

	void load() {

	}
}
