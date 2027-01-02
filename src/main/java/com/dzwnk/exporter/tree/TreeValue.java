package com.dzwnk.exporter.tree;

import java.util.Optional;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

import net.runelite.api.Client;

public abstract class TreeValue extends TreeElement {
	private JsonElement cache = JsonNull.INSTANCE;
	private boolean needsUpdate = true;

	@Override
	public synchronized void loadJson(JsonElement element) {
		// Only overwrite if no updateCache has been called thus far
		// It is possible that a varbit changed before login completed
		// so load comes after at least one update
		if (cache.equals(JsonNull.INSTANCE)) {
			this.cache = element;
		}
	}

	@Override
	public synchronized JsonElement toJson() {
		return cache;
	}

	@Override
	public synchronized void tick(Client client, long tick) {
		if (needsUpdate) {
			updateJson(client).ifPresent(element -> this.cache = element);
			needsUpdate = false;
		}
	}
	
	protected void needsUpdate() {
		needsUpdate = true;
	};

	public abstract Optional<JsonElement> updateJson(Client client);
}
