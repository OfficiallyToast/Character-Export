package com.dzwnk.exporter.tree;

import java.util.ArrayList;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;

import net.runelite.api.Client;

// Produces no JsonElements of it's own, simply collates it's TreeElement children's into an array
public class TreeArray extends TreeElement {
	private ArrayList<TreeElement> elements = new ArrayList<>();

	public TreeArray(final TreeElement... elements) {
		for (TreeElement element : elements) {
			addElement(element);
		}
	}

	protected final void addElement(TreeElement element) {
		this.elements.add(element);
	}

	@Override
	public void onChange(ChangeEvent event) {
		this.elements.forEach(element->element.onChange(event));
	}

	@Override
	public void tick(Client client, long tick) {
		this.elements.forEach(element->element.tick(client, tick));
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
