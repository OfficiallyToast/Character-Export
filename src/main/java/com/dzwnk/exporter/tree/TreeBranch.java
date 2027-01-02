package com.dzwnk.exporter.tree;

import java.util.LinkedHashMap;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;

public class TreeBranch extends TreeElement {
	private LinkedHashMap<String, TreeElement> elements = new LinkedHashMap<>();

	public TreeBranch(final TreeEntry... entries) {
		for (TreeEntry entry : entries) {
			putElement(entry.getKey(), entry.getElement());
		}
	}

	protected final void putElement(String key, TreeElement element) {
		this.elements.put(key, element);
	}

	@Override
	public void onChange(ChangeEvent event) {
		this.elements.values().forEach(element -> element.onChange(event));
	}

	@Override
	public void tick(Client client, long tick) {
		this.elements.values().forEach(element -> element.tick(client, tick));
	}

	@Override
	public void loadJson(JsonElement element) {
		if (!element.isJsonObject()) return;
		JsonObject obj = element.getAsJsonObject();
		for (String key : obj.keySet()) {
			if (elements.containsKey(key)) {
				elements.get(key).loadJson(obj.get(key));
			}
		}
	}

	@Override
	public JsonElement toJson() {
		JsonObject obj = new JsonObject();
		elements.forEach((key, element) -> obj.add(key, element.toJson()));
		return obj;
	}
}
