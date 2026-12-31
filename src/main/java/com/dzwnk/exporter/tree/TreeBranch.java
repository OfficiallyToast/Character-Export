package com.dzwnk.exporter.tree;

import java.util.LinkedHashMap;
import java.util.Map;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;

// Produces no JsonElements of it's own, simply collates it's TreeElement children's into a map
public class TreeBranch extends TreeElement {
	LinkedHashMap<String, TreeElement> elements = new LinkedHashMap<>();

	public TreeBranch(final TreeEntry... entries) {
		for (TreeEntry entry : entries) {
			this.elements.put(entry.getKey(), entry.getElement());
		}
	}

	@Override
	public void update(Client client) {
		this.elements.values().forEach(element -> element.update(client));
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
		this.elements.values().forEach(element -> element.onVarbitChange(client, varbit));
	}

	@Override
	public void onVarpChange(Client client, int varp) {
		this.elements.values().forEach(element -> element.onVarpChange(client, varp));
	}

	@Override
	public void onContainerChange(Client client, int containerId, ItemContainer container) {
		this.elements.values().forEach(element -> element.onContainerChange(client, containerId, container));
	}

	@Override
	public void onStatChange(Client client, Skill skill) {
		this.elements.values().forEach(element -> element.onStatChange(client, skill));
	}

	@Override
	public void onMinute(Client client) {
		this.elements.values().forEach(element -> element.onMinute(client));
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
		this.elements.values().forEach(element -> element.onCollectionItems(client, items, complete));
	}

	@Override
	public boolean hasChanged() {
		return elements.values().stream().anyMatch(element -> element.hasChanged());
	}

	@Override
	public void clearChanged() {
		elements.values().stream().forEach(element -> element.clearChanged());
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
