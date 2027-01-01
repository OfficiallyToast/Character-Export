package com.dzwnk.exporter;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.dzwnk.exporter.export.SnapshotStore;
import com.dzwnk.exporter.tree.TreeBranch;
import com.google.gson.JsonElement;

import lombok.Getter;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.client.util.Filepath;

/** One exported file for one player. */
public class Dataset {
	@Getter
	private final String key;
	@Getter
	private final Filepath filePath;
	private final CharacterStateExporterPlugin plugin;
	private final SnapshotStore store;
	private final TreeBranch tree;
	private boolean loaded = false;
	private CompletableFuture<JsonElement> pendingLoad;
	@Getter
	private CompletableFuture<Boolean> lastWrite = CompletableFuture.completedFuture(true);
	private Instant lastExport = Instant.MIN;

	Dataset(String key, String playerName, CharacterStateExporterPlugin plugin, SnapshotStore store, TreeBranch tree) {
		this.key = key;
		filePath = plugin.getBasePath().joinSegment(playerName).joinSegment(key + ".json");
		this.plugin = plugin;
		this.store = store;
		this.tree = tree;
	}

	/** Starts reading the file. Until finishLoading() has applied it, events are ignored and nothing is saved. */
	void load() {
		pendingLoad = store.read(filePath);
	}

	/** Applies the file once it has been read. Call on the client thread. */
	void finishLoading() {
		// After a failed read this stays unloaded, so the file isn't overwritten
		if (loaded || !pendingLoad.isDone() || pendingLoad.isCompletedExceptionally()) {
			return;
		}
		tree.loadJson(pendingLoad.join());
		loaded = true;
		update(); // Live values replace the loaded ones
	}

	void update() {
		if (loaded) {
			tree.update(plugin.getClient());
		}
	}

	void onVarbitChanged(int varbit) {
		if (loaded) {
			tree.onVarbitChange(plugin.getClient(), varbit);
		}
	}

	void onVarpChanged(int varp) {
		if (loaded) {
			tree.onVarpChange(plugin.getClient(), varp);
		}
	}

	void onContainerChanged(int containerId, ItemContainer container) {
		if (loaded) {
			tree.onContainerChange(plugin.getClient(), containerId, container);
		}
	}

	void onStatChanged(Skill skill) {
		if (loaded) {
			tree.onStatChange(plugin.getClient(), skill);
		}
	}

	void onMinute() {
		if (loaded) {
			tree.onMinute(plugin.getClient());
		}
	}

	void onCollectionItems(Map<Integer, Integer> items, boolean complete) {
		if (loaded) {
			tree.onCollectionItems(plugin.getClient(), items, complete);
		}
	}

	private boolean syncTimePassed() {
		Duration interval = plugin.getConfig().exportFrequency().getInterval();
		return lastExport.plus(interval).isBefore(Instant.now());
	}

	private boolean lastWriteFailed() {
		return !lastWrite.getNow(true); // Assume success while it's still running
	}

	/** Saves if anything changed or the last write failed. Never reads the client, so it is safe after logout. */
	void save() {
		if (!loaded || !(tree.hasChanged() || lastWriteFailed())) {
			return;
		}
		lastWrite = store.write(filePath, tree.toJson());
		tree.clearChanged();
		lastExport = Instant.now();
	}

	void lazySave() {
		if (syncTimePassed()) {
			save();
		}
	}
}
