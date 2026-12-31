package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

public abstract class TreeValue extends TreeElement {
	private JsonElement cache = JsonNull.INSTANCE;
	private boolean changed = false;

	@Override
	public void loadJson(JsonElement element) {
		cache = element;
		changed = false;
	}

	protected void updateCache(JsonElement cache) {
		if (!this.cache.equals(cache)) {
			changed = true;
			this.cache = cache;
		}
	}

	@Override
	public void clearChanged() {
		changed = false;
	}

	@Override
	public JsonElement toJson() {
		return cache;
	}

	@Override
	public boolean hasChanged() {
		return changed;
	}
}
