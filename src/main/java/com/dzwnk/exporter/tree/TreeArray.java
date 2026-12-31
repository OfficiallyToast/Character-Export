package com.dzwnk.exporter.tree;

import java.util.ArrayList;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;

// Produces no JsonElements of it's own, simply collates it's TreeElement children's into an array
public class TreeArray extends TreeElement {
	ArrayList<TreeElement> elements = new ArrayList<>();

	public TreeArray(final TreeElement... elements) {
		for (TreeElement elem : elements) {
			this.elements.add(elem);
		}
	}

	@Override
	public void update(Client client) {
		this.elements.forEach(element -> element.update(client));
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
		this.elements.forEach(element -> element.onVarbitChange(client, varbit));
	}

	@Override
	public void onVarpChange(Client client, int varp) {
		this.elements.forEach(element -> element.onVarpChange(client, varp));
	}

	@Override
	public void onContainerChange(Client client, int containerId, ItemContainer container) {
		this.elements.forEach(element -> element.onContainerChange(client, containerId, container));
	}

	@Override
	public void onStatChange(Client client, Skill skill) {
		this.elements.forEach(element -> element.onStatChange(client, skill));
	}

	@Override
	public void onMinute(Client client) {
		this.elements.forEach(element -> element.onMinute(client));
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
		this.elements.forEach(element -> element.onCollectionItems(client, items, complete));
	}

	@Override
	public boolean hasChanged() {
		return elements.stream().anyMatch(element -> element.hasChanged());
	}

	@Override
	public void clearChanged() {
		elements.stream().forEach(element -> element.clearChanged());
	}

	@Override
	public void loadJson(JsonElement element) {
		if (!element.isJsonArray()) return;
		JsonArray array = element.getAsJsonArray();
		for (int i = 0; i < elements.size() && i < array.size(); i++) {
			elements.get(i).loadJson(array.get(i));
		}
	}

	@Override
	public JsonElement toJson() {
		JsonArray array = new JsonArray();
		elements.forEach(element -> array.add(element.toJson()));
		return array;
	}
}
