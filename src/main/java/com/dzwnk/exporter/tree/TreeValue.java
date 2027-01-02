package com.dzwnk.exporter.tree;

import java.util.Optional;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

import net.runelite.api.Client;

public abstract class TreeValue extends TreeElement {
	private Optional<JsonElement> cache = Optional.empty();
	private boolean needsUpdate = true;

	@Override
	public synchronized void loadJson(JsonElement element) {
		// We skip game ticks until the jsons are loaded,
		// so overwrite the cache (which should be unset)
		cache = Optional.of(element);
	}

	@Override
	public synchronized JsonElement toJson() {
		return cache.orElse(JsonNull.INSTANCE);
	}

	@Override
	public synchronized void tick(Client client) {
		if (needsUpdate) {
			cache = updateJson(client).or(() -> cache);
			needsUpdate = false;
		}
	}
	
	protected void needsUpdate() {
		needsUpdate = true;
	}

	public abstract Optional<JsonElement> updateJson(Client client);
}
